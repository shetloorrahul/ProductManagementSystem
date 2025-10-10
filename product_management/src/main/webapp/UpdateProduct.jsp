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
AdminBean ab = (AdminBean)session.getAttribute("success");
String msg = (String)request.getAttribute("msg");
out.println("Page belongs to : "+ab.getName()+"<br>");
out.println(msg);
%>
<a href="product.html">AddProduct</a>
<a href="display">ViewAllProducts</a>
<a href="logout">Logout</a>
    
</body>
</html>