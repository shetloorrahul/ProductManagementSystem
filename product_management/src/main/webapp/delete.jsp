<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Action</title>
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
        background: #fff;
        padding: 40px 50px;
        border-radius: 16px;
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
        text-align: center;
        animation: fadeIn 0.8s ease-in-out;
        width: 400px;
    }

    h3 {
        color: #1565c0;
        font-size: 22px;
        margin-bottom: 25px;
    }

    p {
        color: #2e7d32;
        font-size: 18px;
        font-weight: 600;
        margin-bottom: 30px;
    }

    button {
        background: #1976d2;
        color: white;
        border: none;
        padding: 12px 25px;
        border-radius: 8px;
        font-size: 15px;
        cursor: pointer;
        transition: all 0.3s ease;
        margin: 0 10px;
        box-shadow: 0 3px 8px rgba(0, 0, 0, 0.1);
    }

    button:hover {
        background: #0d47a1;
        transform: translateY(-2px);
        box-shadow: 0 6px 14px rgba(0, 0, 0, 0.2);
    }

    a {
        text-decoration: none;
    }

    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(10px); }
        to { opacity: 1; transform: translateY(0); }
    }
</style>
</head>
<body>
    <div class="container">
        <h3>Admin Action Result</h3>
        <p>
            <% 
                String msg = (String)request.getAttribute("delete"); 
                out.println(msg);
            %>
        </p>
        <div>
            <a href="display"><button>View All Products</button></a>
            <a href="adminlogin.html"><button>Log Out</button></a>
        </div>
    </div>
</body>
</html>
