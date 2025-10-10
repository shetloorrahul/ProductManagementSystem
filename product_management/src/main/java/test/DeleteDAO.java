package test;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class DeleteDAO 
{
	int k;
	public int delete(ProductBean pb) 
	{
		
		Connection con = DBCon.con();
		
		PreparedStatement ps;
		try
		{
			
		
		ps = con.prepareStatement("delete from product where pcode=?");
		
		
		ps.setInt(1, pb.getCode());
		
		k = ps.executeUpdate();
		
		}
		catch(Exception e)
		{
			
		}
		
		
		return k;
	}

}
