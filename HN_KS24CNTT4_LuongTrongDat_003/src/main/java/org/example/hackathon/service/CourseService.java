package org.example.hackathon.service;

import java.util.List;

import org.example.hackathon.entity.Course;
import org.example.hackathon.repository.CourseRepository;

public class CourseService {
    private final CourseRepository repository = new CourseRepository();
    public List<Course> getAllCourses() {
        return repository.findAll();
    }
    public void addCourse(Course course) {
        repository.save(course);
    }
    public void updateCourse(Course course) {
        deleteCourse(course.getId());
        repository.save(course);
    }
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
    public Course getCourseById(Long id) {
        return repository.findById(id);
    }
}
