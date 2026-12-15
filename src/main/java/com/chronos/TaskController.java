
package com.chronos;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskStorage storage;

    public TaskController(TaskStorage storage) {
        this.storage = storage;
    }

    // View all tasks
    @GetMapping
    public List<Task> getTasks() {
        return storage.getTasks();
    }

    // Create a task
    @PostMapping
    public Task createTask(@RequestBody Task task) {

        task.setId(UUID.randomUUID().toString());
        task.setCompleted(false);

        storage.getTasks().add(task);
        storage.saveTasks();

        return task;
    }

    // Edit a task
    @PutMapping("/{id}")
    public Task updateTask(
            @PathVariable String id,
            @RequestBody Task updatedTask) {

        for (Task task : storage.getTasks()) {

            if (task.getId().equals(id)) {

                task.setTitle(updatedTask.getTitle());
                task.setDescription(updatedTask.getDescription());
                task.setScheduledDate(updatedTask.getScheduledDate());
                task.setDeadline(updatedTask.getDeadline());
                task.setPriority(updatedTask.getPriority());
                task.setCompleted(updatedTask.isCompleted());

                storage.saveTasks();

                return task;
            }
        }

        throw new RuntimeException("Task not found");
    }

    // Delete a task
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable String id) {

        storage.getTasks().removeIf(
            task -> task.getId().equals(id)
        );

        storage.saveTasks();
    }
}
