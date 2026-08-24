package com.alfieday.issuetracker.issue;

/**
 * Domain-specific exception thrown when an issue cannot be found.
 *
 * <p>The service layer does not need to know that callers currently use HTTP.
 * The web layer later translates this exception into a 404 response.</p>
 */
public class IssueNotFoundException extends RuntimeException {

    public IssueNotFoundException(long id) {
        super("Issue with id " + id + " was not found");
    }
}
