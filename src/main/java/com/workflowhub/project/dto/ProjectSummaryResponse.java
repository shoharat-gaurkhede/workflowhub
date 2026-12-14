package com.workflowhub.project.dto;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;

import java.time.LocalDate;

public class ProjectSummaryResponse {

    private final Long id;
    private final String name;
    private final String description;
    private final ProjectStatus status;
    private final Priority priority;
    private final LocalDate startDate;
    private final LocalDate dueDate;


    public ProjectSummaryResponse(Long id, String name, String description, ProjectStatus status, Priority priority, LocalDate startDate, LocalDate dueDate) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public Priority getPriority() {
        return priority;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
}
