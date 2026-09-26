package com.workflowhub.project.repository;

import com.workflowhub.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project , Long  > {

    @Query("SELECT p FROM Project p LEFT JOIN FETCH p.tasks WHERE p.id = :id")
    public Optional<Project> findByIdWithTasks(@Param("id") Long id);
}
