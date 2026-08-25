import { CommonModule } from '@angular/common';
import { Component, inject, OnInit, signal } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { finalize } from 'rxjs';
import { CreateIssueRequest, Issue, IssuePriority, IssueStatus } from './models/issue.model';
import { IssueService } from './services/issue.service';

/**
 * Root component for the first application milestone.
 *
 * <p>It intentionally owns both the form and list initially so the complete data
 * flow is visible in one place. Splitting these into smaller components is a useful
 * later refactoring exercise once the Angular fundamentals are familiar.</p>
 */
@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  private readonly issueService = inject(IssueService);
  private readonly formBuilder = inject(FormBuilder);

  /* Signals are local reactive state. Updating one causes dependent template reads to refresh. */
  readonly issues = signal<Issue[]>([]);
  readonly isLoading = signal(false);
  readonly isSaving = signal(false);
  readonly errorMessage = signal('');

  readonly priorities: IssuePriority[] = ['LOW', 'MEDIUM', 'HIGH'];
  readonly statuses: IssueStatus[] = ['TODO', 'IN_PROGRESS', 'DONE'] ;

  /*
   * Reactive Forms keep form state and validation in TypeScript. nonNullable means
   * reset operations will not unexpectedly change these controls to null.
   */
  readonly issueForm = this.formBuilder.nonNullable.group({
    title: ['', [Validators.required, Validators.maxLength(120)]],
    description: ['', [Validators.maxLength(1000)]],
    priority: ['MEDIUM' as IssuePriority, [Validators.required]]
  });

  ngOnInit(): void {
    this.loadIssues();
  }

  loadIssues(): void {
    this.isLoading.set(true);
    this.errorMessage.set('');

    this.issueService.getIssues()
      .pipe(finalize(() => this.isLoading.set(false)))
      .subscribe({
        next: (issues) => this.issues.set(issues),
        error: () => this.errorMessage.set(
          'Could not load issues. Check that the Spring backend is running on port 8080.'
        )
      });
  }

  submitIssue(): void {
    if (this.issueForm.invalid) {
      // Forces validation feedback to appear after a submit attempt.
      this.issueForm.markAllAsTouched();
      return;
    }

    this.isSaving.set(true);
    this.errorMessage.set('');

    const request: CreateIssueRequest = this.issueForm.getRawValue();

    this.issueService.createIssue(request)
      .pipe(finalize(() => this.isSaving.set(false)))
      .subscribe({
        next: (createdIssue) => {
          /* The POST response already contains the resource, avoiding a redundant GET. */
          this.issues.update((currentIssues) => [...currentIssues, createdIssue]);
          this.issueForm.reset({title: '', description: '', priority: 'MEDIUM'});
        },
        error: () => this.errorMessage.set(
          'Could not create the issue. Check the form and backend logs.'
        )
      });
  }

  /** 
   * Called when the user selects a different status for an issue
   */
  onStatusChange(issue: Issue, event: Event): void {
    const selectElement = event.target as HTMLSelectElement;

    const newStatus = selectElement.value as IssueStatus;

    if (newStatus === issue.status) {
      return;
    }

    this.errorMessage.set('');

    this.issueService.updateIssueStatus(issue.id, newStatus)
    .subscribe({
      next: (updatedIssue) => {
        this.issues.update(( currentIssues) => 
        currentIssues.map((currentIssue) =>
        currentIssue.id === updatedIssue.id
        ? updatedIssue
        : currentIssue
        )
        );
      },

      error: () => {
        this.errorMessage.set(
          'Could not update the issue status. Check the backend logs.'
        );

        selectElement.value = issue.status;
      }
    });
  }


  /** Convert values such as IN_PROGRESS into display text such as In Progress. */
  formatEnum(value: string): string {
    return value
      .toLowerCase()
      .split('_')
      .map((part) => part.charAt(0).toUpperCase() + part.slice(1))
      .join(' ');
  }
}
