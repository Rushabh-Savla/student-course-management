package com.sga.repository;

import com.sga.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

        Optional<Course> findByCourseCode(String courseCode);

        List<Course> findBySemester(String semester);

        List<Course> findByInstructor(String instructor);

        List<Course> findByCreditsGreaterThanEqual(Integer credits);

        @Query(value = "SELECT c FROM Course c WHERE SIZE(c.students) > 0 ORDER BY c.courseId")
    List<Course> findCoursesWithEnrolledStudents();
}
