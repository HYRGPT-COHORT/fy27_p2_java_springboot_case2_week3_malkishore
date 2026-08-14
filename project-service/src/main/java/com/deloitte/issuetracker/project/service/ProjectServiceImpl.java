package com.deloitte.issuetracker.project.service;

import com.deloitte.issuetracker.project.dto.ProjectRequestDTO;
import com.deloitte.issuetracker.project.dto.ProjectResponseDTO;
import com.deloitte.issuetracker.project.entity.Project;
import com.deloitte.issuetracker.project.exception.ProjectNotFoundException;
import com.deloitte.issuetracker.project.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final RestTemplate restTemplate;

    @Value("${issue-service.base-url}")
    private String issueServiceBaseUrl;

    public ProjectServiceImpl(ProjectRepository projectRepository, RestTemplate restTemplate) {
        this.projectRepository = projectRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO requestDTO) {
        Project project = new Project();
        project.setProjectName(requestDTO.getProjectName());
        project.setProjectOwner(requestDTO.getProjectOwner());
        project.setStartDate(requestDTO.getStartDate());
        project.setEndDate(requestDTO.getEndDate());

        return toResponse(projectRepository.save(project));
    }

    @Override
    public ProjectResponseDTO updateProject(Long projectId, ProjectRequestDTO requestDTO) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));

        project.setProjectName(requestDTO.getProjectName());
        project.setProjectOwner(requestDTO.getProjectOwner());
        project.setStartDate(requestDTO.getStartDate());
        project.setEndDate(requestDTO.getEndDate());

        return toResponse(projectRepository.save(project));
    }

    @Override
    public void deleteProject(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
        projectRepository.delete(project);
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
        return toResponse(project);
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByOwner(Long ownerId) {
        return projectRepository.findByProjectOwner(ownerId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public Object getIssuesByProjectId(Long projectId) {
        projectRepository.findById(projectId)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with id: " + projectId));
        String url = issueServiceBaseUrl + "/api/issues/project/" + projectId;
        return restTemplate.getForObject(url, Object.class);
    }

    @Override
    public Object getIssuesByProjectName(String projectName) {
        Project project = projectRepository.findByProjectName(projectName)
                .orElseThrow(() -> new ProjectNotFoundException("Project not found with name: " + projectName));
        String url = issueServiceBaseUrl + "/api/issues/project/" + project.getId();
        return restTemplate.getForObject(url, Object.class);
    }

    private ProjectResponseDTO toResponse(Project project) {
        return new ProjectResponseDTO(
                project.getId(),
                project.getProjectName(),
                project.getProjectOwner(),
                project.getStartDate(),
                project.getEndDate()
        );
    }
}
