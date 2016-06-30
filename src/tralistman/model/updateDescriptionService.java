package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import tralistman.config.DbConnection;

public class updateDescriptionService {
	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;

	public boolean updDescriptionTemplate(String BrandID, String ProductID, String LanguageID, String Description,
			String Features, String Supplied, String Save ) 
	{
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("UPDATE description_template_content SET Description =" + "'" + Description
					+ "', Features ='" + Features + "', Supplied = '" + Supplied + "',Save = '" + Save
					+ "' WHERE BrandID = '" + BrandID + "' AND ProductColorID = '" + ProductID + "' AND LanguageID = '"
					+ LanguageID + "'");
			System.out.println(query);
			if (query.execute());
			{
				System.out.println("Description updated.");
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return true;
	}
	
	public boolean updSubtitle(String BrandID, String ProductID, String LanguageID, String Subtitle) 
	{
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("UPDATE subtitles SET Subtitle =" + "'" + Subtitle
					+ "' WHERE BrandID = '" + BrandID + "' AND ProductColorID = '" + ProductID + "' AND LanguageID = '"
					+ LanguageID + "'");
			System.out.println(query);
			if (query.execute());
			{
				System.out.println("Subtitle updated.");
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return true;
	}
	
	
	public Map<Integer, String> getExistingBrands() {
		Map<Integer, String> ExistingBrands = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT BrandID, NAME FROM description_template_content INNER JOIN brands  USING(BrandID)");
			System.out.println(query);
			rs = query.executeQuery();
			while (rs.next()) {
				ExistingBrands.put(rs.getInt("BrandID"), rs.getString("NAME"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		return ExistingBrands;
	}
	
	public Map<Integer, String> getExistingProductTypes(String BrandID) {
		Map<Integer, String> ExistingProductTypes = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT DISTINCT(ProductColorID), a.Description FROM description_template_content INNER JOIN uv_product_colors a  USING(ProductColorID) WHERE BrandID = '"+ BrandID +"'");
			System.out.println(query);
			rs = query.executeQuery();
			while (rs.next()) {
				ExistingProductTypes.put(rs.getInt("ProductColorID"), rs.getString("a.Description"));

			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		System.out.println(ExistingProductTypes);

		return ExistingProductTypes;

	}
	
	public Map<Integer, String> getExistingLanguage(String prodType, String BrandID) {
		Map<Integer, String> ExistingLanguage = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT DISTINCT(LanguageID),NAME FROM description_template_content INNER JOIN languages a  USING(LanguageID) WHERE ProductColorID = '"+ prodType +"' AND BrandID = '"+ BrandID +"'");
			System.out.println(query);
			rs = query.executeQuery();
			while (rs.next()) {
				ExistingLanguage.put(rs.getInt("LanguageID"), rs.getString("NAME"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return ExistingLanguage;

	}
	
	public Map<Integer, String> getAllData(String brandID, String productColorID, String languageID) {
		Map<Integer, String> data = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement(
					"SELECT b.Description,b.Features,b.Supplied,b.Save, Subtitle FROM description_template_content b INNER JOIN Subtitles  USING (BrandID) WHERE b.BrandID = '"
							+ brandID + "' AND b.LanguageID = '"+ languageID +"' AND b.ProductColorID = '"+ productColorID +"'");
			rs = query.executeQuery();
			System.out.println(query);
			while (rs.next()) 
			{
				data.put(1, rs.getString("b.Description"));
				data.put(2, rs.getString("b.Features"));
				data.put(3, rs.getString("b.Supplied"));
				data.put(4, rs.getString("b.Save"));
				data.put(5,rs.getString("Subtitle"));
			}
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}

		finally 
		{
			DbConnection.closeDB(conn, query, rs);
		}

		System.out.println(data);
		return data;

	}
	
	
	
	

}