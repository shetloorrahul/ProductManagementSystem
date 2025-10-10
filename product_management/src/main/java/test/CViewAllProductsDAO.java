package test;

import java.sql.*;
import java.util.ArrayList;

public class CViewAllProductsDAO 
{
	ArrayList<ProductBean> arr =new ArrayList<ProductBean>();
	public ArrayList<ProductBean> view()
	{
		Connection con = DBCon.con();
		ProductBean pb;
		PreparedStatement ps;
		try {
			ps=con.prepareStatement("select * from Product");
			
			ResultSet rs = ps.executeQuery();
			
			arr.clear();
			while(rs.next())
			{
				pb=new ProductBean();
				
				pb.setCode(rs.getInt(1));
				pb.setName(rs.getString(2));
				pb.setPrice(rs.getInt(3));
				pb.setQuantity(rs.getInt(4));
				
				arr.add(pb);
			}
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return arr;
		
	}

}
