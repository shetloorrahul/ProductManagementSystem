<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*,java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
    body {
        font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        background: linear-gradient(135deg, #e3f2fd, #bbdefb);
        margin: 0;
        padding: 0;
    }

    h3, h2 {
        text-align: center;
    }

    .container {
        display: grid;
        grid-template-columns: repeat(auto-fit, minmax(280px, 1fr));
        gap: 20px;
        padding: 40px;
        justify-content: center;
    }

    .card {
        background: #fff;
        border-radius: 12px;
        padding: 20px;
        box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
        text-align: center;
        transition: transform 0.3s ease, box-shadow 0.3s ease;
    }

    .card:hover {
        transform: translateY(-5px);
        box-shadow: 0 8px 18px rgba(0, 0, 0, 0.2);
    }

    .product-detail {
        color: #444;
        font-size: 14px;
        margin: 5px 0;
    }

    .buy-link a {
        text-decoration: none;
        background: #2e7d32;
        color: white;
        padding: 8px 16px;
        border-radius: 6px;
        display: inline-block;
        margin-top: 10px;
        transition: 0.3s;
    }

    .buy-link a:hover {
        background: #1b5e20;
    }

    .logout {
        text-align: center;
        margin-top: 30px;
    }

    .logout button {
        background: #c62828;
        color: white;
        border: none;
        padding: 10px 25px;
        border-radius: 8px;
        font-size: 15px;
        cursor: pointer;
        transition: 0.3s ease;
    }

    .logout button:hover {
        background: #b71c1c;
        transform: translateY(-2px);
    }
</style>
</head>
<body>
   <%  
   CustomerBean cb = (CustomerBean)session.getAttribute("clogin");
   ArrayList<ProductBean> arr = (ArrayList<ProductBean>)session.getAttribute("result");
   Iterator<ProductBean> er = arr.iterator();
   
   %>

   

   <div class="container">
   <% while(er.hasNext()) {
        ProductBean pb = (ProductBean)er.next();
   %>
       <div class="card">
           <div class="product-detail"><b>Product Name:</b> <%= pb.getName() %></div>
           <div class="product-detail"><b>Code:</b> <%= pb.getCode() %></div>
           <div class="product-detail"><b>Price:</b> ₹<%= pb.getPrice() %></div>
           <div class="product-detail"><b>Quantity:</b> <%= pb.getQuantity() %></div>
           <div class="buy-link">
               <a href='buy?code=<%= pb.getCode() %>'>Buy Now</a>
           </div>
       </div>
   <% } %>
   </div>

   <div class="logout">
       <a href="logout"><button>Log Out</button></a>
   </div>
</body>
</html>
