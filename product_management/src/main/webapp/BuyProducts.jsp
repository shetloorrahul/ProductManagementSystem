<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*,java.util.*"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <%  
   
   CustomerBean cb=(CustomerBean)session.getAttribute("clogin");
   
   ArrayList<ProductBean> arr= (ArrayList<ProductBean>)session.getAttribute("result");
   
   
   
   Iterator<ProductBean> er = arr.iterator();
   
   while(er.hasNext())
 {
	ProductBean pb= (ProductBean)er.next();
	
	out.print(pb.getName()+"&nbsp&nbsp"
	+pb.getCode()+ "&nbsp&nbsp"+pb.getPrice()+"&nbsp&nbsp"+pb.getQuantity()
	
	+"<a href='buy?code="+pb.getCode()+"'>Buy</a>"+"&nbsp&nbsp"+"<br>");
	
 }

%>
   <h3><a href="logout"><button >Log Out</button></a></h3>
   
</body>
</html>