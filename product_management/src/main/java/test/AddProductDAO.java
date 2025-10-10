package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddProductDAO

{
	private int k=0;
	
	public int addproduct(ProductBean pb) 
	{
		Connection con = DBCon.con();
		PreparedStatement st;
		try {
			st = con.prepareStatement("insert into product values(?,?,?,?)");
		 
		
			st.setInt(1,pb.getCode() );
			st.setString(2, pb.getName());
			st.setInt(3, pb.getPrice());
			st.setInt(4, pb.getQuantity());
           k= st.executeUpdate();
		}
        catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return k;
		
	}

}
