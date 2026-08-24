package com.alfieday.issuetracker.issue;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * HTTP adapter for issue operations.
 *
 * <p>{@code @RestController} means returned Java values are written to the response
 * body, normally as JSON, instead of being treated as server-rendered view names.</p>
 */
@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    /** Constructor injection makes the dependency explicit and easy to test. */
    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping
    public List<Issue> getAllIssues() {
        // Jackson serialises the returned records into a JSON array.
        return issueService.findAll();
    }

    @GetMapping("/{id}")
    public Issue getIssue(@PathVariable long id) {
        return issueService.findById(id);
    }

    @PostMapping
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody CreateIssueRequest request) {
        /*
         * @RequestBody converts JSON into CreateIssueRequest. @Valid then executes
         * the Jakarta validation annotations before the service is called.
         */
        Issue createdIssue = issueService.create(request);

        /*
         * REST creation convention: HTTP 201 Created plus a Location header that
         * identifies the URL of the newly created resource.
         */
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdIssue.id())
                .toUri();

        return ResponseEntity.created(location).body(createdIssue);
    }
}
