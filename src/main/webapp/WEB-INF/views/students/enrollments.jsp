<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Enrollments - Student Course Management</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="container">
        <nav class="navbar">
            <h1>Student Course Management System</h1>
            <ul class="nav-menu">
                <li><a href="${pageContext.request.contextPath}/students">Students</a></li>
                <li><a href="${pageContext.request.contextPath}/courses">Courses</a></li>
                <li><a href="${pageContext.request.contextPath}/students/enrollments/view" class="active">Enrollments</a></li>
            </ul>
        </nav>

        <div class="content">
            <div class="page-header">
                <h2>Student Course Enrollments (Inner Join View)</h2>
            </div>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                </div>
            </c:if>

            <div class="info-box">
                <p><strong>Note:</strong> This view displays an inner join between Students and Courses tables, 
                   showing only students who have enrolled in at least one course.</p>
            </div>

            <c:choose>
                <c:when test="${empty enrollments}">
                    <div class="no-data">
                        <p>No enrollments found.</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                                <tr>
                                    <th>Student ID</th>
                                    <th>Student Name</th>
                                    <th>Email</th>
                                    <th>Course ID</th>
                                    <th>Course Code</th>
                                    <th>Course Name</th>
                                    <th>Instructor</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="enrollment" items="${enrollments}">
                                    <tr>
                                        <td>${enrollment.studentId}</td>
                                        <td>${enrollment.studentName}</td>
                                        <td>${enrollment.email}</td>
                                        <td>${enrollment.courseId}</td>
                                        <td>${enrollment.courseCode}</td>
                                        <td>${enrollment.courseName}</td>
                                        <td>${enrollment.instructor}</td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                    <div class="stats">
                        <p>Total Enrollments: <strong>${enrollments.size()}</strong></p>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
