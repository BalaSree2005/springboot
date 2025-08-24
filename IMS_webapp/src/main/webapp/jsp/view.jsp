<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Inventory Management System</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #E4E7F5;
            margin: 0;
            padding: 0;
            transition: background 0.5s ease;
        }

        .container {
            max-width: 500px;
            margin: 100px auto;
            background: #ffffff;
            padding: 40px 30px;
            border-radius: 12px;
            box-shadow: 0 8px 30px rgba(0, 0, 0, 0.2);
            text-align: center;
            transition: all 0.3s ease-in-out;
        }

        .container:hover {
            transform: scale(1.015);
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
        }

        h2 {
            color: #6A5ACD; /* Replaced red with Slate Blue */
            margin-bottom: 30px;
            font-size: 28px;
            font-weight: bold;
        }

        ul {
            list-style: none;
            padding: 0;
        }

        li {
            margin: 20px 0;
        }

        a {
            display: inline-block;
            padding: 14px 28px;
            background-color: #1e88e5;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: bold;
            font-size: 16px;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        a:hover {
            background-color: #1565c0;
            transform: scale(1.06);
        }

        @media (max-width: 600px) {
            .container {
                margin: 50px 20px;
                padding: 30px 20px;
            }

            h2 {
                font-size: 24px;
            }

            a {
                width: 100%;
                padding: 12px 0;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>IMS Dashboard</h2>
        <ul>
            <li><a href="addProduct">Add Product</a></li>
            <li><a href="allproducts">View All Products</a></li>
        </ul>
    </div>
</body>
</html>
