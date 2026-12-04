
package com.chronos;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Component
public class TagStorage {

    private final ObjectMapper mapper = new ObjectMapper();

    private final File file = new File("data/tags.json");

    private List<Tag> tags = new ArrayList<>();

    @PostConstruct
    public void loadTags() {
        try {
            file.getParentFile().mkdirs();

            if (file.exists()) {
                tags = mapper.readValue(
                    file,
                    new TypeReference<List<Tag>>() {}
                );
            }

            if (tags == null) {
                tags = new ArrayList<>();
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Could not load tags", e
            );
        }
    }

    public List<Tag> getTags() {
        return tags;
    }

    public void saveTags() {
        try {
            file.getParentFile().mkdirs();

            mapper.writerWithDefaultPrettyPrinter()
                .writeValue(file, tags);

        } catch (Exception e) {
            throw new RuntimeException(
                "Could not save tags", e
            );
        }
    }
}

