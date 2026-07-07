<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Product Details</title>
</head>

<body>

<h1 align="center">Display Product Details</h1>

<c:forEach var="product" items="${productList}">

    <h3>Product Name : ${product.productName}</h3>
    <h3>Product Price : ${product.price}</h3>
    <h3>Product Category : ${product.category}</h3>

    <hr>

</c:forEach>

</body>
</html>