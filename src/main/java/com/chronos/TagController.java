
package com.chronos;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagStorage tagStorage;
    private final TaskStorage taskStorage;

    public TagController(
            TagStorage tagStorage,
            TaskStorage taskStorage) {

        this.tagStorage = tagStorage;
        this.taskStorage = taskStorage;
    }

    // Get all tags
    @GetMapping
    public ResponseEntity<?> getTags() {
        return ResponseEntity.ok(tagStorage.getTags());
    }

    // Create a tag
    @PostMapping
    public ResponseEntity<?> createTag(@RequestBody Tag tag) {

        if (tag.getName() == null ||
                tag.getName().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                .body("Tag name is required.");
        }

        String name = tag.getName().trim();

        if (name.length() > 30) {
            return ResponseEntity.badRequest()
                .body("Tag name cannot exceed 30 characters.");
        }

        boolean exists = tagStorage.getTags()
            .stream()
            .anyMatch(existing ->
                existing.getName().equalsIgnoreCase(name)
            );

        if (exists) {
            return ResponseEntity.badRequest()
                .body("This tag already exists.");
        }

        String color = tag.getColor();

        if (color == null ||
                !color.matches("#[0-9a-fA-F]{6}")) {
            color = "#808080";
        }

        Tag newTag = new Tag(name, color);

        tagStorage.getTags().add(newTag);
        tagStorage.saveTags();

        return ResponseEntity.ok(newTag);
    }

    // Delete a tag
    @DeleteMapping("/{name}")
    public ResponseEntity<?> deleteTag(
            @PathVariable String name) {

        boolean removed = tagStorage.getTags()
            .removeIf(tag ->
                tag.getName().equalsIgnoreCase(name)
            );

        if (!removed) {
            return ResponseEntity.notFound().build();
        }

        // Remove deleted tag from all tasks
        for (Task task : taskStorage.getTasks()) {

            if (task.getTags() != null) {
                task.getTags().removeIf(
                    tag -> tag.equalsIgnoreCase(name)
                );
            }
        }

        tagStorage.saveTags();
        taskStorage.saveTasks();

        return ResponseEntity.ok().build();
    }
}
