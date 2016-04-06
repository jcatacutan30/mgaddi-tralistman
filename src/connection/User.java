package connection;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class User {
	
	
	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;
	
	public static int validateUserAccount(String Username, String Password) 
	{
		
		//boolean status = false;
		int UserID = 0;
		query = null;
		rs = null;
		conn = DbManager.repreaderCon();
		try{
			query = conn.prepareStatement("SELECT f_user_profile_id FROM t_user_profile WHERE f_username =? and f_password =?");
			query.setString(1, Username);
			query.setString(2, Password);
			System.out.println(query);
			rs = query.executeQuery();
			//status = rs.next();
				while (rs.next())
				{
					UserID = rs.getInt("f_user_profile_id");	
				}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		} 			
		
		finally 
		{	
			DbManager.closeDB(conn, query, rs);					
		}
		
		return UserID;
	}
	
	public static String validateUserType (int UserID)
	{
		String UserType = null;
		query = null;
		rs = null;
		conn = DbManager.PALServerEbayRevision();
		try{
			query = conn.prepareStatement
					("SELECT b.`user_type`  "
							+ "FROM user_names a "
							+ "INNER JOIN user_type b "
							+ "USING(User_typeID) "
							+ "WHERE userID =" + UserID);
			
			System.out.println(query);
			rs = query.executeQuery();
			//status = rs.next();
				while (rs.next())
				{
					UserType = rs.getString("user_type");	
				}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}		
		
		finally
		{			
			DbManager.closeDB(conn, query, rs);
		}
		
		if (UserType == null)
		{
			UserType = "Invalid User!";
		}
		
		return UserType;	
		
	}
	
	public static List<String> getBrands()
	{
		String Brands = null;
		query = null;
		rs = null;
		List<String> brandlist = new ArrayList<String>();
		conn = DbManager.PALServerCFXb2b();
		try{
			query = conn.prepareStatement
					("SELECT CONCAT(`BrandID`,' - ', NAME)AS BrandName "
							+ "FROM brands");
			
			System.out.println(query);
			rs = query.executeQuery();
			//status = rs.next();
				while (rs.next())
				{
					Brands = rs.getString("BrandName");	
					brandlist.add(Brands);
				}
		} 
		catch (Exception e) 
		{
			System.out.println(e);
		}		
		
		finally
		{			
			DbManager.closeDB(conn, query, rs);
		}	
		
		return brandlist;	
		
	}
		
	
		

}
