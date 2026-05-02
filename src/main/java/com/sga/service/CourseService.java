package com.sga.service;

import com.sga.entity.Course;

import java.util.List;
import java.util.Optional;

/**
 * Service Interface for Course
 */
public interface CourseService {
    
    Course createCourse(Course course);
    
    Optional<Course> getCourseById(Integer id);
    
    List<Course> getAllCourses();
    
    Course updateCourse(Course course);
    
    void deleteCourse(Integer id);
    
    Optional<Course> findByCourseCode(String courseCode);
    
    List<Course> findCoursesBySemester(String semester);
    
    List<Course> findCoursesByInstructor(String instructor);
    
    List<Course> findCoursesByCredits(Integer minCredits);
    
    List<Course> getCoursesWithEnrolledStudents();
}
