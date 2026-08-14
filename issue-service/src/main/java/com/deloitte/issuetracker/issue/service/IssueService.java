package com.deloitte.issuetracker.issue.service;

import com.deloitte.issuetracker.issue.dto.IssueRequestDTO;
import com.deloitte.issuetracker.issue.dto.IssueResponseDTO;

import java.util.List;

public interface IssueService {

    IssueResponseDTO createIssue(IssueRequestDTO requestDTO);

    IssueResponseDTO updateIssue(Long id, IssueRequestDTO requestDTO);

    List<IssueResponseDTO> getAllIssues();

    IssueResponseDTO getIssueById(Long id);

    List<IssueResponseDTO> getIssuesByProject(Long projectId);

    List<IssueResponseDTO> getIssuesByOwner(Long ownerId);

    List<IssueResponseDTO> getIssuesByAssignee(Long assigneeId);
}
