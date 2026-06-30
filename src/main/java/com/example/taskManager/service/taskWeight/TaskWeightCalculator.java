package com.example.taskManager.service.taskWeight;

import com.example.taskManager.entity.Task;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TaskWeightCalculator {

    private final TaskWeightStrategy strategy;

    public int calculate(Task task) {

        return strategy.calculateWeight(task);
    }
}
