package com.project.todolist.dto;

import com.project.todolist.model.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO for task responses.
 * Contains all task information including timestamps.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Response object containing task information")
public class TaskResponse {

    @Schema(description = "Task unique identifier", example = "1")
    private Long id;

    @Schema(description = "Task title", example = "Complete project documentation")
    private String title;

    @Schema(description = "Task description", example = "Write comprehensive documentation for the API")
    private String description;

    @Schema(description = "Task status", example = "TODO")
    private TaskStatus status;

    @Schema(description = "Task creation timestamp", example = "2024-01-15T10:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Task last update timestamp", example = "2024-01-15T14:45:00")
    private LocalDateTime updatedAt;
}
