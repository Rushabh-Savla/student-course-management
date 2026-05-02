package com.sga.service;

import com.sga.entity.Course;
import com.sga.entity.Student;
import com.sga.repository.CourseRepository;
import com.sga.repository.StudentRepository;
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
 * Unit Tests for StudentService
 */
@ExtendWith(MockitoExtension.class)
public class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentServiceImpl studentService;

    private Student testStudent;
    private Course testCourse;

    @BeforeEach
    public void setUp() {
        testStudent = new Student("John Doe", "john@example.com", "555-0101", "2024-01-15", 3.8);
        testStudent.setStudentId(1);

        testCourse = new Course("CS101", "Java Programming", "Learn Java basics",
                "Dr. Smith", 3, "Spring 2024", 30);
        testCourse.setCourseId(1);
    }

    @Test
    public void testCreateStudent() {
        when(studentRepository.findByEmail("john@example.com")).thenReturn(Optional.empty());
        when(studentRepository.save(any(Student.class))).thenReturn(testStudent);

        Student result = studentService.createStudent(testStudent);

        assertThat(result).isNotNull();
        assertThat(result.getName()).isEqualTo("John Doe");
        verify(studentRepository, times(1)).save(testStudent);
    }

    @Test
    public void testCreateStudentWithDuplicateEmail() {
        when(studentRepository.findByEmail("john@example.com")).thenReturn(Optional.of(testStudent));

        assertThatThrownBy(() -> studentService.createStudent(testStudent))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email already exists");

        verify(studentRepository, never()).save(any());
    }

    @Test
    public void testGetStudentById() {
        when(studentRepository.findById(1)).thenReturn(Optional.of(testStudent));

        Optional<Student> result = studentService.getStudentById(1);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void testUpdateStudent() {
        when(studentRepository.existsById(1)).thenReturn(true);
        when(studentRepository.save(any(Student.class))).thenReturn(testStudent);

        Student result = studentService.updateStudent(testStudent);

        assertThat(result).isNotNull();
        verify(studentRepository, times(1)).save(testStudent);
    }

    @Test
    public void testUpdateNonExistentStudent() {
        when(studentRepository.existsById(1)).thenReturn(false);

        assertThatThrownBy(() -> studentService.updateStudent(testStudent))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Student not found");

        verify(studentRepository, never()).save(any());
    }

    @Test
    public void testDeleteStudent() {
        when(studentRepository.existsById(1)).thenReturn(true);

        studentService.deleteStudent(1);

        verify(studentRepository, times(1)).deleteById(1);
    }

    @Test
    public void testDeleteNonExistentStudent() {
        when(studentRepository.existsById(1)).thenReturn(false);

        assertThatThrownBy(() -> studentService.deleteStudent(1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Student not found");

        verify(studentRepository, never()).deleteById(any());
    }

    @Test
    public void testEnrollStudentInCourse() {
        when(studentRepository.findById(1)).thenReturn(Optional.of(testStudent));
        when(courseRepository.findById(1)).thenReturn(Optional.of(testCourse));
        when(studentRepository.save(any(Student.class))).thenReturn(testStudent);

        studentService.enrollStudentInCourse(1, 1);

        verify(studentRepository, times(1)).save(any(Student.class));
    }

    @Test
    public void testEnrollNonExistentStudent() {
        when(studentRepository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.enrollStudentInCourse(1, 1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Student not found");
    }
}
