package test;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBCon 
{
	private static Connection con=null;

	private  DBCon() {
		
	}
	
	static
	{
		try
		{
			Class.forName(DBInfo.dbUrl);
			con = DriverManager.getConnection(DBInfo.dbCon,DBInfo.dbUser,DBInfo.dbPass);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
	public static Connection con()
	{
		return con;
	}
	
	

}
