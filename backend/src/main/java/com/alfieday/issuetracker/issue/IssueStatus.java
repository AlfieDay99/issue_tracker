package com.alfieday.issuetracker.issue;

/**
 * The workflow state of an issue.
 *
 * <p>An enum is preferable to arbitrary strings because the compiler enforces the
 * valid values. Jackson serialises these constants to JSON strings by default.</p>
 */
public enum IssueStatus {
    TODO,
    IN_PROGRESS,
    DONE
}
