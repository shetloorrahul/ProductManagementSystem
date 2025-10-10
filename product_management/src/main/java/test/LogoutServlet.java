package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet
{
     
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException
	{
		 PrintWriter out = res.getWriter();
		 res.setContentType("text/html");
		  HttpSession hs = req.getSession(false);
		  if(hs==null) {
			  out.println("session expired");
			  req.getRequestDispatcher("adminlogin.html").include(req, res);
		  }else {
			  hs.removeAttribute("result");
			  hs.removeAttribute("success");
			  req.getRequestDispatcher("Logout.jsp").forward(req, res);
		  }

		
	}
}
