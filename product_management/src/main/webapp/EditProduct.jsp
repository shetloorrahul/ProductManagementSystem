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
ProductBean pb = (ProductBean)request.getAttribute("pbean");
out.println("Page belongs to : "+ab.getName()+"<br>");
%>

<form action="update" method="post">
<input type="hidden" name="pcode" value=<%= pb.getCode() %>>
ProductPrice:<input type="text" name="pprice" value=<%= pb.getPrice() %>><br>
ProductQty:<input type="text" name="pqty" value=<%= pb.getQuantity() %>><br>
<input type="submit" value="UpdateProduct">
</form>


</body>
</html>