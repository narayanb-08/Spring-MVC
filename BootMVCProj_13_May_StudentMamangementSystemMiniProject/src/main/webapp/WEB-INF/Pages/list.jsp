<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.nt.model.Student"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Data</title>
</head>
<body>

	<table border="1">

		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Course</th>
		</tr>

		<%
		List<Student> listOfStudent =
			(List<Student>) request.getAttribute("list");

		for(Student s : listOfStudent){
		%>

		<tr>
			<td><%= s.getId() %></td>
			<td><%= s.getName() %></td>
			<td><%= s.getEmail() %></td>
			<td><%= s.getCourses() %></td>
		</tr>

		<%
		}
		%>

	</table>

</body>
</html>