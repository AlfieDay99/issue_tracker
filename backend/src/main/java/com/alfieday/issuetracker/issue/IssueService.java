package com.alfieday.issuetracker.issue;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Application/service layer for issue behaviour.
 *
 * <p>The controller delegates to this class instead of owning business logic. That
 * separation becomes valuable when the application grows or persistence changes.</p>
 *
 * <p>For this learning milestone the service also acts as temporary persistence.
 * ConcurrentHashMap gives thread-safe individual map operations and AtomicLong
 * provides thread-safe ID generation. Data is lost whenever the JVM restarts.</p>
 */
@Service
public class IssueService {

    private final Map<Long, Issue> issues = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();

    public IssueService() {
        // Seed data makes the UI useful immediately without requiring a database.
        createSeedIssue(
                "Build the initial Spring API",
                "Create a REST endpoint backed by an in-memory store.",
                IssuePriority.HIGH,
                IssueStatus.IN_PROGRESS
        );
        createSeedIssue(
                "Create the Angular issue list",
                "Call the Spring API and render the returned issues.",
                IssuePriority.MEDIUM,
                IssueStatus.TODO
        );
    }

    /** Return a stable order even though ConcurrentHashMap itself is unordered. */
    public List<Issue> findAll() {
        return issues.values().stream()
                .sorted(Comparator.comparingLong(Issue::id))
                .toList();
    }

    public Issue findById(long id) {
        Issue issue = issues.get(id);

        if (issue == null) {
            throw new IssueNotFoundException(id);
        }

        return issue;
    }

    /** Create server-owned fields here rather than trusting values from the client. */
    public Issue create(CreateIssueRequest request) {
        long id = idSequence.incrementAndGet();

        Issue issue = new Issue(
                id,
                request.title().trim(),
                normaliseDescription(request.description()),
                IssueStatus.TODO,
                request.priority(),
                Instant.now()
        );

        issues.put(id, issue);
        return issue;
    }

    /** Create server-owned fields here rather than trusting values from the client. */
    public Issue updateStatus(long id, IssueStatus newStatus) {
        Issue existingIssue = findById(id);
        
        Issue updatedIssue = new Issue(
                existingIssue.id(),
                existingIssue.title(),
                existingIssue.description(),
                newStatus,
                existingIssue.priority(),
                existingIssue.createdAt()
        );

        issues.put(id, updatedIssue);
        return updatedIssue;
    }

    private void createSeedIssue(
            String title,
            String description,
            IssuePriority priority,
            IssueStatus status
    ) {
        long id = idSequence.incrementAndGet();
        issues.put(id, new Issue(id, title, description, status, priority, Instant.now()));
    }

    /**
     * The optional description may be absent in JSON and therefore null in Java.
     * Normalising it keeps the frontend response shape simpler.
     */
    private String normaliseDescription(String description) {
        return description == null ? "" : description.trim();
    }
}
