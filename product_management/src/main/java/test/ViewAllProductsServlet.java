package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/display")
public class ViewAllProductsServlet extends HttpServlet 
{
     public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException
     {
    	 PrintWriter out = res.getWriter();
    		
    		res.setContentType("text/html");
    	 HttpSession hs = req.getSession(false);
    	 
    	 if(hs!=null)
    	 {
    		 
    	 
    	  ArrayList<ProductBean> arr = new ViewAllProductsDAO().retrieve();
    	  
    	  if(arr!=null)
    	  {
    		  hs.setAttribute("result", arr);
    		  req.getRequestDispatcher("ViewAllProducts.jsp").forward(req, res);
    	  }
    	  else
    	  {
    		  out.println("no products avaialble add some products");
    		  req.getRequestDispatcher("product.html").include(req, res);
    	  }
    	  
    	 }
    	 else 
    	 {
    		 out.println("session expired");
			  req.getRequestDispatcher("adminlogin.html").include(req, res);
    	 }
    	 
     }
}
