package com.sga.service;

import com.sga.entity.Course;
import com.sga.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service Implementation for Course
 */
@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    /**
     * Create a new course
     */
    @Override
    public Course createCourse(Course course) {
        // Check if course code already exists
        if (courseRepository.findByCourseCode(course.getCourseCode()).isPresent()) {
            throw new IllegalArgumentException("Course code already exists: " + course.getCourseCode());
        }
        return courseRepository.save(course);
    }

    /**
     * Get course by ID
     */
    @Override
    public Optional<Course> getCourseById(Integer id) {
        return courseRepository.findById(id);
    }

    /**
     * Get all courses
     */
    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Update an existing course
     */
    @Override
    public Course updateCourse(Course course) {
        if (!courseRepository.existsById(course.getCourseId())) {
            throw new IllegalArgumentException("Course not found with ID: " + course.getCourseId());
        }
        return courseRepository.save(course);
    }

    /**
     * Delete a course
     */
    @Override
    public void deleteCourse(Integer id) {
        if (!courseRepository.existsById(id)) {
            throw new IllegalArgumentException("Course not found with ID: " + id);
        }
        courseRepository.deleteById(id);
    }

    /**
     * Find course by course code
     */
    @Override
    public Optional<Course> findByCourseCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode);
    }

    /**
     * Find courses by semester
     */
    @Override
    public List<Course> findCoursesBySemester(String semester) {
        return courseRepository.findBySemester(semester);
    }

    /**
     * Find courses by instructor
     */
    @Override
    public List<Course> findCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    /**
     * Find courses by minimum credits
     */
    @Override
    public List<Course> findCoursesByCredits(Integer minCredits) {
        return courseRepository.findByCreditsGreaterThanEqual(minCredits);
    }

    /**
     * Get courses with enrolled students
     */
    @Override
    public List<Course> getCoursesWithEnrolledStudents() {
        return courseRepository.findCoursesWithEnrolledStudents();
    }
}
