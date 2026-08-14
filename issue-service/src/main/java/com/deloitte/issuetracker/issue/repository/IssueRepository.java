package com.deloitte.issuetracker.issue.repository;

import com.deloitte.issuetracker.issue.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Long> {

    List<Issue> findByProject(Long project);

    List<Issue> findByCreatedBy(Long createdBy);

    List<Issue> findByAssignee(Long assignee);
}
