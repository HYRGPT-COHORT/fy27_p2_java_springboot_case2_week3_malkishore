package com.deloitte.issuetracker.project.service;

import com.deloitte.issuetracker.project.dto.ProjectRequestDTO;
import com.deloitte.issuetracker.project.dto.ProjectResponseDTO;

import java.util.List;

public interface ProjectService {

    ProjectResponseDTO createProject(ProjectRequestDTO requestDTO);

    ProjectResponseDTO updateProject(Long projectId, ProjectRequestDTO requestDTO);

    void deleteProject(Long projectId);

    List<ProjectResponseDTO> getAllProjects();

    ProjectResponseDTO getProjectById(Long projectId);

    List<ProjectResponseDTO> getProjectsByOwner(Long ownerId);

    Object getIssuesByProjectId(Long projectId);

    Object getIssuesByProjectName(String projectName);
}
