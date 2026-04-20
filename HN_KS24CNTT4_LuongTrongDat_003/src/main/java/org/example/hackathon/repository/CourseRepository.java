package org.example.hackathon.repository;

import java.util.*;

import org.example.hackathon.entity.Course;

public class CourseRepository {
    private List<Course> courses = new ArrayList<>();
    public List<Course> findAll() {
        return courses;
    }
    public void save(Course course) {
        courses.add(course);
    }
    public void deleteById(Long id) {
        courses.removeIf(c -> c.getId().equals(id));
    }
    public Course findById(Long id) {
        return courses.stream()
        .filter(c -> c.getId().equals(id))
        .findFirst()
        .orElse(null);
    }
}