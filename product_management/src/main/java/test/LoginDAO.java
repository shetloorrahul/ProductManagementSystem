package test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDAO 
{
	AdminBean ab=new AdminBean();
	
	public AdminBean login(String uname,String pass) throws SQLException
	{
		Connection con = DBCon.con();
		
			PreparedStatement st = con.prepareStatement("select * from admin where name=? and pass=?");
			
			st.setString(1, uname);
			st.setString(2, pass);
			
			 ResultSet eq = st.executeQuery();
			
			if(eq.next())
			{
				
				ab.setName(eq.getString(1));
				ab.setmId(eq.getString(2));
				ab.setPhno(eq.getLong(3));
				ab.setPass(eq.getString(4));
				ab.setCpass(eq.getString(5));
				
				return ab;
			}
			else 
				return null;
			
		
		
	}

}
