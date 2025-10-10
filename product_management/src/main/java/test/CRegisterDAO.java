package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CRegisterDAO 
{
	int k=0;
	
	public int register(CustomerBean cb) {
		
		
		Connection con = DBCon.con();
		PreparedStatement st;
		
		try {
			 st = con.prepareStatement("insert into customer values (?,?,?,?,?,?)");
			 
			 st.setString(1, cb.getUname());
			 st.setString(2, cb.getPassword());
			 st.setString(3, cb.getFname());
			 st.setString(4, cb.getLname());
			 st.setString(5, cb.getGmail());
			 st.setLong(6, cb.getPhno());
			
			 k = st.executeUpdate();
			 
			 
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
		
		return k;
		
	}

}
