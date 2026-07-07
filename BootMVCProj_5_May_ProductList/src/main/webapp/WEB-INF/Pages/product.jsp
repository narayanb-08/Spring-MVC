<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<center>
<h1>Product List</h1>

<c:forEach var="entry" items="${pmap}">


<h3>Product id : ${entry.id}</h3>

<h3>Product name : ${entry.name}</h3>

<h3>Product Price : ${entry.price}</h3>

<hr>

</c:forEach>

</center>

</body>
</html>