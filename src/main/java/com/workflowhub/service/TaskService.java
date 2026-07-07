package com.workflowhub.service;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.TaskStatus;
import com.workflowhub.dto.CreateTaskRequest;
import com.workflowhub.dto.TaskResponse;
import com.workflowhub.dto.UpdateTaskRequest;
import com.workflowhub.exception.TaskNotFoundException;
import com.workflowhub.mapper.TaskMapper;
import com.workflowhub.model.Task;
import com.workflowhub.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    private final TaskMapper taskMapper;

    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public TaskResponse createTask(CreateTaskRequest request) {
        Task task = taskMapper.toEntity(request);
        Task savedTask = taskRepository.save(task);
        return taskMapper.toResponse(savedTask);
    }

    public List<TaskResponse> getAllTasks() {
        return taskMapper.toResponseList(taskRepository.findAll());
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

    public TaskResponse updateTask(Long id,UpdateTaskRequest request) {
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

    public List<TaskResponse> getTitleContontainingIgnoreCase(String title) {
        List<Task>  tasks = taskRepository.findByTitleContainingIgnoreCase(title);
        return taskMapper.toResponseList(tasks);
    }

    public Page<TaskResponse> getAllTasks(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> taskPage = taskRepository.findAll(pageable);
        return taskPage.map(taskMapper :: toResponse);
    }
}
