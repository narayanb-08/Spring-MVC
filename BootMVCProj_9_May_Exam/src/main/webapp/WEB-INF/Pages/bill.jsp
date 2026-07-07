<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>SuperMarket</title>
</head>
<body>
<centre>
	<h1>SuperMarket Billing System</h1>
		<h3>Customer Name: ${billdata.customerName}</h3>
		<h3>Product Name: ${billdata.productName}</h3>
		<h3>Quantity: ${billdata.quantity}</h3>
		<h3>Price: ${billdata.price}</h3>
		<h3>SubTotal: ${billdata.subtotal}</h3>
		<h3>GST: ${billdata.gst}</h3>
		<h3>Discount: ${billdata.discount}</h3>
		<h3>FinalBill: ${billdata.finalBill}</h3>
</centre>
</body>
</html>