package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/edit")
public class EditProductDetailsServlet extends HttpServlet
{
     

	@SuppressWarnings( "unchecked" )
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException
     {
    	 PrintWriter out = res.getWriter();
 		
 		res.setContentType("text/html");
    	 HttpSession hs = req.getSession(false);
    	 
    	 if(hs==null)
    	 {
    		 out.println("session expired");
			  req.getRequestDispatcher("adminlogin.html").include(req, res);

    	 }
    	 else
    	 {
    		 
			
			ArrayList<ProductBean> arr = (ArrayList<ProductBean>)hs.getAttribute("result");
			
			int pC=Integer.parseInt(req.getParameter("code"));
			 Iterator<ProductBean> it = arr.iterator();
			 while(it.hasNext()) {
				 ProductBean pb = (ProductBean)it.next();
				 if(pC==pb.getCode()) {
					 req.setAttribute("pbean", pb);
					 req.getRequestDispatcher("EditProduct.jsp").forward(req, res);
					 break;
				 }//end of if
			 }//end of loop

			 
			
    	 }
     }
}
