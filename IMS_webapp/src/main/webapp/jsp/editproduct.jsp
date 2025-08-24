<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
    <title>Edit Product</title>
    <style>
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background-color: #E4E7F5; /* Updated background */
            margin: 0;
            padding: 0;
            transition: background 0.5s ease;
        }

        .container {
            max-width: 520px;
            margin: 80px auto;
            background-color: #fefefe;
            padding: 40px 30px;
            border-radius: 12px;
            box-shadow: 0 8px 30px rgba(0, 0, 0, 0.2);
            transition: all 0.3s ease-in-out;
        }

        .container:hover {
            transform: scale(1.015);
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.3);
        }

        h2 {
            text-align: center;
            color: #d84315;
            margin-bottom: 30px;
            font-weight: bold;
        }

        form {
            display: flex;
            flex-direction: column;
        }

        label {
            margin-bottom: 6px;
            font-weight: 600;
            color: #2f2f2f;
        }

        input[type="text"],
        input[type="number"] {
            padding: 12px;
            margin-bottom: 20px;
            border-radius: 6px;
            border: 1px solid #bbb;
            font-size: 15px;
            transition: border-color 0.3s ease, box-shadow 0.3s ease;
        }

        input[type="text"]:focus,
        input[type="number"]:focus {
            border-color: #ff7043;
            box-shadow: 0 0 6px rgba(255, 112, 67, 0.4);
            outline: none;
        }

        input[type="submit"] {
            background-color: #ff7043;
            color: white;
            padding: 14px;
            border: none;
            border-radius: 8px;
            cursor: pointer;
            font-size: 16px;
            font-weight: bold;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        input[type="submit"]:hover {
            background-color: #f4511e;
            transform: scale(1.05);
        }

        a {
            display: block;
            text-align: center;
            margin-top: 25px;
            color: #ffffff;
            background-color: #1e88e5;
            padding: 10px 20px;
            text-decoration: none;
            border-radius: 6px;
            transition: background-color 0.3s ease, transform 0.2s ease;
        }

        a:hover {
            background-color: #1565c0;
            transform: scale(1.05);
        }

        @media (max-width: 600px) {
            .container {
                margin: 40px 20px;
                padding: 25px 20px;
            }

            input[type="submit"] {
                font-size: 15px;
                padding: 12px;
            }

            a {
                font-size: 14px;
                padding: 8px 16px;
            }
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Edit Product</h2>
        <form action="updateProduct" method="post">
            <input type="hidden" name="id" value="${product.id}" />
            
            <label>Name:</label>
            <input type="text" name="name" value="${product.name}" required />
            
            <label>Quantity:</label>
            <input type="number" name="quantity" value="${product.quantity}" required />
            
            <label>Price:</label>
            <input type="text" name="price" value="${product.price}" required />
            
            <input type="submit" value="Update Product"/>
        </form>
        <a href="allproducts">Back to Product List</a>
    </div>
</body>
</html>
