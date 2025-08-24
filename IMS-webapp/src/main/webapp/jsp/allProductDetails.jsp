<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<html>
<head>
    <title>All Products</title>
</head>
<body>
    <h2>All Product Details</h2>
    <table border="1">
        <tr>
            <th>ID</th><th>Name</th><th>Category</th><th>Quantity</th><th>Price</th><th>Actions</th>
        </tr>
        <c:forEach var="product" items="${products}">
            <tr>
                <td>${product.id}</td>
                <td>${product.name}</td>
                <td>${product.category}</td>
                <td>${product.quantity}</td>
                <td>${product.price}</td>
                <td>
                    <a href="editProduct?id=${product.id}">Edit</a> |
                    <a href="deleteProduct?id=${product.id}">Delete</a>
                </td>
            </tr>
        </c:forEach>
    </table>
    <br/>
    <a href="addProductForm.jsp">Add New Product</a>
</body>
</html>
