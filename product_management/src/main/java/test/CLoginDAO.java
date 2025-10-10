package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CLoginDAO 
{
     
	CustomerBean cb;
	public CustomerBean verify(String u,String p)
	{
		
		Connection con = DBCon.con();
		PreparedStatement st;
		try {
			st = con.prepareStatement("select * from customer where username=? and password=?");
			st.setString(1, u);
			st.setString(2, p);
			
			ResultSet rs = st.executeQuery();
			
			if(rs.next())
			{
				cb=new CustomerBean();
				cb.setUname(rs.getString(1));
				cb.setPassword(rs.getString(2));
				cb.setFname(rs.getString(3));
				cb.setLname(rs.getString(4));
				cb.setGmail(rs.getString(5));
				cb.setPhno(rs.getLong(6));
				
				
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return cb;
		
	}
}
