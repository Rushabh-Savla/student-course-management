package com.sga.service;

import com.sga.entity.Course;
import com.sga.entity.Student;
import com.sga.entity.StudentCourseDTO;
import com.sga.repository.CourseRepository;
import com.sga.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

        @Override
    public Student createStudent(Student student) {
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }

        @Override
    public Optional<Student> getStudentById(Integer id) {
        return studentRepository.findById(id);
    }

        @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

        @Override
    public Student updateStudent(Student student) {
        if (!studentRepository.existsById(student.getStudentId())) {
            throw new IllegalArgumentException("Student not found with ID: " + student.getStudentId());
        }
        return studentRepository.save(student);
    }

        @Override
    public void deleteStudent(Integer id) {
        if (!studentRepository.existsById(id)) {
            throw new IllegalArgumentException("Student not found with ID: " + id);
        }
        studentRepository.deleteById(id);
    }

        @Override
    public Optional<Student> findByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

        @Override
    public List<Student> findStudentsWithHighGPA(Double gpa) {
        return studentRepository.findByGpaGreaterThan(gpa);
    }

        @Override
    public List<StudentCourseDTO> getAllStudentCourses() {
        return studentRepository.findAllStudentCourses();
    }

        @Override
    public List<StudentCourseDTO> getStudentCoursesByStudentId(Integer studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new IllegalArgumentException("Student not found with ID: " + studentId);
        }
        return studentRepository.findStudentCoursesByStudentId(studentId);
    }

        @Override
    public void enrollStudentInCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with ID: " + courseId));
        if (student.getCourses().contains(course)) {
            throw new IllegalArgumentException("Student is already enrolled in this course");
        }
        
        student.getCourses().add(course);
        studentRepository.save(student);
    }

        @Override
    public void removeStudentFromCourse(Integer studentId, Integer courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with ID: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with ID: " + courseId));
        
        student.getCourses().remove(course);
        studentRepository.save(student);
    }
}
