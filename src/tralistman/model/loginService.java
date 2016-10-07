package tralistman.model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tralistman.config.DbConnection;

public class loginService {	
		
		public String decodePassword(String password) {
			if (!password.isEmpty()) {
				MessageDigest messageDigest;
				try {

					messageDigest = MessageDigest.getInstance("sha-1");
					byte[] passBytes = password.getBytes();
					messageDigest.reset();
					byte[] digested = messageDigest.digest(passBytes);
					StringBuffer sb = new StringBuffer();
					for (int i = 0; i < digested.length; i++) {
						sb.append(Integer.toString((digested[i] & 0xff) + 0x100, 16).substring(1));
					}
					password = sb.toString();
				}

				catch (NoSuchAlgorithmException e) {
					e.printStackTrace();
				}
			}
			return password;

		}
		
		public int validateUser(String username, String password)
		{
			ResultSet rs;
			Connection conn = null;		
			conn = DbConnection.repreaderCon();
			PreparedStatement query = null;
			int userID = 0;
			try {
				query = conn.prepareStatement("SELECT f_user_profile_id FROM t_user_profile "
												+ "WHERE f_username = '"+username+"' "
												+ "AND f_password ='"+password+"'");
				System.out.println(query);
					rs = query.executeQuery();
					if (rs.next()) {	
						userID = rs.getInt("f_user_profile_id");
					}
					rs.close();
					query.close();
					conn.close();	
			}
			catch (Exception e) {
				System.out.println(e);
			}		
		
			return userID;
		}		

}