<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #e3f2fd, #bbdefb);
        margin: 0;
        padding: 0;
    }

    .container {
        max-width: 800px;
        margin: 60px auto;
        background: white;
        border-radius: 16px;
        box-shadow: 0 6px 20px rgba(0, 0, 0, 0.15);
        padding: 40px;
        text-align: center;
        animation: fadeIn 0.8s ease;
    }

    h2 {
        color: #1565c0;
        font-size: 26px;
        margin-bottom: 10px;
    }

    h3 {
        color: #2e7d32;
        font-weight: 500;
        margin-bottom: 25px;
    }

    .btn-group {
        display: flex;
        justify-content: center;
        gap: 20px;
        flex-wrap: wrap;
        margin-top: 25px;
    }

    button {
        background: #1976d2;
        color: white;
        border: none;
        padding: 12px 24px;
        border-radius: 8px;
        font-size: 15px;
        cursor: pointer;
        transition: all 0.3s ease;
        box-shadow: 0 3px 6px rgba(0, 0, 0, 0.1);
    }

    button:hover {
        background: #0d47a1;
        transform: translateY(-3px);
        box-shadow: 0 6px 12px rgba(0, 0, 0, 0.2);
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }

    footer {
        text-align: center;
        color: #555;
        font-size: 13px;
        margin-top: 50px;
    }
</style>
</head>
<body>

<div class="container">
    <%
        AdminBean ab = (AdminBean)session.getAttribute("success");
        String name = (String)request.getAttribute("msg");
    %>

    <h2>Welcome, <%= ab != null ? ab.getName() : "Admin" %> 👋</h2>
    <h3><%= name != null ? name : "Manage your products easily below." %></h3>

    <div class="btn-group">
        <a href="product.html"><button>Add Product</button></a>
        <a href="display"><button>View All Products</button></a>
        <a href="logout"><button style="background:#d32f2f;">Logout</button></a>
    </div>
</div>

<footer>
    © 2025 MediCare Admin Panel — Designed by Rahul Shetloor
</footer>

</body>
</html>
