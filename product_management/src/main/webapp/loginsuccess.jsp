<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <div>
       
    <%
         AdminBean name = (AdminBean)session.getAttribute("success");
        
    %>
    <h2>Welcome Admin <%=name.getName() %></h2>
       
    </div>
    <div>
    <a href="product.html"><button >Add Product</button></a>
    <a href="display"><button>View All Product</button></a>
    <a href="adminlogin.html"><button >Log Out</button></a>
    </div>
</body>
</html>