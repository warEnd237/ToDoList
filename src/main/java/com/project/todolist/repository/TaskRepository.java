package com.project.todolist.repository;

import com.project.todolist.model.Task;
import com.project.todolist.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for Task entity.
 * Extends JpaRepository to provide CRUD operations and custom queries.
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Find all tasks by status.
     * @param status the task status to filter by
     * @return list of tasks with the specified status
     */
    List<Task> findByStatus(TaskStatus status);

    /**
     * Find all tasks ordered by creation date descending.
     * @return list of tasks ordered by newest first
     */
    @Query("SELECT t FROM Task t ORDER BY t.createdAt DESC")
    List<Task> findAllOrderByCreatedAtDesc();

    /**
     * Find tasks by title containing the given keyword (case-insensitive).
     * @param keyword the keyword to search for in task titles
     * @return list of tasks with titles containing the keyword
     */
    @Query("SELECT t FROM Task t WHERE LOWER(t.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Task> findByTitleContainingIgnoreCase(@Param("keyword") String keyword);

    /**
     * Count tasks by status.
     * @param status the task status to count
     * @return number of tasks with the specified status
     */
    long countByStatus(TaskStatus status);
}
