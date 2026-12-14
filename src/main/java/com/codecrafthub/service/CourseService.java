package com.codecrafthub.service;

import com.codecrafthub.model.Course;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final String DATA_FILE = "courses.json";
    private final ObjectMapper objectMapper = new ObjectMapper();

    // Load all courses from courses.json (creates file automatically if missing)
    public List<Course> loadCourses() throws IOException {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            saveCourses(new ArrayList<>());
            return new ArrayList<>();
        }
        if (file.length() == 0) {
            return new ArrayList<>();
        }
        return objectMapper.readValue(file, new TypeReference<List<Course>>() {
        });
    }

    // Save courses list back to courses.json
    public void saveCourses(List<Course> courses) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(DATA_FILE), courses);
    }

    // Generate next auto-increment ID starting from 1
    public Integer getNextId(List<Course> courses) {
        return courses.stream()
                .mapToInt(Course::getId)
                .max()
                .orElse(0) + 1;
    }
}
