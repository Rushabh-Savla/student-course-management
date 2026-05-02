package com.sga.repository;

import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

/**
 * Unit Tests for StudentRepository
 */
@DataJpaTest
public class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    private Student testStudent;

    @BeforeEach
    public void setUp() {
        testStudent = new Student("John Doe", "john@example.com", "555-0101", "2024-01-15", 3.8);
        testStudent = studentRepository.save(testStudent);
    }

    @Test
    public void testSaveStudent() {
        assertThat(testStudent.getStudentId()).isNotNull();
        assertThat(testStudent.getName()).isEqualTo("John Doe");
    }

    @Test
    public void testFindById() {
        Optional<Student> found = studentRepository.findById(testStudent.getStudentId());
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void testFindByEmail() {
        Optional<Student> found = studentRepository.findByEmail("john@example.com");
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("John Doe");
    }

    @Test
    public void testFindByEmailNotFound() {
        Optional<Student> found = studentRepository.findByEmail("nonexistent@example.com");
        assertThat(found).isEmpty();
    }

    @Test
    public void testFindByGpaGreaterThan() {
        Student student2 = new Student("Jane Doe", "jane@example.com", "555-0102", "2024-01-16", 3.5);
        studentRepository.save(student2);

        List<Student> students = studentRepository.findByGpaGreaterThan(3.6);
        assertThat(students).hasSize(1);
        assertThat(students.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    public void testDeleteStudent() {
        studentRepository.deleteById(testStudent.getStudentId());
        Optional<Student> found = studentRepository.findById(testStudent.getStudentId());
        assertThat(found).isEmpty();
    }
}
