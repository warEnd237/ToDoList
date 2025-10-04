package com.project.todolist.service;

import com.project.todolist.dto.TaskCreateRequest;
import com.project.todolist.dto.TaskResponse;
import com.project.todolist.dto.TaskUpdateRequest;
import com.project.todolist.exception.TaskNotFoundException;
import com.project.todolist.model.Task;
import com.project.todolist.model.TaskStatus;
import com.project.todolist.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Service class for managing tasks.
 * Contains business logic and coordinates with the repository layer.
 * Follows SOLID principles and implements proper error handling.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;

    /**
     * Create a new task.
     * @param request the task creation request
     * @return the created task response
     */
    public TaskResponse createTask(TaskCreateRequest request) {
        log.info("Creating new task with title: {}", request.getTitle());
        
        Task task = new Task(
                request.getTitle(),
                request.getDescription(),
                request.getStatus() != null ? request.getStatus() : TaskStatus.TODO
        );
        
        Task savedTask = taskRepository.save(task);
        log.info("Task created successfully with id: {}", savedTask.getId());
        
        return mapToResponse(savedTask);
    }

    /**
     * Get all tasks, optionally filtered by status.
     * @param status optional status filter
     * @return list of task responses
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(TaskStatus status) {
        log.info("Retrieving all tasks with status filter: {}", status);
        
        List<Task> tasks;
        if (status != null) {
            tasks = taskRepository.findByStatus(status);
        } else {
            tasks = taskRepository.findAllOrderByCreatedAtDesc();
        }
        
        log.info("Found {} tasks", tasks.size());
        return tasks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get a task by its ID.
     * @param id the task ID
     * @return the task response
     * @throws TaskNotFoundException if task is not found
     */
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id) {
        log.info("Retrieving task with id: {}", id);
        
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        
        return mapToResponse(task);
    }

    /**
     * Update an existing task.
     * @param id the task ID
     * @param request the task update request
     * @return the updated task response
     * @throws TaskNotFoundException if task is not found
     */
    public TaskResponse updateTask(Long id, TaskUpdateRequest request) {
        log.info("Updating task with id: {}", id);
        
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        
        // Update only non-null fields (partial update)
        if (request.getTitle() != null && !request.getTitle().trim().isEmpty()) {
            existingTask.setTitle(request.getTitle().trim());
        }
        
        if (request.getDescription() != null) {
            existingTask.setDescription(request.getDescription().trim());
        }
        
        if (request.getStatus() != null) {
            existingTask.setStatus(request.getStatus());
        }
        
        Task updatedTask = taskRepository.save(existingTask);
        log.info("Task updated successfully with id: {}", updatedTask.getId());
        
        return mapToResponse(updatedTask);
    }

    /**
     * Delete a task by its ID.
     * @param id the task ID
     * @throws TaskNotFoundException if task is not found
     */
    public void deleteTask(Long id) {
        log.info("Deleting task with id: {}", id);
        
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        
        taskRepository.deleteById(id);
        log.info("Task deleted successfully with id: {}", id);
    }

    /**
     * Search tasks by title keyword.
     * @param keyword the search keyword
     * @return list of matching task responses
     */
    @Transactional(readOnly = true)
    public List<TaskResponse> searchTasksByTitle(String keyword) {
        log.info("Searching tasks by title keyword: {}", keyword);
        
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllTasks(null);
        }
        
        List<Task> tasks = taskRepository.findByTitleContainingIgnoreCase(keyword.trim());
        log.info("Found {} tasks matching keyword: {}", tasks.size(), keyword);
        
        return tasks.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Get task statistics by status.
     * @return map of status counts
     */
    @Transactional(readOnly = true)
    public TaskStatistics getTaskStatistics() {
        log.info("Retrieving task statistics");
        
        long todoCount = taskRepository.countByStatus(TaskStatus.TODO);
        long inProgressCount = taskRepository.countByStatus(TaskStatus.IN_PROGRESS);
        long completedCount = taskRepository.countByStatus(TaskStatus.COMPLETED);
        long totalCount = taskRepository.count();
        
        return new TaskStatistics(todoCount, inProgressCount, completedCount, totalCount);
    }

    /**
     * Map Task entity to TaskResponse DTO.
     * @param task the task entity
     * @return the task response DTO
     */
    private TaskResponse mapToResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getCreatedAt(),
                task.getUpdatedAt()
        );
    }

    /**
     * Inner class for task statistics.
     */
    public static class TaskStatistics {
        private final long todoCount;
        private final long inProgressCount;
        private final long completedCount;
        private final long totalCount;

        public TaskStatistics(long todoCount, long inProgressCount, long completedCount, long totalCount) {
            this.todoCount = todoCount;
            this.inProgressCount = inProgressCount;
            this.completedCount = completedCount;
            this.totalCount = totalCount;
        }

        public long getTodoCount() { return todoCount; }
        public long getInProgressCount() { return inProgressCount; }
        public long getCompletedCount() { return completedCount; }
        public long getTotalCount() { return totalCount; }
    }
}
