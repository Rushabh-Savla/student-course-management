<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Create Course - Student Course Management</title>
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
                <h2>Create New Course</h2>
            </div>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                </div>
            </c:if>

            <div class="form-container">
                <form:form method="POST" action="${pageContext.request.contextPath}/courses/create" modelAttribute="course">
                    <div class="form-group">
                        <label for="courseCode">Course Code: <span class="required">*</span></label>
                        <form:input path="courseCode" id="courseCode" type="text" placeholder="e.g., CS101" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="courseName">Course Name: <span class="required">*</span></label>
                        <form:input path="courseName" id="courseName" type="text" placeholder="Enter course name" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="description">Description:</label>
                        <form:textarea path="description" id="description" placeholder="Enter course description" rows="3"/>
                    </div>

                    <div class="form-group">
                        <label for="instructor">Instructor: <span class="required">*</span></label>
                        <form:input path="instructor" id="instructor" type="text" placeholder="Enter instructor name" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="credits">Credits: <span class="required">*</span></label>
                        <form:input path="credits" id="credits" type="number" min="1" max="5" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="semester">Semester: <span class="required">*</span></label>
                        <form:input path="semester" id="semester" type="text" placeholder="e.g., Spring 2024" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="maxStudents">Max Students: <span class="required">*</span></label>
                        <form:input path="maxStudents" id="maxStudents" type="number" min="1" required="true"/>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">Create Course</button>
                        <a href="${pageContext.request.contextPath}/courses" class="btn btn-secondary">Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>
</body>
</html>
