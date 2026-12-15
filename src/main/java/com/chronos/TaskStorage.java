
package com.chronos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
public class TaskStorage {

    private final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    private final File file = new File("data/tasks.json");

    private List<Task> tasks = new ArrayList<>();

    @PostConstruct
    public void loadTasks() {
        try {
            if (file.exists()) {
                tasks = mapper.readValue(
                    file,
                    new TypeReference<List<Task>>() {}
                );
            } else {
                saveTasks();
            }
        } catch (Exception e) {
            throw new RuntimeException("Could not load tasks", e);
        }
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void saveTasks() {
        try {
            file.getParentFile().mkdirs();
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(file, tasks);
        } catch (Exception e) {
            throw new RuntimeException("Could not save tasks", e);
        }
    }
}
