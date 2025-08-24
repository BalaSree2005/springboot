<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@ page contentType="text/html; charset=UTF-8" %>
<html><body>
<h2>Add Product</h2>

<form:form modelAttribute="product" action="/addProduct" method="post">
    Name: <form:input path="name"/><br/>
    Category: <form:input path="category"/><br/>
    Quantity: <form:input path="quantity" type="number"/><br/>
    Price: <form:input path="price" type="number" step="0.01"/><br/>
    <input type="submit" value="Save"/>
</form:form>

</body></html>
