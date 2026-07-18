package com.workflowhub.task.mapper;


import com.workflowhub.task.dto.CreateTaskRequest;
import com.workflowhub.task.dto.TaskResponse;
import com.workflowhub.task.dto.UpdateTaskRequest;
import com.workflowhub.task.model.Task;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TaskMapper {


    public Task toEntity(CreateTaskRequest request){
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        return task;
    }
    public TaskResponse toResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),task.getStatus(),task.getPriority());
    }

    public List<TaskResponse> toResponseList(List<Task> tasks) {

        return tasks.stream()
                .map(this::toResponse)
                .toList();
    }

    public void updateTask(Task existingTask, UpdateTaskRequest request) {
        existingTask.setTitle(request.getTitle());
        existingTask.setDescription(request.getDescription());
        existingTask.setStatus(request.getStatus());
        existingTask.setPriority(request.getPriority());
    }
}
