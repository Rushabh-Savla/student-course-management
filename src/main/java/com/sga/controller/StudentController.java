package com.sga.controller;

import com.sga.entity.Course;
import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;
import com.sga.service.CourseService;
import com.sga.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * Controller for Student Management
 * Handles all HTTP requests related to Student operations
 */
@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private CourseService courseService;

    /**
     * Display list of all students
     */
    @GetMapping
    public String listStudents(Model model) {
        try {
            List<Student> students = studentService.getAllStudents();
            model.addAttribute("students", students);
            return "students/list";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading students: " + e.getMessage());
            return "students/list";
        }
    }

    /**
     * Display student creation form
     */
    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/create";
    }

    /**
     * Handle student creation form submission
     */
    @PostMapping("/create")
    public String createStudent(@ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        try {
            studentService.createStudent(student);
            redirectAttributes.addFlashAttribute("success", "Student created successfully!");
            return "redirect:/sga/students";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/students/create";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Database error: " + e.getMessage());
            return "redirect:/sga/students/create";
        }
    }

    /**
     * Display student details
     */
    @GetMapping("/{id}")
    public String viewStudent(@PathVariable Integer id, Model model) {
        try {
            Optional<Student> student = studentService.getStudentById(id);
            if (student.isPresent()) {
                model.addAttribute("student", student.get());
                List<Course> availableCourses = courseService.getAllCourses();
                availableCourses.removeAll(student.get().getCourses());
                model.addAttribute("availableCourses", availableCourses);
                model.addAttribute("enrolledCourses", student.get().getCourses());
                return "students/view";
            } else {
                model.addAttribute("error", "Student not found");
                return "redirect:/sga/students";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error loading student: " + e.getMessage());
            return "redirect:/sga/students";
        }
    }

    /**
     * Display student update form
     */
    @GetMapping("/{id}/edit")
    public String showUpdateForm(@PathVariable Integer id, Model model) {
        try {
            Optional<Student> student = studentService.getStudentById(id);
            if (student.isPresent()) {
                model.addAttribute("student", student.get());
                return "students/edit";
            } else {
                model.addAttribute("error", "Student not found");
                return "redirect:/sga/students";
            }
        } catch (Exception e) {
            model.addAttribute("error", "Error loading student: " + e.getMessage());
            return "redirect:/sga/students";
        }
    }

    /**
     * Handle student update form submission
     */
    @PostMapping("/{id}/edit")
    public String updateStudent(@PathVariable Integer id, @ModelAttribute Student student, 
                               RedirectAttributes redirectAttributes) {
        try {
            student.setStudentId(id);
            studentService.updateStudent(student);
            redirectAttributes.addFlashAttribute("success", "Student updated successfully!");
            return "redirect:/sga/students";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/students/" + id + "/edit";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Database error: " + e.getMessage());
            return "redirect:/sga/students/" + id + "/edit";
        }
    }

    /**
     * Delete a student
     */
    @GetMapping("/{id}/delete")
    public String deleteStudent(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            studentService.deleteStudent(id);
            redirectAttributes.addFlashAttribute("success", "Student deleted successfully!");
            return "redirect:/sga/students";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error deleting student: " + e.getMessage());
            return "redirect:/sga/students";
        }
    }

    /**
     * Display all student-course enrollments (inner join view)
     */
    @GetMapping("/enrollments/view")
    public String viewEnrollments(Model model) {
        try {
            List<StudentCourseDTO> enrollments = studentService.getAllStudentCourses();
            model.addAttribute("enrollments", enrollments);
            return "students/enrollments";
        } catch (Exception e) {
            model.addAttribute("error", "Error loading enrollments: " + e.getMessage());
            return "students/enrollments";
        }
    }

    /**
     * Enroll student in a course
     */
    @PostMapping("/{studentId}/enroll/{courseId}")
    public String enrollCourse(@PathVariable Integer studentId, @PathVariable Integer courseId,
                              RedirectAttributes redirectAttributes) {
        try {
            studentService.enrollStudentInCourse(studentId, courseId);
            redirectAttributes.addFlashAttribute("success", "Student enrolled in course successfully!");
            return "redirect:/sga/students/" + studentId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/students/" + studentId;
        }
    }

    /**
     * Remove student from a course
     */
    @GetMapping("/{studentId}/drop/{courseId}")
    public String dropCourse(@PathVariable Integer studentId, @PathVariable Integer courseId,
                            RedirectAttributes redirectAttributes) {
        try {
            studentService.removeStudentFromCourse(studentId, courseId);
            redirectAttributes.addFlashAttribute("success", "Student dropped from course successfully!");
            return "redirect:/sga/students/" + studentId;
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Error: " + e.getMessage());
            return "redirect:/sga/students/" + studentId;
        }
    }
}
