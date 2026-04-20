package org.example.hackathon.controller;

import org.example.hackathon.entity.Course;
import org.example.hackathon.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class CourseController {
    private final CourseService service = new CourseService();
    @GetMapping("/")
    public String listCourses(Model model) {
        model.addAllAttributes("courses", service.getAllCourses());
        return "index"; 
    }
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAllAttributes("course", new Course());
        return "add-course";
    }
    @GetMapping("/save")
    public String saveCourse(@ModelAttribute Course course) {
        service.addCourse(course);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribites("course", service.getCourseById(id));
        return "edit-course";
    }
    @PostMapping("/update")
    public String updateCourse(@ModelAttribute Course course) {
        service.updateCourse(course);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id) {
        service.deleteCourse(id);
        return "redirect:/";
    }
}
