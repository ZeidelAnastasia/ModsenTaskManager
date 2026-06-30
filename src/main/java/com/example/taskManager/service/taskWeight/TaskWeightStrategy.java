package com.example.taskManager.service.taskWeight;

import com.example.taskManager.entity.Task;

public interface TaskWeightStrategy {

    int calculateWeight(Task task);
}
