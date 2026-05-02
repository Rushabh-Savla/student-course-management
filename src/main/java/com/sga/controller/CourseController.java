package com.sga.controller;

import com.sga.entity.Course;
import com.sga.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller for Course Management
 * Handles all HTTP requests related to Course operations
 */
@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * Display list of all courses
     */
    @GetMapping
    public String listCourses(Model model) {
        try {
            List<Course> courses = courseService.getAllCourses();
            model.addAttribute("courses", courses);
            return "courses/list";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading courses: " + e.getMessage());
            return "courses/list";
        }
    }

    /**
     * Display course creation form
     */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        return "courses/create";
    }

    /**
     * Handle course creation form submission
     */
    @PostMapping("/create")
    public String createCourse(@ModelAttribute Course course, RedirectAttributes redirectAttributes) {
        try {
            courseService.createCourse(course);
            redirectAttributes.addFlashAttribute("success", "Course created successfully!");
            return "redirect:/sga/courses";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/courses/create";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Database error: " + e.getMessage());
            return "redirect:/sga/courses/create";
        }
    }

    /**
     * Display course details
     */
    @GetMapping("/{id}")
    public String viewCourse(@PathVariable Integer id, Model model) {
        try {
            Optional<Course> course = courseService.getCourseById(id);
            if (course.isPresent()) {
                model.addAttribute("course", course.get());
                model.addAttribute("enrolledStudents", course.get().getStudents());
                return "courses/view";
            } else {
                model.addAttribute("error", "Course not found");
                return "redirect:/sga/courses";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error loading course: " + e.getMessage());
            return "redirect:/sga/courses";
        }
    }

    /**
     * Display course update form
     */
    @GetMapping("/{id}/edit")
    public String showUpdateForm(@PathVariable Integer id, Model model) {
        try {
            Optional<Course> course = courseService.getCourseById(id);
            if (course.isPresent()) {
                model.addAttribute("course", course.get());
                return "courses/edit";
            } else {
                model.addAttribute("error", "Course not found");
                return "redirect:/sga/courses";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error loading course: " + e.getMessage());
            return "redirect:/sga/courses";
        }
    }

    /**
     * Handle course update form submission
     */
    @PostMapping("/{id}/edit")
    public String updateCourse(@PathVariable Integer id, @ModelAttribute Course course,
                              RedirectAttributes redirectAttributes) {
        try {
            course.setCourseId(id);
            courseService.updateCourse(course);
            redirectAttributes.addFlashAttribute("success", "Course updated successfully!");
            return "redirect:/sga/courses";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/courses/" + id + "/edit";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Database error: " + e.getMessage());
            return "redirect:/sga/courses/" + id + "/edit";
        }
    }

    /**
     * Delete a course
     */
    @GetMapping("/{id}/delete")
    public String deleteCourse(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            courseService.deleteCourse(id);
            redirectAttributes.addFlashAttribute("success", "Course deleted successfully!");
            return "redirect:/sga/courses";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting course: " + e.getMessage());
            return "redirect:/sga/courses";
        }
    }
}
