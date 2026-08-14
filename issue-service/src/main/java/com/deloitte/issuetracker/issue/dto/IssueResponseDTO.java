package com.deloitte.issuetracker.issue.dto;

import java.time.LocalDate;

public class IssueResponseDTO {

    private Long id;
    private String summary;
    private Long project;
    private String description;
    private String priority;
    private Long assignee;
    private String status;
    private Long createdBy;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
    private String comments;

    public IssueResponseDTO() {
    }

    public IssueResponseDTO(Long id, String summary, Long project, String description, String priority,
                            Long assignee, String status, Long createdBy, LocalDate createdOn,
                            LocalDate lastUpdated, String comments) {
        this.id = id;
        this.summary = summary;
        this.project = project;
        this.description = description;
        this.priority = priority;
        this.assignee = assignee;
        this.status = status;
        this.createdBy = createdBy;
        this.createdOn = createdOn;
        this.lastUpdated = lastUpdated;
        this.comments = comments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public Long getProject() {
        return project;
    }

    public void setProject(Long project) {
        this.project = project;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public Long getAssignee() {
        return assignee;
    }

    public void setAssignee(Long assignee) {
        this.assignee = assignee;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public LocalDate getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }

    public LocalDate getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDate lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }
}
