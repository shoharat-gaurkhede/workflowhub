package com.workflowhub.config;

import com.workflowhub.domain.TaskStatus;
import com.workflowhub.project.repository.ProjectRepository;
import com.workflowhub.task.model.Task;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;
import com.workflowhub.project.entity.Project;
import java.time.LocalDate;

@Component
@Profile("dev")
public class DevelopmentDataSeeder implements CommandLineRunner {

    private final ProjectRepository projectRepository;

    public DevelopmentDataSeeder(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    @Override
    public void run(String... args){
        if (projectRepository.count() > 0) {
            System.out.println("Seed data already exists. Skipping.");
            return;
        }

        System.out.println("Development data seeding started.");
        Project project = new Project();

        project.setName("WorkFlowHub");
        project.setDescription("A project and task management platform");
        project.setStatus(ProjectStatus.IN_PROGRESS);
        project.setPriority(Priority.HIGH);
        project.setStartDate(LocalDate.of(2026, 12, 1));
        project.setDueDate(LocalDate.of(2027, 3, 31));


        Task task = new Task(
                "Implement authentication",
                "Implement user login and registration APIs",
                TaskStatus.TODO,
                Priority.HIGH
        );
        project.addTask(task);
        Task task1 = new Task(
                "Build project management API",
                "Implement project creation, retrieval, update and deletion APIs",
                TaskStatus.IN_PROGRESS,
                Priority.HIGH
        );
        project.addTask(task1);
        Task task2 = new Task(
                "Write unit tests",
                "Write unit tests for project and task services",
                TaskStatus.TODO,
                Priority.MEDIUM
        );
        project.addTask(task2);

        Project project1 = new Project();
        project1.setName("Payment Gateway");
        project1.setDescription("Payment processing and transaction management");
        project1.setStatus(ProjectStatus.ACTIVE);
        project1.setPriority(Priority.MEDIUM);
        project1.setStartDate(LocalDate.of(2026, 12, 5));
        project1.setDueDate(LocalDate.of(2027, 4, 30));

        Task task3 = new Task(
                "Integrate payment provider",
                "Integrate an external payment provider and handle payment callbacks",
                TaskStatus.IN_PROGRESS,
                Priority.HIGH
        );
        project1.addTask(task3);

        Task task4 = new Task(
                "Implement transaction history",
                "Build APIs to retrieve and filter transaction records",
                TaskStatus.TODO,
                Priority.MEDIUM
        );
        project1.addTask(task4);

        Project savedProject = projectRepository.save(project);
        Project savedProject1 = projectRepository.save(project1);
        System.out.println("Saved project ID: " + savedProject.getId());
    }
}
