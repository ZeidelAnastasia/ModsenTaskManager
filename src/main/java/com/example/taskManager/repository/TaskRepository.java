package com.example.taskManager.repository;

import com.example.taskManager.entity.Task;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TaskRepository extends MongoRepository<Task, String> {

    void deleteByProjectId(String projectId);
}
