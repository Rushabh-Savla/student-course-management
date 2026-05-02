package com.sga.repository;

import com.sga.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Course Entity
 * Provides database operations for Course
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    /**
     * Find a course by course code
     */
    Optional<Course> findByCourseCode(String courseCode);

    /**
     * Find all courses for a given semester
     */
    List<Course> findBySemester(String semester);

    /**
     * Find all courses taught by a specific instructor
     */
    List<Course> findByInstructor(String instructor);

    /**
     * Find courses with credits greater than a specified value
     */
    List<Course> findByCreditsGreaterThanEqual(Integer credits);

    /**
     * Custom query to find courses with enrolled students
     */
    @Query(value = "SELECT c FROM Course c WHERE SIZE(c.students) > 0 ORDER BY c.courseId")
    List<Course> findCoursesWithEnrolledStudents();
}
