package com.workflowhub.project.mapper;

import com.workflowhub.project.dto.CreateProjectRequest;
import com.workflowhub.project.dto.ProjectResponse;
import com.workflowhub.project.dto.ProjectSummaryResponse;
import com.workflowhub.project.dto.UpdateProjectRequest;
import com.workflowhub.project.entity.Project;
import com.workflowhub.task.mapper.TaskMapper;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ProjectMapper {

    private final TaskMapper taskMapper;// no need of new taskMapper as spring can resolve the dependanccy as both are using @component

    public ProjectMapper(TaskMapper taskMapper) {
        this.taskMapper = taskMapper;
    }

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
        return new ProjectResponse(project.getId(), project.getName(), project.getDescription(), project.getStatus(),project.getPriority(),project.getStartDate(),project.getDueDate(),taskMapper.toResponseList(project.getTasks()));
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

    public ProjectSummaryResponse toSummaryResponse(Project project) {
        return new ProjectSummaryResponse(project.getId(), project.getName(), project.getDescription(), project.getStatus(),project.getPriority(),project.getStartDate(),project.getDueDate());
    }
}
