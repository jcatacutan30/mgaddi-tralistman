package tralistman.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class DbConnection {

	public static Connection conn;
	public static String ConnectionURL;
	public static String driver;
	
	public static Connection repreaderCon() 
		{
			conn = null;
			ConnectionURL = "jdbc:mysql://192.168.20.168/elcell_co_uk_barcode";
			driver = "com.mysql.jdbc.Driver";
			
			try 
			{
				Class.forName(driver).newInstance();
				conn = DriverManager.getConnection(ConnectionURL, "repreader", "WRuxaV2Yuswe58e4");	
			} 
			catch (Exception e) 
			{
				System.out.println(e);
			} 
			return conn;
			
		}
	
	public static Connection repreaderCFXb2b() 
	{
		conn = null;
		ConnectionURL = "jdbc:mysql://192.168.20.168/cfxb2b_db";
		driver = "com.mysql.jdbc.Driver";
		
		try 
		{
			Class.forName(driver).newInstance();
			conn = DriverManager.getConnection(ConnectionURL, "repreader", "WRuxaV2Yuswe58e4");
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		} 
		return conn;
		
	}
	
	public static Connection PALServerEbayRevision() 
		{
			conn = null;
			ConnectionURL = "jdbc:mysql://192.168.24.52/ebay_revisions";
			driver = "com.mysql.jdbc.Driver";
			
			try 
			{
				Class.forName(driver).newInstance();
				conn = DriverManager.getConnection(ConnectionURL, "kimteam", "kimthegreat");
	
			} 
			catch (Exception e) 
			{
				System.out.println(e);
			} 
			return conn;
			
		}
	public static Connection PALServerCFXb2b() 
	{
		conn = null;
		ConnectionURL = "jdbc:mysql://192.168.24.52/cfxb2b_db";
		driver = "com.mysql.jdbc.Driver";
		
		try 
		{
			Class.forName(driver).newInstance();
			conn = DriverManager.getConnection(ConnectionURL, "kimteam", "kimthegreat");

		} 
		catch (Exception e) 
		{
			System.out.println(e);
		} 
		return conn;
		
	}
	
	public static void closeDB(Connection conn, PreparedStatement query, ResultSet rs)
	{
			if (conn != null) 
			{
				try 
				{
					conn.close();
				}
				catch (SQLException e) 
				{
					e.printStackTrace();
				}
			}
			if (query != null) 
			{
				try 
				{
					query.close();
				}
				catch (SQLException e) 
				{
					e.printStackTrace();
				}
			}
			if (rs != null) 
			{
				try 
				{
					rs.close();
				}
				catch (SQLException e) 
				{
					e.printStackTrace();
				}
			}
		}
}
