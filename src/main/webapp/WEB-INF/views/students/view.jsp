<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Details - Student Course Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <nav class="navbar">
            <h1>Student Course Management System</h1>
            <ul class="nav-menu">
                <li><a href="${pageContext.request.contextPath}/students" class="active">Students</a></li>
                <li><a href="${pageContext.request.contextPath}/courses">Courses</a></li>
                <li><a href="${pageContext.request.contextPath}/students/enrollments/view">Enrollments</a></li>
            </ul>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Student Details</h2>
                <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">Back to List</a>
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

            <div class="student-details">
                <div class="detail-card">
                    <h3>${student.name}</h3>
                    <div class="detail-info">
                        <p><strong>Student ID:</strong> ${student.studentId}</p>
                        <p><strong>Email:</strong> ${student.email}</p>
                        <p><strong>Phone:</strong> ${student.phone}</p>
                        <p><strong>Enrollment Date:</strong> ${student.enrollmentDate}</p>
                        <p><strong>GPA:</strong> ${student.gpa}</p>
                    </div>
                    <div class="detail-actions">
                        <a href="${pageContext.request.contextPath}/students/${student.studentId}/edit" class="btn btn-warning">Edit Student</a>
                        <a href="${pageContext.request.contextPath}/students/${student.studentId}/delete" class="btn btn-danger" onclick="return confirm('Are you sure?');">Delete Student</a>
                    </div>
                </div>

                <div class="two-column">
                    <!-- Enrolled Courses -->
                    <div class="detail-card">
                        <h3>Enrolled Courses</h3>
                        <c:choose>
                            <c:when test="${empty enrolledCourses}">
                                <p class="no-data">No courses enrolled.</p>
                            </c:when>
                            <c:otherwise>
                                <table class="table table-small">
                                    <thead>
                                        <tr>
                                            <th>Course Code</th>
                                            <th>Course Name</th>
                                            <th>Instructor</th>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="course" items="${enrolledCourses}">
                                            <tr>
                                                <td>${course.courseCode}</td>
                                                <td>${course.courseName}</td>
                                                <td>${course.instructor}</td>
                                                <td>
                                                    <a href="${pageContext.request.contextPath}/students/${student.studentId}/drop/${course.courseId}" class="btn btn-sm btn-danger" onclick="return confirm('Drop this course?');">Drop</a>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </c:otherwise>
                        </c:choose>
                    </div>

                    <!-- Available Courses -->
                    <div class="detail-card">
                        <h3>Available Courses</h3>
                        <c:choose>
                            <c:when test="${empty availableCourses}">
                                <p class="no-data">All courses are already enrolled.</p>
                            </c:when>
                            <c:otherwise>
                                <table class="table table-small">
                                    <thead>
                                        <tr>
                                            <th>Course Code</th>
                                            <th>Course Name</th>
                                            <th>Instructor</th>
                                            <th>Action</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="course" items="${availableCourses}">
                                            <tr>
                                                <td>${course.courseCode}</td>
                                                <td>${course.courseName}</td>
                                                <td>${course.instructor}</td>
                                                <td>
                                                    <a href="${pageContext.request.contextPath}/students/${student.studentId}/enroll/${course.courseId}" class="btn btn-sm btn-success">Enroll</a>
                                                </td>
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
    </div>
</body>
</html>
