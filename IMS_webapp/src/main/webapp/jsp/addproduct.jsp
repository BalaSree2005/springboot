<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Product</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #E4E7F5; /* Updated background */
            margin: 0;
            padding: 0;
            transition: background 0.5s ease;
        }

        .container {
            max-width: 600px;
            margin: 60px auto;
            background-color: rgba(255, 255, 255, 0.94);
            padding: 40px 30px;
            border-radius: 14px;
            box-shadow: 0 8px 28px rgba(80, 50, 120, 0.15);
            transition: box-shadow 0.3s ease, transform 0.3s ease;
        }

        .container:hover {
            box-shadow: 0 12px 36px rgba(80, 50, 120, 0.2);
            transform: translateY(-4px);
        }

        h2 {
            text-align: center;
            color: #4b0082;
            margin-bottom: 30px;
            font-size: 26px;
            transition: color 0.3s ease;
        }

        form {
            display: flex;
            flex-direction: column;
        }

        .form-group {
            display: flex;
            flex-direction: column;
            margin-bottom: 20px;
        }

        label {
            font-weight: 600;
            margin-bottom: 6px;
            color: #5a3472;
        }

        input[type="text"],
        input[type="number"] {
            padding: 12px;
            border: 1px solid #b59cc9;
            border-radius: 8px;
            font-size: 15px;
            transition: border-color 0.3s, box-shadow 0.3s;
        }

        input[type="text"]:focus,
        input[type="number"]:focus {
            border-color: #7b4fb5;
            box-shadow: 0 0 6px rgba(123, 79, 181, 0.3);
            outline: none;
        }

        input[type="submit"] {
            background-color: #7b4fb5;
            color: white;
            padding: 14px;
            font-size: 16px;
            font-weight: bold;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            transition: background-color 0.3s ease, transform 0.2s ease;
            margin-top: 10px;
        }

        input[type="submit"]:hover {
            background-color: #6939a6;
            transform: scale(1.05);
        }

        .back-link {
            text-align: center;
            margin-top: 25px;
        }

        .back-link a {
            text-decoration: none;
            color: white;
            background-color: #5e4b8b;
            padding: 10px 20px;
            border-radius: 6px;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        .back-link a:hover {
            background-color: #4d3d75;
            transform: scale(1.05);
        }

        @media (max-width: 600px) {
            .container {
                margin: 30px 15px;
                padding: 25px 20px;
            }

            h2 {
                font-size: 22px;
            }

            input[type="submit"] {
                padding: 12px;
                font-size: 15px;
            }

            .back-link a {
                font-size: 14px;
                padding: 8px 16px;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Add New Product</h2>

        <form action="addProduct" method="post">
            <div class="form-group">
                <label for="id">Product ID</label>
                <input type="number" name="id" id="id" required />
            </div>

            <div class="form-group">
                <label for="name">Product Name</label>
                <input type="text" name="name" id="name" required />
            </div>

            <div class="form-group">
                <label for="quantity">Quantity</label>
                <input type="number" name="quantity" id="quantity" required />
            </div>

            <div class="form-group">
                <label for="price">Price</label>
                <input type="text" name="price" id="price" required />
            </div>

            <input type="submit" value="Add Product"/>
        </form>

        <div class="back-link">
            <a href="view">Back to Home</a>
        </div>
    </div>
</body>
</html>
