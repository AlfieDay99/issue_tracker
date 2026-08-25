import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CreateIssueRequest, Issue, IssueStatus, UpdateIssueStatusRequest } from '../models/issue.model';

/**
 * Encapsulates communication with the issue REST API.
 *
 * <p>Components should focus on presentation and user interaction; endpoint and
 * HTTP details belong at this service boundary.</p>
 */
@Injectable({providedIn: 'root'})
export class IssueService {
  private readonly http = inject(HttpClient);

  // Kept explicit for the first milestone; environments can be introduced later.
  private readonly apiUrl = 'http://localhost:8080/api/issues';

  getIssues(): Observable<Issue[]> {
    /* HttpClient Observables are lazy: the request occurs when code subscribes. */
    return this.http.get<Issue[]>(this.apiUrl);
  }

  createIssue(request: CreateIssueRequest): Observable<Issue> {
    return this.http.post<Issue>(this.apiUrl, request);
  }

  updateIssueStatus(issueId: number,  status: IssueStatus): Observable<Issue> {
    const request: UpdateIssueStatusRequest = {
      status
    };
    return this.http.patch<Issue>(
      `${this.apiUrl}/${issueId}/status`, request
      );
  }
}
