<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Product</title>
</head>
<body>
<h2>Edit Product Details</h2>
<form action="/updateProduct" method="post">
    <input type="hidden" name="id" value="${product.id}"/>
    Name: <input type="text" name="name" value="${product.name}"/><br/>
    Category: <input type="text" name="category" value="${product.category}"/><br/>
    Quantity: <input type="number" name="quantity" value="${product.quantity}"/><br/>
    Price: <input type="number" step="0.01" name="price" value="${product.price}"/><br/>
    <input type="submit" value="Update"/>
</form>
<a href="/">Back to Product List</a>
</body>
</html>