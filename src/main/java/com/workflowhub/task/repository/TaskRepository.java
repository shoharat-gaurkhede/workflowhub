package com.workflowhub.task.repository;

import com.workflowhub.domain.Priority;
import com.workflowhub.domain.TaskStatus;
import com.workflowhub.task.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(TaskStatus status);
    List<Task> findByPriority(Priority priority);

    List<Task> findByTitleContainingIgnoreCase(String title);
}
