package com.workflowhub.project.dto;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class CreateProjectRequest {

    @NotBlank
    @Size(min = 3, max =100)
    private String name;

    @NotBlank@Size(min = 0,max = 400)
    private String description;

    @NotNull
    private ProjectStatus status;

    @NotNull
    private Priority priority;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate dueDate;

    public CreateProjectRequest() {
    }

    public CreateProjectRequest(String name, String description, ProjectStatus status, Priority priority, LocalDate startDate, LocalDate dueDate) {
        this.name = name;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
