package com.example.taskManager.dto;

import com.example.taskManager.entity.enums.TaskPriority;
import com.example.taskManager.entity.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Filter parameters for task search")
public class TaskFilterDTO {

        private String projectId;

        private TaskStatus status;

        private LocalDate dueDateFrom;

        private LocalDate dueDateTo;

        private String title;

        private List<String> tagsName;

        private TaskPriority priority;

        private String sortBy = "createdAt";

        private String direction = "DESC";

        private int page = 0;

        private int size = 10;
}
