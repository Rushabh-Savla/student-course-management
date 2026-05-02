package com.sga.service;

import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;

import java.util.List;
import java.util.Optional;

/**
 * Service Interface for Student
 */
public interface StudentService {
    
    Student createStudent(Student student);
    
    Optional<Student> getStudentById(Integer id);
    
    List<Student> getAllStudents();
    
    Student updateStudent(Student student);
    
    void deleteStudent(Integer id);
    
    Optional<Student> findByEmail(String email);
    
    List<Student> findStudentsWithHighGPA(Double gpa);
    
    List<StudentCourseDTO> getAllStudentCourses();
    
    List<StudentCourseDTO> getStudentCoursesByStudentId(Integer studentId);
    
    void enrollStudentInCourse(Integer studentId, Integer courseId);
    
    void removeStudentFromCourse(Integer studentId, Integer courseId);
}
