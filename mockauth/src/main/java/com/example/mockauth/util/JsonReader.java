package com.example.mockauth.util;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStream;
import java.util.Map;

public class JsonReader {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * ✅ Reads a JSON file from the classpath (e.g., resources/responses/success.json)
     * @param fileName name of the JSON file (like "success.json" or "failure.json")
     * @return Map representing the JSON contents
     */
    public static Map<String, Object> readJsonFile(String fileName) {
        try {
            // ✅ Build the correct resource path
            String fullPath = "responses/" + fileName;

            // ✅ Load from classpath
            ClassPathResource resource = new ClassPathResource(fullPath);

            // ✅ Check existence
            if (!resource.exists()) {
                throw new RuntimeException("File not found in classpath: " + fullPath);
            }

            // ✅ Read as stream
            try (InputStream inputStream = resource.getInputStream()) {
                return objectMapper.readValue(inputStream, new TypeReference<Map<String, Object>>() {});
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error reading JSON file: " + fileName + " — " + e.getMessage(), e);
        }
    }
}
