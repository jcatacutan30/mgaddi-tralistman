package tralistman.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import tralistman.config.DbConnection;

public class globalService {
	
	public Map<Integer, String> getAllBrands() {
		Map<Integer, String> brands = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt  = null;
		ResultSet rs = null;
		String query = null;
		try	{	
			query = ("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME)AS BrandName "
					+ "FROM brands");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				brands.put(rs.getInt("BrandID"), rs.getString("BrandName"));						
			}				
		rs.close();
		pstmt.close();
		conn.close();	
		}			
		catch (Exception e) {
			System.out.println(e);
		}
		return brands;
	}
	
	public Map<Integer, String> getAllProducts(String brandID) {
		Map<Integer, String> products = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		try {
			query = ("SELECT ProductColorID, Description FROM uv_product_colors");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				products.put(rs.getInt("ProductColorID"),
							rs.getString("Description"));	
			}
		rs.close();
		pstmt.close();
		conn.close();	
		}
		catch (Exception e) {
			System.out.println(e);
		}	
		return products;
	}
	
	public Map<Integer, String> getAllLanguages(String brandID, String productID ) {
		Map<Integer, String> languages = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		try {
			query = ("SELECT LanguageID,NAME FROM languages");
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				languages.put(rs.getInt("LanguageID"), rs.getString("NAME"));
			}
		rs.close();
		pstmt.close();
		conn.close();	
		}
		catch (Exception e) {
			System.out.println(e);
		}	
		return languages;
	}
	

}
