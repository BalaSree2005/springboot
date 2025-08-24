<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Delete Product</title>
</head>
<body>
<h2>Delete Product</h2>
<p>Are you sure you want to delete the following product?</p>

<form action="/confirmDelete" method="post">
    <input type="hidden" name="id" value="${product.id}"/>
    <b>Name:</b> ${product.name}<br/>
    <b>Category:</b> ${product.category}<br/>
    <b>Quantity:</b> ${product.quantity}<br/>
    <b>Price:</b> ${product.price}<br/><br/>

    <input type="submit" value="Yes, Delete"/>
    <a href="/">Cancel</a>
</form>
</body>
</html>