<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <% 
    CustomerBean cb =(CustomerBean)session.getAttribute("clogin");
       String uname=cb.getUname();   
    
    %>
    
    <h2>Welcome customer : <%= uname %></h2>
    
    <a href="BuyProducts"><button>View all products</button></a>
</body>
</html>