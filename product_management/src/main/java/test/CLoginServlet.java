package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/clogin")
public class CLoginServlet extends HttpServlet
{
	
      protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException
      {
    	  CustomerBean cb;
    	  PrintWriter out = res.getWriter();
    	 res.setContentType("text/html");
    	  String u = req.getParameter("uname");
    	  String p = req.getParameter("pass");
    	   cb=new CLoginDAO().verify(u, p);
    	  
    	  if(u.equals(cb.getUname()) && p.equals(cb.getPassword()))
    	  {
    		  HttpSession hs = req.getSession();
    		  hs.setAttribute("clogin",cb);
    		 
				req.getRequestDispatcher("CLogin.jsp").forward(req, res);
			
    		  
    	  }
    	  else
    	  {
    		  out.println("login failed try again");
    		  req.getRequestDispatcher("customerlogin.html").include(req, res);
    		  
    	  }
    	  
      }
}
