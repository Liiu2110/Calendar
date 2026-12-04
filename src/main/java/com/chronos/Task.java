package com.chronos;

import java.time.LocalDate;
import java.util.UUID;
import java.util.ArrayList;
import java.util.List;

// Represents a task created by the user.
// Each task stores its details, dates, completion status, and priority.
public class Task {

    // Unique identifier used to distinguish tasks.
    private String id;

    // Basic information about the task.
    private String title;
    private String description;

    // The date the user plans to work on the task and its deadline.
    private LocalDate scheduledDate;
    private LocalDate deadline;

    // Tracks whether the task has been completed.
    private boolean completed;

    // Indicates the importance of the task.
    private String priority;

    // Empty constructor used when Jackson converts JSON into a Task object.
    public Task() {
    }

    // Constructor used to create a task with its main details.
    public Task(String title, String description,
                LocalDate scheduledDate, LocalDate deadline,
                String priority) {

        // Generate a unique ID for the new task.
        this.id = UUID.randomUUID().toString();

        this.title = title;
        this.description = description;
        this.scheduledDate = scheduledDate;
        this.deadline = deadline;

        // New tasks are incomplete by default.
        this.completed = false;

        this.priority = priority;
    }

    // Getters and setters allow other classes to access and modify task fields.

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(LocalDate scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    // Uses "is" as the getter prefix for a boolean field.
    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    // Tag system
    private List<String> tags = new ArrayList<>();

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags == null ? new ArrayList<>() : tags;
    }
}
