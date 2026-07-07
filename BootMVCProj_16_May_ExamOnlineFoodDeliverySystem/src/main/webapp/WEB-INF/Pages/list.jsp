<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@ page import="java.util.List"%>
<%@ page import="com.nt.model.FoodOrder"%>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<table>
		<tr>
			<th>ID</th>
			<th>CustomerName</th>
			<th>ItemName</th>
			<th>Quantity</th>
			<th>Price</th>
			<th>TotalAmount</th>
		</tr>
		<%
		List<FoodOrder> listOfStudent =
			(List<FoodOrder>) request.getAttribute("list");

		for(FoodOrder fd : listOfStudent){
		%>

		<tr>
			<td><%= fd.getOrderId() %></td>
			<td><%= fd.getCustName() %></td>
			<td><%= fd.getItemName() %></td>
			<td><%= fd.getQuntity() %></td>
			<td><%= fd.getPrice() %></td>
			<td><%= fd.getTotalAmount() %>
		</tr>

		<%
		}
		%>

	</table>
		
</body>
</html>