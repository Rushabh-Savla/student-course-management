# Quick Start Guide - Student Course Management System

## ⚡ 5-Minute Setup

### Step 1: Prerequisites
- ✅ Java 11 or higher installed
- ✅ MySQL 8.0 installed and running
- ✅ Maven 3.6+ installed

### Step 2: Database Setup
```bash
# Open MySQL client
mysql -u root

# Create database
CREATE DATABASE student_course_db;
USE student_course_db;
```

### Step 3: Configure Application
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_course_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Step 4: Build & Run
```bash
# Navigate to project directory
cd student-course-management

# Build project
mvn clean install

# Run application
mvn spring-boot:run
```

### Step 5: Access Application
Open browser and go to:
```
http://localhost:8080/sga
```

---

## 📋 Default Navigation

| Feature | URL |
|---------|-----|
| Home | http://localhost:8080/sga/students |
| Students List | http://localhost:8080/sga/students |
| Add Student | http://localhost:8080/sga/students/create |
| Courses List | http://localhost:8080/sga/courses |
| Add Course | http://localhost:8080/sga/courses/create |
| Enrollments | http://localhost:8080/sga/students/enrollments/view |

---

## 🧪 Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=StudentRepositoryTest

# Run with coverage
mvn test jacoco:report
```

---

## 📊 Sample Data

The application automatically creates:
- **10 Students** with varying GPAs (3.2 - 3.9)
- **10 Courses** across different subjects
- **15 Enrollments** linking students to courses

First access will trigger initialization.

---

## 🎯 Common Operations

### Create a Student
1. Navigate to `/sga/students`
2. Click "Add New Student"
3. Fill in all required fields
4. Click "Create Student"

### Enroll Student in Course
1. Go to Students List
2. Click "View" on a student
3. Find course in "Available Courses"
4. Click "Enroll"
5. Confirm action

### View Enrollments
1. Click "Enrollments" in navigation
2. View inner join of all student-course relationships

### Update Student
1. Click "Edit" button on student row
2. Modify fields as needed
3. Click "Update Student"

---

## ⚙️ Key Configuration

### Database Auto-DDL
```properties
spring.jpa.hibernate.ddl-auto=create-drop
```
- `create-drop`: Creates tables on startup, drops on shutdown
- Change to `update` for production

### Logging
```properties
logging.level.com.sga=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

---

## 🐛 Troubleshooting

### Port Already in Use
```bash
# Change port in application.properties
server.port=8081
```

### Database Connection Error
```
Error: Unknown database 'student_course_db'
Solution: Create database first (see Step 2)
```

### JSP Not Found
```
Error: javax.servlet.jsp.JspException
Solution: Ensure pom.xml has tomcat-embed-jasper dependency
```

### Tests Failing
```bash
# Check Java version
java -version  # Should be 11+

# Rebuild project
mvn clean install -U
```

---

## 📚 Documentation Files

- **README.md**: Comprehensive project documentation
- **IMPLEMENTATION_DOCUMENTATION.md**: Detailed technical documentation
- **pom.xml**: Maven dependencies and build configuration

---

## 🚀 Next Steps

1. **Explore Features**: Test all CRUD operations
2. **Review Code**: Check controller and service implementations
3. **Run Tests**: Execute test suite to verify functionality
4. **Read Documentation**: Study IMPLEMENTATION_DOCUMENTATION.md
5. **Customize**: Modify for your specific needs

---

## 📞 Support

For issues:
1. Check README.md for detailed documentation
2. Review IMPLEMENTATION_DOCUMENTATION.md for architecture details
3. Check test classes for usage examples

---

**Happy Coding!** 🎉
