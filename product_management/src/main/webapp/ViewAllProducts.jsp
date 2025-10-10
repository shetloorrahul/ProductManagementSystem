<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.util.* ,java.io.*,test.* " %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%

AdminBean ab = (AdminBean)session.getAttribute("success");
    
ArrayList<ProductBean> arr= (ArrayList<ProductBean>)session.getAttribute("result");

%>

<h2>Page belongs to <%= ab.getName() %></h2>

<%

if(arr.size()==0)
{
	out.println("<h2>No Products available...</h2>");	
}
else

{
	

Iterator<ProductBean> er = arr.iterator();
    
    while(er.hasNext())
  {
	ProductBean pb= (ProductBean)er.next();
	
	out.print(pb.getName()+"&nbsp&nbsp"
	+pb.getCode()+ "&nbsp&nbsp"+pb.getPrice()+"&nbsp&nbsp"+pb.getQuantity()
	
	+"<a href='edit?code="+pb.getCode()+"'>Edit</a>"+"&nbsp&nbsp"
	+"<a href='delete?code="+pb.getCode()+"'>Delete</a>"+"<br>");
	
  }
}
%>
<br>

<div>
   <h3> <a href="product.html"><button >Add Product</button></a></h3>
    <h3><a href="logout"><button >Log Out</button></a></h3>
</div>
</body>
</html>