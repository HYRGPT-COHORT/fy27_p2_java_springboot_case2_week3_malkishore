package com.deloitte.issuetracker.project.repository;

import com.deloitte.issuetracker.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByProjectName(String projectName);

    List<Project> findByProjectOwner(Long projectOwner);
}
