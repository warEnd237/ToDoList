package com.project.todolist.model;

/**
 * Enumeration representing the different states of a task.
 * Following the requirement: à faire, en cours, terminé (to do, in progress, completed)
 */
public enum TaskStatus {
    TODO("To Do"),
    IN_PROGRESS("In Progress"),
    COMPLETED("Completed");

    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
