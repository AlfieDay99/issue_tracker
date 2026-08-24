package com.alfieday.issuetracker.issue;

import java.time.Instant;

/**
 * Immutable issue representation returned by the REST API.
 *
 * <p>A record suits this small model because it is primarily a data carrier. Java
 * generates its constructor, accessor methods, equality, hashCode and toString.
 * If JPA is introduced later, a separate persistence entity may be preferable.</p>
 */
public record Issue(
        long id,
        String title,
        String description,
        IssueStatus status,
        IssuePriority priority,
        Instant createdAt
) {
}
