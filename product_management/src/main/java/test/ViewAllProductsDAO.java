package test;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewAllProductsDAO 
{
	
	ProductBean pb=null;
	
	ArrayList<ProductBean> arr=new ArrayList<ProductBean>();

	public ArrayList<ProductBean> retrieve()
	{
		Connection con = DBCon.con();
		PreparedStatement ps;
		try
		{
			ps = con.prepareStatement("select * from product");
			ResultSet rs = ps.executeQuery();
			arr.clear();
			
			while(rs.next())
			{
				pb = new ProductBean();
				pb.setCode(rs.getInt(1));
				pb.setName(rs.getString(2));
				pb.setPrice(rs.getInt(3));
				pb.setQuantity(rs.getInt(4));
				
				arr.add(pb);
				
			}
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return arr;
	}
	
	
	

}
