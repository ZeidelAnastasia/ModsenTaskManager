package com.example.taskManager.service;

import com.example.taskManager.entity.Project;
import com.example.taskManager.entity.Task;
import com.example.taskManager.security.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class PermissionService {

    private final SecurityUtils securityUtils;

    public boolean isAssignee(Task task) {

        if (task.getAssignee() == null) return false;

        return task.getAssignee()
                .getId()
                .equals(securityUtils.getCurrentUserId());
    }
}
