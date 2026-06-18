package com.example.taskManager.taskWeight;

import com.example.taskManager.entity.Task;

public interface TaskWeightStrategy {

    int calculateWeight(Task task);
}
