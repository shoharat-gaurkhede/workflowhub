package com.workflowhub.project.service;


import com.workflowhub.common.exception.InvalidPaginationException;
import com.workflowhub.common.response.PageResponse;
import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;
import com.workflowhub.project.dto.CreateProjectRequest;
import com.workflowhub.project.dto.ProjectResponse;
import com.workflowhub.project.dto.ProjectSummaryResponse;
import com.workflowhub.project.dto.UpdateProjectRequest;
import com.workflowhub.project.entity.Project;
import com.workflowhub.project.exception.InvalidDateException;
import com.workflowhub.project.exception.ProjectNotFoundException;
import com.workflowhub.project.mapper.ProjectMapper;
import com.workflowhub.project.repository.ProjectRepository;
import com.workflowhub.project.specification.ProjectSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;

    private final ProjectMapper projectMapper;

    public ProjectService(ProjectRepository projectRepository, ProjectMapper projectMapper) {
        this.projectRepository = projectRepository;
        this.projectMapper = projectMapper;
    }

    public void validateDate(LocalDate startDate, LocalDate dueDate) {
        if (dueDate.isBefore(startDate)) {
            throw new InvalidDateException();
        }
    }

    public ProjectResponse createProject(CreateProjectRequest request) {
        validateDate(request.getStartDate(),request.getDueDate());
        Project project = projectMapper.toEntity(request);
        Project savedProject = projectRepository.save(project);
        return projectMapper.toResponse(savedProject);
    }

    public PageResponse<ProjectSummaryResponse> getAllProjects(String search,ProjectStatus status, Priority priority, int page, int size) {
        if (page < 0) {throw new InvalidPaginationException("Page number cannot be negative");}
        if (size < 1 || size > 100) {throw new InvalidPaginationException("Page size must be between 1 and 100");}
        //TODO -- impliment min and max pages to avoid weird numbers
        Pageable pageable = PageRequest.of(page, size);
        Specification<Project> specification = ProjectSpecification.filter(status,priority,search);
        Page<Project> projects = projectRepository.findAll(specification,pageable);
        return PageResponse.from(projects.map(projectMapper :: toSummaryResponse));
    }

    private Project findById(Long id) {
        return projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    private Project findByIdWithTasks(Long id) {
        return projectRepository.findByIdWithTasks(id).orElseThrow(() -> new ProjectNotFoundException(id));
    }

    public ProjectResponse getProjectById(Long id) {
        Project project = findByIdWithTasks(id);
        return projectMapper.toResponse(project);
    }

    public ProjectResponse updateProject(Long id, UpdateProjectRequest request) {
        validateDate(request.getStartDate(),request.getDueDate());
        Project project = findById(id);
        projectMapper.updateEntity(project,request);
        return projectMapper.toResponse(projectRepository.save(project));
    }

    public void deleteProject(Long id) {
        Project project = findById(id);
        projectRepository.delete(project);
    }
}
