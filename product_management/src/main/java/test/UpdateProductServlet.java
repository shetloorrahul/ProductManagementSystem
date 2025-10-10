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
@WebServlet("/update")
public class UpdateProductServlet extends HttpServlet
{
    @SuppressWarnings("unchecked")
	protected void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException,ServletException
    {
    	PrintWriter out = res.getWriter();
    	res.setContentType("text/html");
    	   HttpSession hs = req.getSession(false);
    	   if(hs==null) 
    	   {
    		   out.println("session expired");
 			  req.getRequestDispatcher("adminlogin.html").include(req, res);
    	   }else 
    	   {
    		   ArrayList<ProductBean> arr = (ArrayList<ProductBean>)hs.getAttribute("result");
    		   
    		  int pC=Integer.parseInt(req.getParameter("pcode"));
    		   Iterator<ProductBean> it = arr.iterator();
    		   while(it.hasNext()) {
    			   ProductBean pb = (ProductBean)it.next();
    			   if(pC==pb.getCode())
    			   {
    				   pb.setPrice(Integer.parseInt(req.getParameter("pprice")));
    				   pb.setQuantity(Integer.parseInt(req.getParameter("pqty")));
    				   int k = new UpdateProductDAO().update(pb);
						
						if(k>0)
	                       {
							 req.setAttribute("msg", "Product Updated Successfully..<br>");
							   req.getRequestDispatcher("UpdateProduct.jsp").forward(req, res);

	                       }
						break;
						
					
                       
                       
    			   }
    		   }
    		   
    		   
    		   
    	   }
    }
}
