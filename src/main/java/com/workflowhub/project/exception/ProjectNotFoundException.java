package com.workflowhub.project.exception;

public class ProjectNotFoundException extends RuntimeException{

    public ProjectNotFoundException(Long id) {
        super("Project with" + id + "not found");
    }
}
