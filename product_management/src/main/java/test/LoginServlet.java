package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@SuppressWarnings("serial")
@WebServlet("/login")
public class LoginServlet extends HttpServlet
{
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	 {
		 AdminBean ab=new AdminBean();
		 PrintWriter out = resp.getWriter();
		 resp.setContentType("text/html");
		 String uname = req.getParameter("uid");
		String pass =req.getParameter("pass");
		 
		 try {
			ab=new LoginDAO().login(uname,pass);
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		     
		 if(ab!= null)
		 {
			 HttpSession hs = req.getSession();
			 hs.setAttribute("success", ab);
			 req.getRequestDispatcher("loginsuccess.jsp").forward(req, resp);
		 }
		 else 
		 {
			 
		 out.println("Admin Login Failed.");
		 req.getRequestDispatcher("adminlogin.html").include(req, resp);
		 }
	 }
}
