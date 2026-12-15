package com.workflowhub.project.specification;


import com.workflowhub.domain.Priority;
import com.workflowhub.domain.ProjectStatus;
import com.workflowhub.project.entity.Project;
import org.springframework.data.jpa.domain.Specification;

public class ProjectSpecification {

    public static Specification<Project> hasStatus(ProjectStatus status) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("status"), status);
    }
    public static Specification<Project> hasPriority(Priority priority) {
        return (root,query,criteriaBuilder) ->
                criteriaBuilder.equal(root.get("priority"), priority);
    }
    public static Specification<Project> filter(ProjectStatus status,Priority priority, String search) {
        if (search != null) {
            search = search.trim();
        }
        Specification<Project> specification = ((root, query, criteriaBuilder) ->
                criteriaBuilder.conjunction());
        if (status != null) {
            specification = specification.and(hasStatus(status));
        }
        if (priority != null) {
            specification = specification.and(hasPriority(priority));
        }
        if(search !=null && !search.trim().isBlank()) {
            specification = specification.and(hasName(search));
        }
        return specification;
    }
    public static Specification<Project> hasName(String search) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + search.toLowerCase() + "%"
                );
    }
}
