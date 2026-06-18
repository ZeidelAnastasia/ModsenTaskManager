package com.example.taskManager.entity;

import com.example.taskManager.entity.enums.ProjectStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "projects")
public class Project {

    @Id
    private String id;

    private String name;

    @DBRef
    private User ownerId;

    private ProjectStatus status;

    private LocalDateTime createdAt;
}
