<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="com.nt.model.Student" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body>
<%
Student s = (Student)request.getAttribute("student");
%>

<center>
<h2>Student Details</h2>

ID: <%=s.getId() %><br>
Name: <%=s.getName() %><br>
Email: <%=s.getEmail() %><br>
Course: <%=s.getCourses() %>

</center>
</body>
</html>