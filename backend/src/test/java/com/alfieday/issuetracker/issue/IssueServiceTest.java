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
}
