package test;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/addproduct")
public class AddProductServlet extends HttpServlet 
{

	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException 
	{
		PrintWriter out = res.getWriter();
		
		res.setContentType("text/html");
		HttpSession hs = req.getSession(false);
		
		if( hs!= null)
		{
			
		
		ProductBean pb=new ProductBean();
		
		pb.setCode(Integer.parseInt(req.getParameter("pcode")));
		pb.setName(req.getParameter("pname"));
		pb.setPrice(Integer.parseInt(req.getParameter("pprice")));
		pb.setQuantity(Integer.parseInt(req.getParameter("pstock")));
		
		
			int k= new AddProductDAO().addproduct(pb);
		if(k>0)
		{
			req.setAttribute("msg", "product added succesfully");
			req.getRequestDispatcher("addproductsuccess.jsp").forward(req, res);
		}
		else 
		{
			out.println("product not added");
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
