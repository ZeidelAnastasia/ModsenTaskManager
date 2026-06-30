package com.example.taskManager.service;

import com.example.taskManager.entity.Project;
import com.example.taskManager.entity.Task;
import com.example.taskManager.common.exception.AccessDeniedException;
import com.example.taskManager.common.exception.ResourceNotFoundException;
import com.example.taskManager.repository.ProjectRepository;
import com.example.taskManager.common.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PermissionService {

    private final SecurityUtils securityUtils;
    private final ProjectRepository projectRepository;

    public boolean isAssignee(Task task) {

        if (task.getAssignee() == null) return false;

        return task.getAssignee()
                .getId()
                .equals(securityUtils.getCurrentUserId());
    }

    public boolean isOwner(Task task) {

        Project project = projectRepository.findById(task.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        return project
                .getOwner()
                .getId()
                .equals(securityUtils.getCurrentUserId());
    }

    public void validateOwner(
            Project project
    ) {

        if (!project.getOwner()
                .getId()
                .equals(securityUtils.getCurrentUserId())) {

            throw new AccessDeniedException(
                    "You are not owner of this project"
            );
        }
    }
}
