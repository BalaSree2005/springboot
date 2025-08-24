<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head><title>All Products</title>
<style>
    body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background-color: #E4E7F5; /* balanced background */
    margin: 0;
    padding: 0;
    color: #2D336B;
}
    

    .container {
        max-width: 1000px;
        margin: 60px auto;
        background-color: #ffffff;
        padding: 40px 30px;
        border-radius: 14px;
        box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
    }

    h2 {
        text-align: center;
        color: #2D336B;
        margin-bottom: 30px;
        font-size: 28px;
        font-weight: bold;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        font-size: 16px;
        margin-bottom: 20px;
    }

    th, td {
        padding: 14px 16px;
        text-align: center;
        border-bottom: 1px solid #ddd;
    }

    th {
        background-color: #7886C7;
        color: white;
        font-size: 17px;
    }

    tr:hover {
        background-color: #f9f9f9;
    }

    td a {
        background-color: #A9B5DF;
        color: #2D336B;
        padding: 8px 14px;
        margin: 2px;
        border-radius: 6px;
        text-decoration: none;
        font-weight: 600;
        font-size: 14px;
        transition: background-color 0.3s ease, transform 0.2s ease;
    }

    td a:hover {
        background-color: #7886C7;
        color: white;
        transform: scale(1.05);
    }

    .home-link {
        text-align: center;
        margin-top: 30px;
    }

    .home-link a {
        background-color: #2D336B;
        color: white;
        padding: 12px 24px;
        border-radius: 10px;
        text-decoration: none;
        font-size: 16px;
        font-weight: bold;
        transition: background-color 0.3s ease, transform 0.2s ease;
    }

    .home-link a:hover {
        background-color: #424a84;
        transform: scale(1.05);
    }

    @media (max-width: 768px) {
        .container {
            padding: 25px 15px;
        }

        table {
            font-size: 14px;
        }

        th, td {
            padding: 10px;
        }

        td a {
            padding: 6px 12px;
            font-size: 13px;
        }

        .home-link a {
            font-size: 14px;
            padding: 10px 20px;
        }
    }

    @media (max-width: 480px) {
        table, thead, tbody, th, td, tr {
            display: block;
        }

        thead {
            display: none;
        }

        tr {
            margin-bottom: 15px;
            border-bottom: 2px solid #ccc;
            padding: 10px;
            background-color: #fff;
        }

        td {
            text-align: right;
            padding-left: 50%;
            position: relative;
            font-size: 15px;
        }

        td::before {
            content: attr(data-label);
            position: absolute;
            left: 16px;
            width: 45%;
            padding-left: 10px;
            font-weight: bold;
            text-align: left;
            color: #2D336B;
        }
    }
</style>
</head>
<body>
    <div class="container">
        <h2>Product Inventory</h2>
        <table>
            <thead>
                <tr>
                    <th>ID</th><th>Name</th><th>Quantity</th><th>Price</th><th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${products}">
                    <tr>
                        <td data-label="ID">${product.id}</td>
                        <td data-label="Name">${product.name}</td>
                        <td data-label="Quantity">${product.quantity}</td>
                        <td data-label="Price">${product.price}</td>
                        <td data-label="Actions">
                            <a href="editProduct?id=${product.id}">Edit</a>
                            <a href="deleteProduct?id=${product.id}" onclick="return confirm('Delete this product?');">Delete</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <div class="home-link">
            <a href="view">Back to Home</a>
        </div>
    </div>
</body>
</html>
