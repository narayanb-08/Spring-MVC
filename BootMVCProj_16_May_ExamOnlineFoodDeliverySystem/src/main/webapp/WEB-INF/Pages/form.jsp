<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<center>
		<form action="send" method="post">

			Enter Id: <input name="orderId" type="number"><br> 
			Enter CustomerName: <input name="custName" type="text"><br> 
			Enter ItemName: <input name="itemName" type="text"><br> 
			Enter Quantity: <input name="quntity" type="number"><br>
			Enter Price: <input name="price" type="number"><br>
			<button type="submit" name="submit">Submit</button>
	</center>
</body>
</html>