package com.sga.service;

import com.sga.entity.Course;
import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;
import com.sga.repository.CourseRepository;
import com.sga.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for Student
 */
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    /**
     * Create a new student
     */
    @Override
    public Student createStudent(Student student) {
        // Check if email already exists
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

    /**
     * Get student by ID
     */
    @Override
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

    /**
     * Get all students
     */
    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Update an existing student
     */
    @Override
    public Student updateStudent(Student student) {
        if (!studentRepository.existsById(student.getStudentId())) {
            throw new IllegalArgumentException("Student not found with ID: " + student.getStudentId());
        }
        return studentRepository.save(student);
    }

    /**
     * Delete a student
     */
    @Override
    public void deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }
        studentRepository.deleteById(id);
    }

    /**
     * Find student by email
     */
    @Override
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    /**
     * Find students with GPA greater than specified value
     */
    @Override
    public List<Student> findStudentsWithHighGPA(Double gpa) {
        return studentRepository.findByGpaGreaterThan(gpa);
    }

    /**
     * Get all student-course enrollments (inner join)
     */
    @Override
    public List<StudentCourseDTO> getAllStudentCourses() {
        return studentRepository.findAllStudentCourses();
    }

    /**
     * Get student-course enrollments for a specific student
     */
    @Override
    public List<StudentCourseDTO> getStudentCoursesByStudentId(Integer studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Student not found with ID: " + studentId);
        }
        return studentRepository.findStudentCoursesByStudentId(studentId);
    }

    /**
     * Enroll a student in a course
     */
    @Override
    public void enrollStudentInCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with ID: " + courseId));
        
        // Check if student is already enrolled
        if (student.getCourses().contains(course)) {
            throw new IllegalArgumentException("Student is already enrolled in this course");
        }
        
        student.getCourses().add(course);
        studentRepository.save(student);
    }

    /**
     * Remove a student from a course
     */
    @Override
    public void removeStudentFromCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with ID: " + courseId));
        
        student.getCourses().remove(course);
        studentRepository.save(student);
    }
}
