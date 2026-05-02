package com.sga;

import com.sga.entity.Course;
import com.sga.entity.Student;
import com.sga.service.CourseService;
import com.sga.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.HashSet;
import java.util.Set;

/**
 * Main Spring Boot Application Class
 * Initializes the application and populates sample data
 */
@SpringBootApplication
public class StudentCourseManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentCourseManagementApplication.class, args);
    }

    /**
     * Initialize database with sample data on application startup
     */
    @Bean
    public CommandLineRunner init(StudentService studentService, CourseService courseService) {
        return args -> {
            // Create sample courses
            Course course1 = new Course("CS101", "Introduction to Java", 
                    "Learn the basics of Java programming", "Dr. Smith", 3, "Spring 2024", 30);
            Course course2 = new Course("CS201", "Advanced Java", 
                    "Advanced Java concepts and design patterns", "Dr. Johnson", 4, "Spring 2024", 25);
            Course course3 = new Course("CS301", "Data Structures", 
                    "Learn fundamental data structures", "Prof. Williams", 3, "Fall 2024", 35);
            Course course4 = new Course("CS401", "Algorithms", 
                    "Algorithm design and analysis", "Prof. Brown", 4, "Fall 2024", 20);
            Course course5 = new Course("WEB101", "Web Development", 
                    "HTML, CSS, JavaScript for web development", "Ms. Davis", 3, "Spring 2024", 40);
            Course course6 = new Course("DB101", "Database Design", 
                    "Relational database design and SQL", "Dr. Miller", 3, "Spring 2024", 28);
            Course course7 = new Course("MOBILE101", "Mobile App Development", 
                    "Develop Android and iOS applications", "Mr. Wilson", 4, "Fall 2024", 25);
            Course course8 = new Course("ML101", "Machine Learning Basics", 
                    "Introduction to machine learning", "Dr. Taylor", 4, "Fall 2024", 20);
            Course course9 = new Course("CLOUD101", "Cloud Computing", 
                    "AWS and cloud infrastructure", "Mr. Anderson", 3, "Spring 2024", 30);
            Course course10 = new Course("SECURITY101", "Cybersecurity", 
                    "Network security and cryptography", "Prof. Thomas", 3, "Fall 2024", 25);

            courseService.createCourse(course1);
            courseService.createCourse(course2);
            courseService.createCourse(course3);
            courseService.createCourse(course4);
            courseService.createCourse(course5);
            courseService.createCourse(course6);
            courseService.createCourse(course7);
            courseService.createCourse(course8);
            courseService.createCourse(course9);
            courseService.createCourse(course10);

            // Create sample students
            Student student1 = new Student("John Doe", "john@example.com", "555-0101", "2024-01-15", 3.8);
            Student student2 = new Student("Jane Smith", "jane@example.com", "555-0102", "2024-01-16", 3.9);
            Student student3 = new Student("Bob Johnson", "bob@example.com", "555-0103", "2024-01-17", 3.5);
            Student student4 = new Student("Alice Williams", "alice@example.com", "555-0104", "2024-01-18", 3.7);
            Student student5 = new Student("Charlie Brown", "charlie@example.com", "555-0105", "2024-01-19", 3.4);
            Student student6 = new Student("Diana Martinez", "diana@example.com", "555-0106", "2024-01-20", 3.6);
            Student student7 = new Student("Evan Davis", "evan@example.com", "555-0107", "2024-01-21", 3.3);
            Student student8 = new Student("Fiona Garcia", "fiona@example.com", "555-0108", "2024-01-22", 3.8);
            Student student9 = new Student("George Rodriguez", "george@example.com", "555-0109", "2024-01-23", 3.2);
            Student student10 = new Student("Hannah Lee", "hannah@example.com", "555-0110", "2024-01-24", 3.9);

            studentService.createStudent(student1);
            studentService.createStudent(student2);
            studentService.createStudent(student3);
            studentService.createStudent(student4);
            studentService.createStudent(student5);
            studentService.createStudent(student6);
            studentService.createStudent(student7);
            studentService.createStudent(student8);
            studentService.createStudent(student9);
            studentService.createStudent(student10);

            // Enroll students in courses
            studentService.enrollStudentInCourse(1, 1); // John in Java
            studentService.enrollStudentInCourse(1, 5); // John in Web Dev
            studentService.enrollStudentInCourse(2, 1); // Jane in Java
            studentService.enrollStudentInCourse(2, 2); // Jane in Advanced Java
            studentService.enrollStudentInCourse(3, 3); // Bob in Data Structures
            studentService.enrollStudentInCourse(3, 4); // Bob in Algorithms
            studentService.enrollStudentInCourse(4, 6); // Alice in Database
            studentService.enrollStudentInCourse(4, 7); // Alice in Mobile
            studentService.enrollStudentInCourse(5, 8); // Charlie in ML
            studentService.enrollStudentInCourse(6, 9); // Diana in Cloud
            studentService.enrollStudentInCourse(7, 10); // Evan in Security
            studentService.enrollStudentInCourse(8, 1); // Fiona in Java
            studentService.enrollStudentInCourse(8, 6); // Fiona in Database
            studentService.enrollStudentInCourse(9, 5); // George in Web Dev
            studentService.enrollStudentInCourse(10, 2); // Hannah in Advanced Java

            System.out.println("Database initialized with sample data!");
        };
    }
}
