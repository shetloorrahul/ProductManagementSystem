package test;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@SuppressWarnings("serial")
@WebServlet("/delete")
public class DeleteProductServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	protected void doGet(HttpServletRequest req,HttpServletResponse res) throws ServletException,IOException
    {
    	PrintWriter out = res.getWriter();
		
		res.setContentType("text/html");
    	HttpSession hs = req.getSession(false);
    	
    	if(hs != null)
    	{
    		int pC = Integer.parseInt(req.getParameter("code"));
    		
    		 ArrayList<ProductBean > arr=(ArrayList<ProductBean>) hs.getAttribute("result");
    		 
    		 if(arr.size() != 0)
    		 {
    			 Iterator<ProductBean> it = arr.iterator();
    			 
    			 while(it.hasNext())
    			 {
    				 ProductBean pb = it.next();
    				 
    				 if(pC == pb.getCode())
    				 {
    					 int k=new DeleteDAO().delete(pb);
    					 
    					  arr.remove(pb);
    					 if(k>0)
    					 {
    						 
    						 req.setAttribute("delete", "product Deleted succesfully");
    						 req.getRequestDispatcher("delete.jsp").forward(req, res);
    					 }
    					 break; 
    				 }
    				 
    			 }
    		 }
    	}
    	else
    	{
    		out.println("session expired");
			  req.getRequestDispatcher("adminlogin.html").include(req, res);
    	}
    }
}
