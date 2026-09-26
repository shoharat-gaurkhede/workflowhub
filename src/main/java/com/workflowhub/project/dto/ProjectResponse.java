package com.workflowhub.project.dto;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;
import com.workflowhub.task.dto.TaskResponse;

import java.time.LocalDate;
import java.util.List;

public class ProjectResponse {

    private final Long id;
    private final String name;
    private final String description;
    private final ProjectStatus status;
    private final Priority priority;
    private final LocalDate startDate;
    private final LocalDate dueDate;

    private final List<TaskResponse> tasks;

    public ProjectResponse(Long id, String name, String description,
                           ProjectStatus status, Priority priority,
                           LocalDate startDate, LocalDate dueDate, List<TaskResponse> tasks) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.startDate = startDate;
        this.dueDate = dueDate;
        this.tasks = tasks;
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

    public List<TaskResponse> getTasks() {
        return tasks;
    }
}
