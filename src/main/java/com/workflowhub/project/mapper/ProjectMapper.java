package com.workflowhub.project.mapper;

import com.workflowhub.project.dto.CreateProjectRequest;
import com.workflowhub.project.dto.ProjectResponse;
import com.workflowhub.project.dto.UpdateProjectRequest;
import com.workflowhub.project.entity.Project;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProjectMapper {

    public Project toEntity(CreateProjectRequest request) {
        Project project = new Project();
        project.setDescription(request.getDescription());
        project.setPriority(request.getPriority());
        project.setStatus(request.getStatus());
        project.setName(request.getName());
        project.setDueDate(request.getDueDate());
        project.setStartDate(request.getStartDate());
        return project;
    }

    public ProjectResponse toResponse(Project project) {
        System.out.println(project.getTasks().size());
        return new ProjectResponse(project.getId(), project.getName(), project.getDescription(), project.getStatus(),project.getPriority(),project.getStartDate(),project.getDueDate(),List.of());
    }

    public List<ProjectResponse> toResponseList(List<Project> projects) {
        return projects.stream().map(this::toResponse).toList();
    }

    public void updateEntity(Project project, UpdateProjectRequest request) {
        project.setDescription(request.getDescription());
        project.setPriority(request.getPriority());
        project.setStatus(request.getStatus());
        project.setName(request.getName());
        project.setDueDate(request.getDueDate());
        project.setStartDate(request.getStartDate());
    }


}
