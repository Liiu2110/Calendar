package com.chronos;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

// Handles HTTP requests from the frontend related to tasks.
// @RestController allows methods to return data directly as JSON.
@RestController

// All endpoints in this class begin with /api/tasks.
@RequestMapping("/api/tasks")
public class TaskController {

    // Provides access to the task list and JSON storage methods.
    private final TaskStorage storage;

    // Constructor injection allows Spring to provide TaskStorage.
    public TaskController(TaskStorage storage) {
        this.storage = storage;
    }

    // GET request: retrieve and return all tasks.
    @GetMapping
    public List<Task> getTasks() {
        return storage.getTasks();
    }

    // POST request: create and save a new task.
    @PostMapping
    public Task createTask(@RequestBody Task task) {

        // Assign a unique ID and set the initial completion status.
        task.setId(UUID.randomUUID().toString());
        task.setCompleted(false);

        // Add the task to the list and save the updated data.
        storage.getTasks().add(task);
        storage.saveTasks();

        // Return the newly created task to the frontend.
        return task;
    }

    // PUT request: update an existing task using its ID.
    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable String id,
            @RequestBody Task updatedTask) {

        // Search through the stored tasks for the matching ID.
        for (Task task : storage.getTasks()) {

            if (task.getId().equals(id)) {

                // Replace the existing task information with the new values.
                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setScheduledDate(updatedTask.getScheduledDate());
                task.setDeadline(updatedTask.getDeadline());
                task.setPriority(updatedTask.getPriority());
                task.setCompleted(updatedTask.isCompleted());

                // Save the changes to the JSON file.
                storage.saveTasks();

                return task;
            }
        }

        // Throw an error if no task with the given ID exists.
        throw new RuntimeException("Task not found");
    }

    // DELETE request: remove a task using its ID.
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {

        // removeIf removes every task that matches the given ID.
        storage.getTasks().removeIf(
            task -> task.getId().equals(id)
        );

        // Save the updated task list after deletion.
        storage.saveTasks();
    }
}
