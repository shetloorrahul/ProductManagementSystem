<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.*,java.io.*,test.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View All Products</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #e3f2fd, #bbdefb);
        margin: 0;
        padding: 20px;
    }

    .container {
        max-width: 900px;
        margin: auto;
        background: #ffffff;
        padding: 30px 40px;
        border-radius: 16px;
        box-shadow: 0 8px 20px rgba(0,0,0,0.15);
        animation: fadeIn 0.8s ease-in-out;
    }

    h2 {
        color: #1565c0;
        margin-bottom: 20px;
        text-align: center;
    }

    .product-list {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
        gap: 20px;
    }

    .product-card {
        background: #f5f5f5;
        padding: 15px;
        border-radius: 12px;
        box-shadow: 0 3px 8px rgba(0,0,0,0.1);
        text-align: center;
        transition: transform 0.3s ease, box-shadow 0.3s ease;
    }

    .product-card:hover {
        transform: translateY(-3px);
        box-shadow: 0 6px 14px rgba(0,0,0,0.2);
    }

    .product-card h3 {
        margin: 10px 0 5px 0;
        color: #1976d2;
    }

    .product-card p {
        margin: 5px 0;
        color: #333;
        font-size: 15px;
    }

    .product-card a button {
        background: #2e7d32;
        color: white;
        border: none;
        padding: 8px 15px;
        margin: 5px;
        border-radius: 8px;
        font-size: 14px;
        cursor: pointer;
        transition: all 0.3s ease;
    }

    .product-card a button:hover {
        background: #1b5e20;
        transform: translateY(-2px);
    }

    .actions {
        margin-top: 30px;
        text-align: center;
    }

    .actions a button {
        background: #1976d2;
        color: white;
        border: none;
        padding: 12px 25px;
        margin: 10px;
        border-radius: 8px;
        font-size: 16px;
        cursor: pointer;
        transition: all 0.3s ease;
    }

    .actions a button:hover {
        background: #0d47a1;
        transform: translateY(-2px);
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
        AdminBean ab = (AdminBean)session.getAttribute("success");
        ArrayList<ProductBean> arr = (ArrayList<ProductBean>)session.getAttribute("result");
    %>

    <h2>Page belongs to <%= ab.getName() %></h2>

    <div class="product-list">
        <%
            if(arr.size() == 0){
        %>
            <h3 style="grid-column: 1 / -1; text-align:center;">No Products available...</h3>
        <%
            } else {
                Iterator<ProductBean> er = arr.iterator();
                while(er.hasNext()){
                    ProductBean pb = (ProductBean)er.next();
        %>
            <div class="product-card">
                <h3><%= pb.getName() %></h3>
                <p>Code: <%= pb.getCode() %></p>
                <p>Price: ₹<%= pb.getPrice() %></p>
                <p>Quantity: <%= pb.getQuantity() %></p>
                <a href="edit?code=<%= pb.getCode() %>"><button>Edit</button></a>
                <a href="delete?code=<%= pb.getCode() %>"><button>Delete</button></a>
            </div>
        <%
                }
            }
        %>
    </div>

    <div class="actions">
        <a href="product.html"><button>Add Product</button></a>
        <a href="logout"><button>Log Out</button></a>
    </div>
</div>
</body>
</html>
