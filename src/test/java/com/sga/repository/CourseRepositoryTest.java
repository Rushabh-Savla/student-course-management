package com.sga.repository;

import com.sga.entity.Course;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

/**
 * Unit Tests for CourseRepository
 */
@DataJpaTest
public class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    private Course testCourse;

    @BeforeEach
    public void setUp() {
        testCourse = new Course("CS101", "Java Programming", "Learn Java basics",
                "Dr. Smith", 3, "Spring 2024", 30);
        testCourse = courseRepository.save(testCourse);
    }

    @Test
    public void testSaveCourse() {
        assertThat(testCourse.getCourseId()).isNotNull();
        assertThat(testCourse.getCourseName()).isEqualTo("Java Programming");
    }

    @Test
    public void testFindById() {
        Optional<Course> found = courseRepository.findById(testCourse.getCourseId());
        assertThat(found).isPresent();
        assertThat(found.get().getCourseName()).isEqualTo("Java Programming");
    }

    @Test
    public void testFindByCourseCode() {
        Optional<Course> found = courseRepository.findByCourseCode("CS101");
        assertThat(found).isPresent();
        assertThat(found.get().getCourseName()).isEqualTo("Java Programming");
    }

    @Test
    public void testFindByCourseCodeNotFound() {
        Optional<Course> found = courseRepository.findByCourseCode("INVALID");
        assertThat(found).isEmpty();
    }

    @Test
    public void testFindBySemester() {
        List<Course> courses = courseRepository.findBySemester("Spring 2024");
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCourseName()).isEqualTo("Java Programming");
    }

    @Test
    public void testFindByInstructor() {
        List<Course> courses = courseRepository.findByInstructor("Dr. Smith");
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    public void testFindByCreditsGreaterThanEqual() {
        Course course2 = new Course("CS201", "Advanced Java", "Advanced concepts",
                "Dr. Johnson", 4, "Spring 2024", 25);
        courseRepository.save(course2);

        List<Course> courses = courseRepository.findByCreditsGreaterThanEqual(4);
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCourseCode()).isEqualTo("CS201");
    }

    @Test
    public void testDeleteCourse() {
        courseRepository.deleteById(testCourse.getCourseId());
        Optional<Course> found = courseRepository.findById(testCourse.getCourseId());
        assertThat(found).isEmpty();
    }
}
