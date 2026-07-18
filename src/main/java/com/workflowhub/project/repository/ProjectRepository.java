package com.workflowhub.project.repository;

import com.workflowhub.project.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project , Long  > {

    public Project findById(String id);
}
