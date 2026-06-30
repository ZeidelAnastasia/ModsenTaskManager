package com.example.taskManager.service.event;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class TaskEventListener {

    @EventListener
    public void handleTaskCreated(TaskCreatedEvent event) {

        log.info(
                "Task created. id: {}, title: {}, projectId: {}",
                event.task().getId(),
                event.task().getTitle(),
                event.task().getProjectId()
        );
    }

    @EventListener
    public void handleTaskDeleted(TaskDeletedEvent event) {

        log.info(
                "Task deleted. id: {}, title: {}",
                event.taskId(),
                event.taskTitle()
        );
    }

    @EventListener
    public void handleStatusChanged(TaskStatusChangedEvent event) {

        log.info(
                "Task status changed. id: {}, new status: {}, user: {}",
                event.taskId(),
                event.status(),
                event.userId()
        );
    }
}
