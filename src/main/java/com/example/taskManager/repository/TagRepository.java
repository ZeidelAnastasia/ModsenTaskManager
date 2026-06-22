package com.example.taskManager.repository;

import com.example.taskManager.entity.Tag;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface TagRepository
        extends MongoRepository<Tag, String> {

    Optional<Tag> findByNameIgnoreCase(String name);

    List<Tag> findByNameIn(List<String> names);

    boolean existsByNameIgnoreCase(String name);
}
