package com.deloitte.issuetracker.issue.controller;

import com.deloitte.issuetracker.issue.dto.IssueRequestDTO;
import com.deloitte.issuetracker.issue.dto.IssueResponseDTO;
import com.deloitte.issuetracker.issue.service.IssueService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
@Tag(name = "Issue Service", description = "APIs for creating and managing issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Retrieve details of a specific issue by issue ID")
    public ResponseEntity<IssueResponseDTO> getIssueById(@PathVariable Long id) {
        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update details of a specific issue by issue ID")
    public ResponseEntity<IssueResponseDTO> updateIssue(@PathVariable Long id,
                                                         @Valid @RequestBody IssueRequestDTO requestDTO) {
        return ResponseEntity.ok(issueService.updateIssue(id, requestDTO));
    }

    @GetMapping
    @Operation(summary = "Retrieve a list of all issues")
    public ResponseEntity<List<IssueResponseDTO>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @PostMapping
    @Operation(summary = "Create a new issue")
    public ResponseEntity<IssueResponseDTO> createIssue(@Valid @RequestBody IssueRequestDTO requestDTO) {
        return new ResponseEntity<>(issueService.createIssue(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Retrieve issues within a specific project by project ID")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProject(@PathVariable Long projectId) {
        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Retrieve issues owned (created) by a specific user by owner ID")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(issueService.getIssuesByOwner(ownerId));
    }

    @GetMapping("/assignee/{assigneeId}")
    @Operation(summary = "Retrieve issues assigned to a specific user by assignee ID")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByAssignee(@PathVariable Long assigneeId) {
        return ResponseEntity.ok(issueService.getIssuesByAssignee(assigneeId));
    }
}
