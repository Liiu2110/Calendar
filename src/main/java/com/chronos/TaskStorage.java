package com.chronos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

// Manages loading and saving tasks using a local JSON file.
// @Component allows Spring to create and manage this class.
@Component
public class TaskStorage {

    // ObjectMapper converts Java objects to JSON and JSON back to Java objects.
    // JavaTimeModule allows Jackson to handle LocalDate fields.
    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    // Location of the file used to store task information.
    private final File file = new File("data/tasks.json");

    // In-memory list containing all currently loaded tasks.
    private List<Task> tasks = new ArrayList<>();

    // @PostConstruct runs this method automatically after the component is created.
    // It loads previously saved tasks when the application starts.
    @PostConstruct
    public void loadTasks() {
        try {

            // If the JSON file exists, read its contents into the task list.
            if (file.exists()) {
                tasks = mapper.readValue(
                    file,
                    new TypeReference<List<Task>>() {}
                );

            } else {
                // If no file exists yet, create one by saving an empty task list.
                saveTasks();
            }

        } catch (Exception e) {

            // Stop the application from silently continuing if loading fails.
            throw new RuntimeException("Could not load tasks", e);
        }
    }

    // Returns the current list of tasks.
    public List<Task> getTasks() {
        return tasks;
    }

    // Saves the current task list to the JSON file.
    public void saveTasks() {
        try {

            // Create the data directory if it does not already exist.
            file.getParentFile().mkdirs();

            // Write the task list as formatted JSON.
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(file, tasks);

        } catch (Exception e) {

            // Report an error if the file cannot be saved.
            throw new RuntimeException("Could not save tasks", e);
        }
    }
}
