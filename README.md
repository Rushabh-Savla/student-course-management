# Student Course Management System

A comprehensive Spring Boot application for managing students and courses with CRUD operations, enrollment management, and custom query support.

## Project Overview

This application implements a complete Student-Course management system with the following features:

- **Entity Management**: Student and Course entities with Many-to-Many relationships
- **CRUD Operations**: Create, Read, Update operations for both entities
- **Database Relationships**: Many-to-Many relationship between Students and Courses
- **Custom Queries**: Inner join queries for student-course enrollments
- **Service Layer**: Business logic implementation with proper error handling
- **Web Interface**: JSP-based user interface with responsive design
- **Unit Testing**: JUnit and Mockito tests for repository and service layers

## Technology Stack

- **Framework**: Spring Boot 2.7.14
- **Build Tool**: Maven
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **View**: JSP with JSTL
- **Testing**: JUnit 5, Mockito
- **Frontend**: HTML5, CSS3

## Project Structure

```
student-course-management/
├── src/
│   ├── main/
│   │   ├── java/com/sga/
│   │   │   ├── StudentCourseManagementApplication.java
│   │   │   ├── entity/
│   │   │   │   ├── Student.java
│   │   │   │   ├── Course.java
│   │   │   │   └── StudentCourseDTO.java
│   │   │   ├── repository/
│   │   │   │   ├── StudentRepository.java
│   │   │   │   └── CourseRepository.java
│   │   │   ├── service/
│   │   │   │   ├── StudentService.java
│   │   │   │   ├── StudentServiceImpl.java
│   │   │   │   ├── CourseService.java
│   │   │   │   └── CourseServiceImpl.java
│   │   │   └── controller/
│   │   │       ├── StudentController.java
│   │   │       └── CourseController.java
│   │   ├── webapp/
│   │   │   ├── WEB-INF/views/
│   │   │   │   ├── students/
│   │   │   │   │   ├── list.jsp
│   │   │   │   │   ├── create.jsp
│   │   │   │   │   ├── edit.jsp
│   │   │   │   │   ├── view.jsp
│   │   │   │   │   └── enrollments.jsp
│   │   │   │   └── courses/
│   │   │   │       ├── list.jsp
│   │   │   │       ├── create.jsp
│   │   │   │       ├── edit.jsp
│   │   │   │       └── view.jsp
│   │   │   └── css/
│   │   │       └── style.css
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/sga/
│           ├── repository/
│           │   ├── StudentRepositoryTest.java
│           │   └── CourseRepositoryTest.java
│           └── service/
│               ├── StudentServiceTest.java
│               └── CourseServiceTest.java
└── pom.xml
```

## Prerequisites

- Java 11 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Setup Instructions

### 1. Database Configuration

```sql
CREATE DATABASE student_course_db;
USE student_course_db;
```

### 2. Update Application Properties

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### 3. Build the Project

```bash
cd student-course-management
mvn clean install
```

### 4. Run the Application

```bash
mvn spring-boot:run
```

The application will be available at: `http://localhost:8080/sga`

## Features

### Student Management

- **Create Student**: Add new students with name, email, phone, enrollment date, and GPA
- **Read Students**: View all students in a tabular format
- **Update Student**: Edit student information
- **Delete Student**: Remove a student from the database

**Student Attributes:**
- Student ID (Auto-generated)
- Name (String, required)
- Email (String, unique, required)
- Phone (String)
- Enrollment Date (Date)
- GPA (Double, 0-4.0)

### Course Management

- **Create Course**: Add new courses with code, name, instructor, credits, and semester
- **Read Courses**: View all courses in a tabular format
- **Update Course**: Edit course information
- **Delete Course**: Remove a course from the database

**Course Attributes:**
- Course ID (Auto-generated)
- Course Code (String, unique, required)
- Course Name (String, required)
- Description (String)
- Instructor (String, required)
- Credits (Integer, 1-5)
- Semester (String, required)
- Max Students (Integer)

### Enrollment Management

- **Enroll Student in Course**: Add a student to a course
- **View Enrollments**: Display all student-course relationships using inner join
- **Drop Course**: Remove a student from a course

### Custom Queries

#### StudentRepository Custom Queries:

1. **findAllStudentCourses()**: Inner join query that returns all student-course enrollments
   ```java
   SELECT new com.sga.entity.StudentCourseDTO(
       s.studentId, s.name, s.email, c.courseId, c.courseCode, 
       c.courseName, c.instructor)
   FROM Student s
   INNER JOIN s.courses c
   ORDER BY s.studentId, c.courseId
   ```

2. **findStudentCoursesByStudentId(Integer studentId)**: Inner join for specific student
   ```java
   SELECT new com.sga.entity.StudentCourseDTO(...)
   FROM Student s
   INNER JOIN s.courses c
   WHERE s.studentId = ?1
   ORDER BY c.courseId
   ```

#### CourseRepository Custom Queries:

1. **findCoursesWithEnrolledStudents()**: Returns only courses with enrolled students

## Entity Relationships

### Student-Course Relationship

```
Student (1) -------- (*) Course
```

**Relationship Type**: Many-to-Many

**Database Table**: `student_course`

**Attributes:**
- `student_id` (Foreign Key)
- `course_id` (Foreign Key)

## Database Schema

### Students Table

```sql
CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    phone VARCHAR(20),
    enrollment_date DATE NOT NULL,
    gpa DECIMAL(3,2)
);
```

### Courses Table

```sql
CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_code VARCHAR(20) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    instructor VARCHAR(100) NOT NULL,
    credits INT NOT NULL,
    semester VARCHAR(50) NOT NULL,
    max_students INT
);
```

### Student-Course Junction Table

```sql
CREATE TABLE student_course (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES students(student_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);
```

## Sample Data

The application automatically populates the database with 10 students and 10 courses on startup:

### Sample Students:
- John Doe (GPA: 3.8)
- Jane Smith (GPA: 3.9)
- Bob Johnson (GPA: 3.5)
- ... and 7 more

### Sample Courses:
- CS101: Introduction to Java
- CS201: Advanced Java
- CS301: Data Structures
- CS401: Algorithms
- WEB101: Web Development
- DB101: Database Design
- MOBILE101: Mobile App Development
- ML101: Machine Learning Basics
- CLOUD101: Cloud Computing
- SECURITY101: Cybersecurity

## Testing

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=StudentRepositoryTest
mvn test -Dtest=StudentServiceTest
```

### Test Coverage

- **StudentRepositoryTest**: Tests for find, save, delete operations
- **CourseRepositoryTest**: Tests for course repository operations
- **StudentServiceTest**: Tests for service layer with mocking
- **CourseServiceTest**: Tests for course service layer

## API Endpoints

### Student Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /sga/students | List all students |
| GET | /sga/students/create | Show create form |
| POST | /sga/students/create | Create new student |
| GET | /sga/students/{id} | View student details |
| GET | /sga/students/{id}/edit | Show edit form |
| POST | /sga/students/{id}/edit | Update student |
| GET | /sga/students/{id}/delete | Delete student |
| GET | /sga/students/enrollments/view | View all enrollments |

### Course Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| GET | /sga/courses | List all courses |
| GET | /sga/courses/create | Show create form |
| POST | /sga/courses/create | Create new course |
| GET | /sga/courses/{id} | View course details |
| GET | /sga/courses/{id}/edit | Show edit form |
| POST | /sga/courses/{id}/edit | Update course |
| GET | /sga/courses/{id}/delete | Delete course |

## Exception Handling

The application implements comprehensive exception handling for:

- **Duplicate Email/Code**: Prevents duplicate entries
- **Entity Not Found**: Returns appropriate error message
- **Integrity Violations**: Handles database constraint violations
- **Validation Errors**: Validates required fields
- **Transaction Management**: Uses @Transactional for data consistency

## UI Features

- **Responsive Design**: Works on desktop, tablet, and mobile devices
- **Navigation Bar**: Easy navigation between students, courses, and enrollments
- **Alerts**: Success and error messages for user feedback
- **Confirmation Dialogs**: Prevents accidental deletion
- **Form Validation**: Client-side validation for required fields
- **Styled Tables**: Professional table styling with hover effects
- **Button States**: Clear visual feedback for actions

## Configuration

### Application Properties

```properties
# Server
server.port=8080
server.servlet.context-path=/sga

# JSP View Resolver
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=true

# Logging
logging.level.root=INFO
logging.level.com.sga=DEBUG
```

## Troubleshooting

### Application Won't Start

1. Verify MySQL is running
2. Check database credentials in application.properties
3. Ensure port 8080 is available

### Database Connection Error

1. Verify MySQL connection string
2. Create the database manually if needed
3. Check username and password

### JSP Not Loading

1. Verify JSP files are in correct directory: `src/main/webapp/WEB-INF/views/`
2. Check view resolver configuration
3. Ensure Tomcat Embed Jasper dependency is included

## Future Enhancements

- User authentication and authorization
- Advanced search and filtering
- Pagination for large datasets
- Email notifications for enrollment
- Grade management system
- REST API implementation
- File upload for student documents
- Prerequisite course validation

## License

This project is open source and available under the MIT License.

## Author

Created as a comprehensive Spring Boot application for Student-Course Management.

## Contact & Support

For issues or questions, please refer to the GitHub repository.
