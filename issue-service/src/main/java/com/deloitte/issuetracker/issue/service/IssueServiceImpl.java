package com.deloitte.issuetracker.issue.service;

import com.deloitte.issuetracker.issue.dto.IssueRequestDTO;
import com.deloitte.issuetracker.issue.dto.IssueResponseDTO;
import com.deloitte.issuetracker.issue.entity.Issue;
import com.deloitte.issuetracker.issue.exception.IssueNotFoundException;
import com.deloitte.issuetracker.issue.repository.IssueRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;

    public IssueServiceImpl(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    @Override
    public IssueResponseDTO createIssue(IssueRequestDTO requestDTO) {
        Issue issue = new Issue();
        issue.setSummary(requestDTO.getSummary());
        issue.setProject(requestDTO.getProject());
        issue.setDescription(requestDTO.getDescription());
        issue.setPriority(requestDTO.getPriority());
        issue.setAssignee(requestDTO.getAssignee());
        issue.setStatus(requestDTO.getStatus());
        issue.setCreatedBy(requestDTO.getCreatedBy());
        issue.setCreatedOn(requestDTO.getCreatedOn() != null ? requestDTO.getCreatedOn() : LocalDate.now());
        issue.setLastUpdated(LocalDate.now());
        issue.setComments(requestDTO.getComments());

        return toResponse(issueRepository.save(issue));
    }

    @Override
    public IssueResponseDTO updateIssue(Long id, IssueRequestDTO requestDTO) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));

        issue.setSummary(requestDTO.getSummary());
        issue.setProject(requestDTO.getProject());
        issue.setDescription(requestDTO.getDescription());
        issue.setPriority(requestDTO.getPriority());
        issue.setAssignee(requestDTO.getAssignee());
        issue.setStatus(requestDTO.getStatus());
        issue.setComments(requestDTO.getComments());
        issue.setLastUpdated(LocalDate.now());

        return toResponse(issueRepository.save(issue));
    }

    @Override
    public List<IssueResponseDTO> getAllIssues() {
        return issueRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public IssueResponseDTO getIssueById(Long id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
        return toResponse(issue);
    }

    @Override
    public List<IssueResponseDTO> getIssuesByProject(Long projectId) {
        return issueRepository.findByProject(projectId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByOwner(Long ownerId) {
        return issueRepository.findByCreatedBy(ownerId).stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByAssignee(Long assigneeId) {
        return issueRepository.findByAssignee(assigneeId).stream()
                .map(this::toResponse)
                .toList();
    }

    private IssueResponseDTO toResponse(Issue issue) {
        return new IssueResponseDTO(
                issue.getId(),
                issue.getSummary(),
                issue.getProject(),
                issue.getDescription(),
                issue.getPriority(),
                issue.getAssignee(),
                issue.getStatus(),
                issue.getCreatedBy(),
                issue.getCreatedOn(),
                issue.getLastUpdated(),
                issue.getComments()
        );
    }
}
