package com.workflowhub.task.service;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.TaskStatus;
import com.workflowhub.project.entity.Project;
import com.workflowhub.project.exception.ProjectNotFoundException;
import com.workflowhub.project.repository.ProjectRepository;
import com.workflowhub.task.dto.CreateTaskRequest;
import com.workflowhub.task.dto.TaskResponse;
import com.workflowhub.task.dto.UpdateTaskRequest;
import com.workflowhub.task.exception.TaskNotFoundException;
import com.workflowhub.task.mapper.TaskMapper;
import com.workflowhub.task.model.Task;
import com.workflowhub.task.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    private final TaskMapper taskMapper;
    private final ProjectRepository projectRepository;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper,
                       ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
        this.projectRepository = projectRepository;
    }

    private Project findProjectByid(Long projectId) {
        return projectRepository.findById(projectId).orElseThrow(() -> new ProjectNotFoundException(projectId));
    }

    public TaskResponse createTask(Long projectId, CreateTaskRequest request) {
        Project project = findProjectByid(projectId);
        Task task = taskMapper.toEntity(request);
        project.addTask(task);
        Task savedTask = taskRepository.save(task);
        return taskMapper.toResponse(savedTask);
    }

    public TaskResponse getTaskById(Long id) {
        Task task =  findTaskById(id);
        return taskMapper.toResponse(task);
    }

    private Task findTaskById(Long id) {
        return taskRepository.findById(id).orElseThrow(() -> new TaskNotFoundException(id));
    }

    public void deleteTask(Long id) {
        Task task = findTaskById(id);
        taskRepository.delete(task);
    }

    public TaskResponse updateTask(Long id, UpdateTaskRequest request) {
        Task existingTask = findTaskById(id);
        taskMapper.updateTask(existingTask,request);
        return taskMapper.toResponse(taskRepository.save(existingTask));
    }

    public List<TaskResponse> getTasksByStatus(TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatus(status);
        return taskMapper.toResponseList(tasks);
    }

    public List<TaskResponse> getTasksByPriority(Priority priority) {
        List<Task> tasks = taskRepository.findByPriority(priority);
        return taskMapper.toResponseList(tasks);
    }

    public List<TaskResponse> getTitleContainingIgnoreCase(String title) {
        List<Task>  tasks = taskRepository.findByTitleContainingIgnoreCase(title);
        return taskMapper.toResponseList(tasks);
    }

    public Page<TaskResponse> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> taskPage = taskRepository.findAll(pageable);
        return taskPage.map(taskMapper :: toResponse);
    }
}
