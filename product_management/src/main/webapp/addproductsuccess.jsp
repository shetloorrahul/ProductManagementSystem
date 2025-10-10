<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="test.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <div>
   
     <% 
     AdminBean ab = (AdminBean)session.getAttribute("success");
          String name=(String)request.getAttribute("msg");
     
     
                  
     %>
     <h2>page belongs to <%= ab.getName() %></h2>
     <h3><%= name %></h3>
     </div>
     <div>
    <a href="product.html"><button>AddProduct</button></a>
<a href="display"><button>ViewAllProducts</button></a>
<a href="logout"><button>Logout</button></a>

     </div>
</body>
</html>