package com.alfieday.issuetracker.issue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Request DTO used when a client updates an issues status.
 *
 */
public record UpdateIssueStatusRequest(

        @NotNull(message = "Status is required")
        IssueStatus status
) {
}
