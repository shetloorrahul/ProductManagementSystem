<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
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
        box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        text-align: center;
        width: 400px;
        animation: fadeIn 0.8s ease-in-out;
    }

    h2 {
        color: #1565c0;
        margin-bottom: 30px;
    }

    button {
        background: #1976d2;
        color: white;
        border: none;
        padding: 12px 25px;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: all 0.3s ease;
        margin: 10px 0;
        width: 100%;
        box-shadow: 0 3px 8px rgba(0,0,0,0.1);
    }

    button:hover {
        background: #0d47a1;
        transform: translateY(-2px);
        box-shadow: 0 6px 14px rgba(0,0,0,0.2);
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>
<body>
    <div class="container">
        <%
            AdminBean name = (AdminBean)session.getAttribute("success");
        %>
        <h2>Welcome Admin, <%=name.getName() %> 👋</h2>

        <div>
            <a href="product.html"><button>Add Product</button></a>
            <a href="display"><button>View All Products</button></a>
            <a href="adminlogin.html"><button>Log Out</button></a>
        </div>
    </div>
</body>
</html>
