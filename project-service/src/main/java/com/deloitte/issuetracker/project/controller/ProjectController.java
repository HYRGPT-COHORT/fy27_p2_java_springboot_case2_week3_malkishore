package com.deloitte.issuetracker.project.controller;

import com.deloitte.issuetracker.project.dto.ProjectRequestDTO;
import com.deloitte.issuetracker.project.dto.ProjectResponseDTO;
import com.deloitte.issuetracker.project.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@Tag(name = "Project Service", description = "APIs for creating and managing projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/{projectId}")
    @Operation(summary = "Retrieve details of a specific project by project ID")
    public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getProjectById(projectId));
    }

    @PutMapping("/{projectId}")
    @Operation(summary = "Update details of a specific project by project ID")
    public ResponseEntity<ProjectResponseDTO> updateProject(@PathVariable Long projectId,
                                                             @Valid @RequestBody ProjectRequestDTO requestDTO) {
        return ResponseEntity.ok(projectService.updateProject(projectId, requestDTO));
    }

    @DeleteMapping("/{projectId}")
    @Operation(summary = "Delete a specific project by project ID")
    public ResponseEntity<Void> deleteProject(@PathVariable Long projectId) {
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    @Operation(summary = "Retrieve a list of all projects")
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() {
        return ResponseEntity.ok(projectService.getAllProjects());
    }

    @PostMapping
    @Operation(summary = "Create a new project")
    public ResponseEntity<ProjectResponseDTO> createProject(@Valid @RequestBody ProjectRequestDTO requestDTO) {
        return new ResponseEntity<>(projectService.createProject(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping("/{projectId}/issues")
    @Operation(summary = "Retrieve issues within a specific project by project ID (inter-service call)")
    public ResponseEntity<Object> getIssuesByProjectId(@PathVariable Long projectId) {
        return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
    }

    @GetMapping("/projectName/{projectName}/issues")
    @Operation(summary = "Retrieve issues within a specific project by project name (inter-service call)")
    public ResponseEntity<Object> getIssuesByProjectName(@PathVariable String projectName) {
        return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
    }

    @GetMapping("/owner/{ownerId}")
    @Operation(summary = "Retrieve projects owned by a specific user by owner ID")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwner(@PathVariable Long ownerId) {
        return ResponseEntity.ok(projectService.getProjectsByOwner(ownerId));
    }
}
