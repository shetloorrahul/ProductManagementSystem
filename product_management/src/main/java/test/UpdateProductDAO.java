package test;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class UpdateProductDAO 
{

	public int update(ProductBean pb) 
	{
	    int k=0;
	    
	         Connection con = DBCon.con();
	         PreparedStatement ps;
	         try
	         {
	        	 
	         
	         ps = con.prepareStatement("update product set price=?,stock=? where pcode=?");
	         
	         ps.setInt(1, pb.getPrice());
	         ps.setInt(2, pb.getQuantity());
	         ps.setInt(3, pb.getCode());
	         
	         k = ps.executeUpdate();
	         }
	         catch(Exception e)
	         {
	        	 e.printStackTrace();
	         }
		return k;
	}

}
