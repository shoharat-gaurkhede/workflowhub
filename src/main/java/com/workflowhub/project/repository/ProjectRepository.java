package com.workflowhub.project.repository;

import com.workflowhub.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

//JpaRepository gives you:
//        - CRUD operations.
//        - Pagination and sorting.
//- Basic database operations.
//        But for dynamic filtering, we need one more interface:
//JpaSpecificationExecutor doesn't replace JpaRepository. It adds dynamic query capabilities alongside your existing repository functionality
public interface ProjectRepository extends JpaRepository<Project , Long  >, JpaSpecificationExecutor<Project> {

    @Query("SELECT p FROM Project p LEFT JOIN FETCH p.tasks WHERE p.id = :id")
    public Optional<Project> findByIdWithTasks(@Param("id") Long id);
}
