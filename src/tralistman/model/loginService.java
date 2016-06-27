package Tralistman.model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Tralistman.config.DbConnection;

public class loginService {

		public static PreparedStatement query = null;
		public static ResultSet rs = null;	
		public static Connection conn = null;
		
		public int validateUserAccount(String username, String password)
		{
			int userid = 0;
			query = null;
			rs = null;
			conn = DbConnection.repreaderCon();
			try {
				query = conn.prepareStatement(
						"SELECT f_user_profile_id " + "FROM t_user_profile " + "WHERE f_username = '"+username+"' and f_password =('"+password+"')");
	/*			query.setString(1, username);
				query.setString(2, password);*/
				System.out.println(query);
				rs = query.executeQuery();
				// status = rs.next();
				while (rs.next()) {
					userid = rs.getInt("f_user_profile_id");
				}

			}

			catch (Exception e) {
				System.out.println(e);
			}

			finally {
				DbConnection.closeDB(conn, query, rs);
			}

			return userid;
		}
		
		public String getUserType(int userid)
		{
			String UserType = null;
			query = null;
			rs = null;
			conn = DbConnection.PALServerEbayRevision();
			try {
				query = conn.prepareStatement("SELECT b.`user_type`  " + "FROM user_names a " + "INNER JOIN user_type b "
						+ "USING(User_typeID) " + "WHERE userID =" + userid);

				System.out.println(query);
				rs = query.executeQuery();
				// status = rs.next();
				while (rs.next()) {
					UserType = rs.getString("user_type");
				}
			} catch (Exception e) {
				System.out.println(e);
			}

			finally {
				DbConnection.closeDB(conn, query, rs);
			}

			if (UserType == null) {
				UserType = "Invalid User!";
			}

			return UserType;
		}
		
		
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
		

	}