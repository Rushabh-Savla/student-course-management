package com.sga.repository;

import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Student Entity
 * Provides database operations for Student
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    /**
     * Find a student by email
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find all students with GPA above a certain value
     */
    List<Student> findByGpaGreaterThan(Double gpa);

    /**
     * Custom query to get student-course join information
     * Inner join between students and courses tables
     */
    @Query(value = "SELECT new com.sga.entity.StudentCourseDTO(" +
            "s.studentId, s.name, s.email, c.courseId, c.courseCode, c.courseName, c.instructor) " +
            "FROM Student s " +
            "INNER JOIN s.courses c " +
            "ORDER BY s.studentId, c.courseId")
    List<StudentCourseDTO> findAllStudentCourses();

    /**
     * Find student-course info for a specific student
     */
    @Query(value = "SELECT new com.sga.entity.StudentCourseDTO(" +
            "s.studentId, s.name, s.email, c.courseId, c.courseCode, c.courseName, c.instructor) " +
            "FROM Student s " +
            "INNER JOIN s.courses c " +
            "WHERE s.studentId = ?1 " +
            "ORDER BY c.courseId")
    List<StudentCourseDTO> findStudentCoursesByStudentId(Integer studentId);
}
