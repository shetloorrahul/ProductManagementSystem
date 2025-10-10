package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/register")
public class RegisterServlet extends HttpServlet
{
	 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException 
	 {
		 AdminBean ab=new AdminBean();
		 
		 PrintWriter out = resp.getWriter();
		 resp.setContentType("text/html");
		 ab.setName(req.getParameter("uname"));
		 ab.setmId(req.getParameter("mid"));
		 ab.setPhno(Long.parseLong(req.getParameter("phno")));
		 ab.setPass(req.getParameter("pass"));
		 ab.setCpass(req.getParameter("cpass"));
		 
		 int k = new AdminRegisterDAO().register(ab);
		 
		 if(k>0)
		 {
			 //req.setAttribute("register", "Admin Register Succesfully");
			 out.println("Admin Register Succesfully");
			 req.getRequestDispatcher("adminlogin.html").include(req, resp);
		 }
		 else
		 {
			 //req.setAttribute("register", "Admin Register is not Succesfully");
			 out.println("Admin Register is not Succesfully");
			 req.getRequestDispatcher("register.html").include(req, resp);
		 }
	 }
}
