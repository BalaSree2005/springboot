<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html><body>
<h2>Inventory List</h2>
<a href="add">Add New Product</a>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Category</th><th>Qty</th><th>Price</th><th>Actions</th></tr>
<c:forEach var="product" items="${productList}">
<tr>
  <td>${product.id}</td>
  <td>${product.name}</td>
  <td>${product.category}</td>
  <td>${product.quantity}</td>
  <td>${product.price}</td>
  <td>
    <a href="edit/${product.id}">Edit</a> |
    <a href="delete/${product.id}">Delete</a>
  </td>
</tr>
</c:forEach>
</table>
</body></html>
