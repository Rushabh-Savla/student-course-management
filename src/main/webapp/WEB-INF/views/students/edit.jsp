<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Student - Student Course Management</title>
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
                <h2>Edit Student</h2>
            </div>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">
                    ${error}
                </div>
            </c:if>

            <div class="form-container">
                <form:form method="POST" action="${pageContext.request.contextPath}/students/${student.studentId}/edit" modelAttribute="student">
                    <div class="form-group">
                        <label for="name">Name: <span class="required">*</span></label>
                        <form:input path="name" id="name" type="text" placeholder="Enter student name" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="email">Email: <span class="required">*</span></label>
                        <form:input path="email" id="email" type="email" placeholder="Enter email address" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="phone">Phone: <span class="required">*</span></label>
                        <form:input path="phone" id="phone" type="tel" placeholder="Enter phone number" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="enrollmentDate">Enrollment Date: <span class="required">*</span></label>
                        <form:input path="enrollmentDate" id="enrollmentDate" type="date" required="true"/>
                    </div>

                    <div class="form-group">
                        <label for="gpa">GPA: <span class="required">*</span></label>
                        <form:input path="gpa" id="gpa" type="number" step="0.01" min="0" max="4" placeholder="0.0 - 4.0" required="true"/>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">Update Student</button>
                        <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">Cancel</a>
                    </div>
                </form:form>
            </div>
        </div>
    </div>
</body>
</html>
