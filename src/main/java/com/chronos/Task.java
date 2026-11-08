
package com.chronos;

import java.time.LocalDate;
import java.util.UUID;

public class Task {

    private String id;
    private String title;
    private String description;
    private LocalDate scheduledDate;
    private LocalDate deadline;
    private boolean completed;
    private String priority;

    public Task() {
    }

    public Task(String title, String description,
                LocalDate scheduledDate, LocalDate deadline,
                String priority) {

        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.scheduledDate = scheduledDate;
        this.deadline = deadline;
        this.completed = false;
        this.priority = priority;
    }

    // Getters and setters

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
}
