<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Product</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #e3f2fd, #bbdefb);
        height: 100vh;
        margin: 0;
        display: flex;
        justify-content: center;
        align-items: center;
    }

    .container {
        background: #ffffff;
        padding: 40px 50px;
        border-radius: 16px;
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        width: 400px;
        animation: fadeIn 0.8s ease-in-out;
        text-align: center;
    }

    h2 {
        color: #1565c0;
        margin-bottom: 25px;
    }

    p {
        color: #2e7d32;
        font-weight: 600;
        margin-bottom: 15px;
    }

    label {
        display: block;
        margin-bottom: 5px;
        font-weight: 600;
        color: #333;
        text-align: left;
    }

    input[type="text"] {
        width: 100%;
        padding: 10px;
        margin-bottom: 20px;
        border: 1px solid #ccc;
        border-radius: 8px;
        font-size: 15px;
        outline: none;
        transition: 0.3s;
    }

    input[type="text"]:focus {
        border-color: #1976d2;
        box-shadow: 0 0 5px rgba(25, 118, 210, 0.3);
    }

    input[type="submit"] {
        background: #1976d2;
        color: white;
        border: none;
        padding: 12px 25px;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: all 0.3s ease;
        width: 100%;
        box-shadow: 0 3px 8px rgba(0, 0, 0, 0.1);
    }

    input[type="submit"]:hover {
        background: #0d47a1;
        transform: translateY(-2px);
        box-shadow: 0 6px 14px rgba(0, 0, 0, 0.2);
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>
<body>
    <%
        AdminBean ab = (AdminBean)session.getAttribute("success");
        ProductBean pb = (ProductBean)request.getAttribute("pbean");
        out.println("<p>Page belongs to: <strong>" + ab.getName() + "</strong></p>");
    %>

    <div class="container">
        <h2>Update Product</h2>

        <form action="update" method="post">
            <input type="hidden" name="pcode" value="<%= pb.getCode() %>">

            <label>Product Price:</label>
            <input type="text" name="pprice" value="<%= pb.getPrice() %>">

            <label>Product Quantity:</label>
            <input type="text" name="pqty" value="<%= pb.getQuantity() %>">

            <input type="submit" value="Update Product">
        </form>
    </div>
</body>
</html>
