package test;

import java.sql.Connection;
import java.sql.PreparedStatement;


public class AdminRegisterDAO 
{

	int k=0;
	
	
	
	public int register(AdminBean ab) 
	{
		try
		{
			
		
		Connection con = DBCon.con();
		PreparedStatement st = con.prepareStatement("insert into admin values(?,?,?,?,?)");
		st.setString(1, ab.getName());
		st.setString(2, ab.getmId());
		st.setLong(3, ab.getPhno());
		st.setString(4, ab.getPass());
	    st.setString(5, ab.getCpass());
	    
	    k = st.executeUpdate();
	    
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	    return k;
		
	}

}
