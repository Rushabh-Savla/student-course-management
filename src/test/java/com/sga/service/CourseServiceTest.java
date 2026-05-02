package com.sga.service;

import com.sga.entity.Course;
import com.sga.repository.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit Tests for CourseService
 */
@ExtendWith(MockitoExtension.class)
public class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Course testCourse;

    @BeforeEach
    public void setUp() {
        testCourse = new Course("CS101", "Java Programming", "Learn Java basics",
                "Dr. Smith", 3, "Spring 2024", 30);
        testCourse.setCourseId(1);
    }

    @Test
    public void testCreateCourse() {
        when(courseRepository.findByCourseCode("CS101")).thenReturn(Optional.empty());
        when(courseRepository.save(any(Course.class))).thenReturn(testCourse);

        Course result = courseService.createCourse(testCourse);

        assertThat(result).isNotNull();
        assertThat(result.getCourseName()).isEqualTo("Java Programming");
        verify(courseRepository, times(1)).save(testCourse);
    }

    @Test
    public void testCreateCourseWithDuplicateCode() {
        when(courseRepository.findByCourseCode("CS101")).thenReturn(Optional.of(testCourse));

        assertThatThrownBy(() -> courseService.createCourse(testCourse))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course code already exists");

        verify(courseRepository, never()).save(any());
    }

    @Test
    public void testGetCourseById() {
        when(courseRepository.findById(1)).thenReturn(Optional.of(testCourse));

        Optional<Course> result = courseService.getCourseById(1);

        assertThat(result).isPresent();
        assertThat(result.get().getCourseName()).isEqualTo("Java Programming");
    }

    @Test
    public void testUpdateCourse() {
        when(courseRepository.existsById(1)).thenReturn(true);
        when(courseRepository.save(any(Course.class))).thenReturn(testCourse);

        Course result = courseService.updateCourse(testCourse);

        assertThat(result).isNotNull();
        verify(courseRepository, times(1)).save(testCourse);
    }

    @Test
    public void testUpdateNonExistentCourse() {
        when(courseRepository.existsById(1)).thenReturn(false);

        assertThatThrownBy(() -> courseService.updateCourse(testCourse))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course not found");

        verify(courseRepository, never()).save(any());
    }

    @Test
    public void testDeleteCourse() {
        when(courseRepository.existsById(1)).thenReturn(true);

        courseService.deleteCourse(1);

        verify(courseRepository, times(1)).deleteById(1);
    }

    @Test
    public void testDeleteNonExistentCourse() {
        when(courseRepository.existsById(1)).thenReturn(false);

        assertThatThrownBy(() -> courseService.deleteCourse(1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course not found");

        verify(courseRepository, never()).deleteById(any());
    }

    @Test
    public void testFindByCourseCode() {
        when(courseRepository.findByCourseCode("CS101")).thenReturn(Optional.of(testCourse));

        Optional<Course> result = courseService.findByCourseCode("CS101");

        assertThat(result).isPresent();
        assertThat(result.get().getCourseCode()).isEqualTo("CS101");
    }
}
