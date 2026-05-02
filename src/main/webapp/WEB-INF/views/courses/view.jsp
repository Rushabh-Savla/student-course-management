<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Course Details - Student Course Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <nav class="navbar">
            <h1>Student Course Management System</h1>
            <ul class="nav-menu">
                <li><a href="${pageContext.request.contextPath}/students">Students</a></li>
                <li><a href="${pageContext.request.contextPath}/courses" class="active">Courses</a></li>
                <li><a href="${pageContext.request.contextPath}/students/enrollments/view">Enrollments</a></li>
            </ul>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Course Details</h2>
                <a href="${pageContext.request.contextPath}/courses" class="btn btn-secondary">Back to List</a>
            </div>

            <c:if test="${not empty success}">
                <div class="alert alert-success">
                    ${success}
                </div>
            </c:if>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                </div>
            </c:if>

            <div class="course-details">
                <div class="detail-card">
                    <h3>${course.courseName}</h3>
                    <div class="detail-info">
                        <p><strong>Course ID:</strong> ${course.courseId}</p>
                        <p><strong>Course Code:</strong> ${course.courseCode}</p>
                        <p><strong>Description:</strong> ${course.description}</p>
                        <p><strong>Instructor:</strong> ${course.instructor}</p>
                        <p><strong>Credits:</strong> ${course.credits}</p>
                        <p><strong>Semester:</strong> ${course.semester}</p>
                        <p><strong>Max Students:</strong> ${course.maxStudents}</p>
                        <p><strong>Current Enrollment:</strong> ${course.students.size()}</p>
                    </div>
                    <div class="detail-actions">
                        <a href="${pageContext.request.contextPath}/courses/${course.courseId}/edit" class="btn btn-warning">Edit Course</a>
                        <a href="${pageContext.request.contextPath}/courses/${course.courseId}/delete" class="btn btn-danger" onclick="return confirm('Are you sure?');">Delete Course</a>
                    </div>
                </div>

                <div class="detail-card">
                    <h3>Enrolled Students (${course.students.size()})</h3>
                    <c:choose>
                        <c:when test="${empty enrolledStudents}">
                            <p class="no-data">No students enrolled in this course.</p>
                        </c:when>
                        <c:otherwise>
                            <table class="table table-small">
                                <thead>
                                    <tr>
                                        <th>Student ID</th>
                                        <th>Name</th>
                                        <th>Email</th>
                                        <th>GPA</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="student" items="${enrolledStudents}">
                                        <tr>
                                            <td>${student.studentId}</td>
                                            <td>${student.name}</td>
                                            <td>${student.email}</td>
                                            <td>${student.gpa}</td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
