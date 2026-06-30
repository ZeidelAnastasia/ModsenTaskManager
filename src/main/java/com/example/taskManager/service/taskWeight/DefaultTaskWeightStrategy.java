package com.example.taskManager.service.taskWeight;

import com.example.taskManager.entity.Task;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDate;

@Component
public class DefaultTaskWeightStrategy implements TaskWeightStrategy {

    @Override
    public int calculateWeight(Task task) {

        int priorityWeight = switch (task.getPriority()) {

            case LOW -> 1;
            case MEDIUM -> 5;
            case HIGH -> 10;
        };

        long hoursLeft = Duration.between(
                LocalDate.now(),
                task.getDueDate()
        ).toHours();

        int deadlineWeight;

        if (hoursLeft <= 1) {
            deadlineWeight = 10;
        } else if (hoursLeft <= 3) {
            deadlineWeight = 5;
        } else {
            deadlineWeight = 1;
        }

        return priorityWeight + deadlineWeight;
    }
}
