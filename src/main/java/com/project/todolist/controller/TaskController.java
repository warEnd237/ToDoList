package com.project.todolist.controller;

import com.project.todolist.dto.TaskCreateRequest;
import com.project.todolist.dto.TaskResponse;
import com.project.todolist.dto.TaskUpdateRequest;
import com.project.todolist.exception.ErrorResponse;
import com.project.todolist.model.TaskStatus;
import com.project.todolist.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for managing tasks.
 * Provides CRUD operations and additional functionality for task management.
 * Follows RESTful API design principles.
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Task Management", description = "API for managing to-do tasks")
public class TaskController {

    private final TaskService taskService;

    /**
     * Create a new task.
     */
    @PostMapping
    @Operation(summary = "Create a new task", description = "Creates a new task with the provided information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Task created successfully",
                    content = @Content(schema = @Schema(implementation = TaskResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<TaskResponse> createTask(
            @Valid @RequestBody TaskCreateRequest request) {
        log.info("POST /api/tasks - Creating new task");
        
        TaskResponse response = taskService.createTask(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    /**
     * Get all tasks, optionally filtered by status.
     */
    @GetMapping
    @Operation(summary = "Get all tasks", description = "Retrieves all tasks, optionally filtered by status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tasks retrieved successfully",
                    content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> getAllTasks(
            @Parameter(description = "Filter tasks by status")
            @RequestParam(required = false) TaskStatus status) {
        log.info("GET /api/tasks - Retrieving all tasks with status filter: {}", status);
        
        List<TaskResponse> tasks = taskService.getAllTasks(status);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get a specific task by ID.
     */
    @GetMapping("/{id}")
    @Operation(summary = "Get task by ID", description = "Retrieves a specific task by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task found",
                    content = @Content(schema = @Schema(implementation = TaskResponse.class))),
            @ApiResponse(responseCode = "404", description = "Task not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<TaskResponse> getTaskById(
            @Parameter(description = "Task ID", required = true)
            @PathVariable Long id) {
        log.info("GET /api/tasks/{} - Retrieving task by ID", id);
        
        TaskResponse task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    /**
     * Update an existing task.
     */
    @PutMapping("/{id}")
    @Operation(summary = "Update task", description = "Updates an existing task with the provided information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task updated successfully",
                    content = @Content(schema = @Schema(implementation = TaskResponse.class))),
            @ApiResponse(responseCode = "404", description = "Task not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<TaskResponse> updateTask(
            @Parameter(description = "Task ID", required = true)
            @PathVariable Long id,
            @Valid @RequestBody TaskUpdateRequest request) {
        log.info("PUT /api/tasks/{} - Updating task", id);
        
        TaskResponse updatedTask = taskService.updateTask(id, request);
        return ResponseEntity.ok(updatedTask);
    }

    /**
     * Delete a task.
     */
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete task", description = "Deletes a task by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Task deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Task not found",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public ResponseEntity<Void> deleteTask(
            @Parameter(description = "Task ID", required = true)
            @PathVariable Long id) {
        log.info("DELETE /api/tasks/{} - Deleting task", id);
        
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Search tasks by title keyword.
     */
    @GetMapping("/search")
    @Operation(summary = "Search tasks", description = "Searches tasks by title keyword")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Search completed successfully",
                    content = @Content(schema = @Schema(implementation = TaskResponse.class)))
    })
    public ResponseEntity<List<TaskResponse>> searchTasks(
            @Parameter(description = "Search keyword for task titles")
            @RequestParam(required = false) String keyword) {
        log.info("GET /api/tasks/search - Searching tasks with keyword: {}", keyword);
        
        List<TaskResponse> tasks = taskService.searchTasksByTitle(keyword);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get task statistics.
     */
    @GetMapping("/statistics")
    @Operation(summary = "Get task statistics", description = "Retrieves task count statistics by status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Statistics retrieved successfully")
    })
    public ResponseEntity<TaskService.TaskStatistics> getTaskStatistics() {
        log.info("GET /api/tasks/statistics - Retrieving task statistics");
        
        TaskService.TaskStatistics statistics = taskService.getTaskStatistics();
        return ResponseEntity.ok(statistics);
    }
}
