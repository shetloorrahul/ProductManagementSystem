package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/cregister")
public class CRegisterServlet extends HttpServlet
{
	
	
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		PrintWriter out = res.getWriter();
		
		res.setContentType("text/html");
		CustomerBean cb=new CustomerBean();
		int k=0;
		
		cb.setUname(req.getParameter("uname"));
		cb.setPassword(req.getParameter("pass"));
		cb.setFname(req.getParameter("fname"));
		cb.setLname(req.getParameter("lname"));
		cb.setGmail(req.getParameter("mid"));
		cb.setPhno(Long.parseLong(req.getParameter("phno")));
		
		
		k = new CRegisterDAO().register(cb);
		
		
		if(k>0)
		{
			out.println("registration successfull" );
			req.getRequestDispatcher("customerlogin.html").include(req, res);
			
		}
		else
		{
			out.println("registration failed" );
			req.getRequestDispatcher("customerlogin.html").include(req, res);
			
		}
	}

}
