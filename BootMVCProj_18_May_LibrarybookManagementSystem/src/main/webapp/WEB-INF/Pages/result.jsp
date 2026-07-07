<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add Book</h2>
<form action="add" method="post">

	
    Book Name :
    <input type="text" name="title"><br><br>

    Author :
    <input type="text" name="author"><br><br>

	Generation :
	<input type="text" name="generation"><br><br>
	
    Price :
    <input type="number" step="0.01" name="price"><br><br>
    
    Status:
    <input type="text" name="status"><br><br>

    <input type="submit" value="Add Book">

</form>
</body>
</html>