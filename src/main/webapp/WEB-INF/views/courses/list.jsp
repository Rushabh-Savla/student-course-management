<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Courses List - Student Course Management</title>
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
                <h2>Courses Management</h2>
                <a href="${pageContext.request.contextPath}/courses/create" class="btn btn-primary">Add New Course</a>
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

            <c:choose>
                <c:when test="${empty courses}">
                    <div class="no-data">
                        <p>No courses found. <a href="${pageContext.request.contextPath}/courses/create">Create a new course</a></p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="table-responsive">
                        <table class="table table-striped">
                            <thead>
                                <tr>
                                    <th>Code</th>
                                    <th>Name</th>
                                    <th>Instructor</th>
                                    <th>Credits</th>
                                    <th>Semester</th>
                                    <th>Max Students</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="course" items="${courses}">
                                    <tr>
                                        <td>${course.courseCode}</td>
                                        <td>${course.courseName}</td>
                                        <td>${course.instructor}</td>
                                        <td>${course.credits}</td>
                                        <td>${course.semester}</td>
                                        <td>${course.maxStudents}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/courses/${course.courseId}" class="btn btn-sm btn-info">View</a>
                                            <a href="${pageContext.request.contextPath}/courses/${course.courseId}/edit" class="btn btn-sm btn-warning">Edit</a>
                                            <a href="${pageContext.request.contextPath}/courses/${course.courseId}/delete" class="btn btn-sm btn-danger" onclick="return confirm('Are you sure?');">Delete</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</body>
</html>
