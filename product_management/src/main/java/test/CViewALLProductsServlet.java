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
@WebServlet("/BuyProducts")
public class CViewALLProductsServlet extends HttpServlet
{
	
	
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
	{
		PrintWriter out = res.getWriter();
		res.setContentType("text/html");
		HttpSession hs = req.getSession(false);
		
		if(hs != null)
		{
			ArrayList<ProductBean> arr=new CViewAllProductsDAO().view();
			
			hs.setAttribute("result", arr);
			
			req.getRequestDispatcher("BuyProducts.jsp").forward(req, res);
			
			
		}
		
		else
		{
			out.println("session expired");
		    req.getRequestDispatcher("customerlogin.html").include(req, res);
		}
		
		
		
	}

}
