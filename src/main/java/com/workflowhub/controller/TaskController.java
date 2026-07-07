package com.workflowhub.controller;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.TaskStatus;
import com.workflowhub.dto.CreateTaskRequest;
import com.workflowhub.dto.TaskResponse;
import com.workflowhub.dto.UpdateTaskRequest;
import com.workflowhub.model.Task;
import com.workflowhub.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {


    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public TaskResponse createTask(@Valid  @RequestBody CreateTaskRequest request) {
         return taskService.createTask(request);
    }

    @GetMapping
    public List<TaskResponse> getAllTasks() {
        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponse getTaskById (@PathVariable Long id) {
        return taskService.getTaskById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(@PathVariable Long id ,@Valid @RequestBody UpdateTaskRequest request) {
        return taskService.updateTask(id,request);
    }

    @GetMapping("/status/{status}")
    public List<TaskResponse> getTasksByStatus(@PathVariable TaskStatus status) {
        return taskService.getTasksByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<TaskResponse> getTasksByPriority(@PathVariable Priority priority) {
        return taskService.getTasksByPriority(priority);
    }

    @GetMapping("/title/{title}")
    public List<TaskResponse> getTaskByTitle(@PathVariable String title) {
        return taskService.getTitleContontainingIgnoreCase(title);
    }
}
