package com.deloitte.issuetracker.project.dto;

import java.time.LocalDate;

public class ProjectResponseDTO {

    private Long id;
    private String projectName;
    private Long projectOwner;
    private LocalDate startDate;
    private LocalDate endDate;

    public ProjectResponseDTO() {
    }

    public ProjectResponseDTO(Long id, String projectName, Long projectOwner, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.projectName = projectName;
        this.projectOwner = projectOwner;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public Long getProjectOwner() {
        return projectOwner;
    }

    public void setProjectOwner(Long projectOwner) {
        this.projectOwner = projectOwner;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}
