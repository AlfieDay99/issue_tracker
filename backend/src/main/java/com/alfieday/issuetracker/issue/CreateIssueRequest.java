package com.alfieday.issuetracker.issue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request DTO used when a client creates an issue.
 *
 * <p>This is deliberately separate from {@link Issue}. The client may provide a
 * title, description and priority, but server-owned fields such as the ID,
 * creation timestamp and initial status are not part of the request contract.</p>
 */
public record CreateIssueRequest(
        @NotBlank(message = "Title is required")
        @Size(max = 120, message = "Title must be 120 characters or fewer")
        String title,

        @Size(max = 1000, message = "Description must be 1000 characters or fewer")
        String description,

        @NotNull(message = "Priority is required")
        IssuePriority priority
) {
}
