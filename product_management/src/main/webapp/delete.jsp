<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <%  String msg= (String)request.getAttribute("delete"); 
    
    out.println(msg +" <br>");
    
    %>
    <a href="display"><button>View All Product</button></a>
    <a href="adminlogin.html"><button >Log Out</button></a>
</body>
</html>