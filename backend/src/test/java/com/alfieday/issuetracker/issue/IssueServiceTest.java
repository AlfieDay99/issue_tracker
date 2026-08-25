package com.alfieday.issuetracker.issue;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

/**
 * Plain unit tests for IssueService.
 *
 * <p>No @SpringBootTest is needed: the service's behaviour can be tested directly
 * without paying the cost of starting a Spring ApplicationContext.</p>
 */
class IssueServiceTest {

    @Test
    void createAddsIssueWithServerOwnedDefaults() {
        IssueService service = new IssueService();
        CreateIssueRequest request = new CreateIssueRequest(
                "  Learn service tests  ",
                "  Test behaviour without starting Spring.  ",
                IssuePriority.HIGH
        );

        Issue created = service.create(request);

        assertThat(created.id()).isEqualTo(3L); // IDs 1 and 2 are seed data.
        assertThat(created.title()).isEqualTo("Learn service tests");
        assertThat(created.description()).isEqualTo("Test behaviour without starting Spring.");
        assertThat(created.status()).isEqualTo(IssueStatus.TODO);
        assertThat(created.priority()).isEqualTo(IssuePriority.HIGH);
        assertThat(created.createdAt()).isNotNull();
        assertThat(service.findAll()).contains(created);
    }

    @Test
    void findByIdThrowsDomainExceptionWhenIssueDoesNotExist() {
        IssueService service = new IssueService();

        assertThatThrownBy(() -> service.findById(999L))
                .isInstanceOf(IssueNotFoundException.class)
                .hasMessage("Issue with id 999 was not found");
    }

    @Test
    void updateStatusChangesTheIssueStatus() {
        IssueService service = new IssueService();

        Issue originalIssue = service.findById(2L);
        Issue updatedIssue = service.updateStatus(2L, IssueStatus.DONE);


        assertThat(updatedIssue.id()).isEqualTo(originalIssue.id()); // IDs 1 and 2 are seed data.
        assertThat(updatedIssue.title()).isEqualTo(originalIssue.title());
        assertThat(updatedIssue.description()).isEqualTo(originalIssue.description());
        assertThat(updatedIssue.status()).isEqualTo(IssueStatus.DONE);
        assertThat(updatedIssue.priority()).isEqualTo(originalIssue.priority());
        assertThat(updatedIssue.createdAt()).isEqualTo(originalIssue.createdAt());
        assertThat(service.findById(2).status()).isEqualTo(IssueStatus.DONE);
    }

    @Test
    void updateStatusThrowsDomainExceptionWhenIssueDoesNotExist() {
        IssueService service = new IssueService();

        assertThatThrownBy(() -> service.updateStatus(999L, IssueStatus.DONE))
                .isInstanceOf(IssueNotFoundException.class)
                .hasMessage("Issue with id 999 was not found");
    }
}
