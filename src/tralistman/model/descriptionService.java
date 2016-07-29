package tralistman.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import tralistman.config.DbConnection;

public class descriptionService { 

	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;

	public Map<Integer, String> getBrands() {
		Map<Integer, String> BrandList = new HashMap<Integer, String>();
		conn = DbConnection.repreaderCFXb2b();
		try {
			query = conn.prepareStatement("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME)AS BrandName " + "FROM brands");
			rs = query.executeQuery();
			while (rs.next()) {
				BrandList.put(rs.getInt("BrandID"), rs.getString("BrandName"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		return BrandList;

	}

	public Map<Integer, String> getProductTypes() {
		Map<Integer, String> ProductList = new HashMap<Integer, String>();
		conn = DbConnection.repreaderCFXb2b();
		try {
			query = conn.prepareStatement("SELECT ProductColorID, Description FROM `uv_product_colors`");
			rs = query.executeQuery();
			while (rs.next()) {
				ProductList.put(rs.getInt("ProductColorID"), rs.getString("Description"));

			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return ProductList;

	}

	public Map<Integer, String> getLanguage() {

		Map<Integer, String> LanguageList = new HashMap<Integer, String>();
		conn = DbConnection.repreaderCFXb2b();
		try {
			query = conn.prepareStatement("SELECT `LanguageID`,NAME FROM languages");
			rs = query.executeQuery();
			while (rs.next()) {
				LanguageList.put(rs.getInt("LanguageID"), rs.getString("NAME"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return LanguageList;

	}
	
	
	
	//////////////////////MOST UPDATED
	
	public boolean updateDescription(String descriptionID, String brandID, String productID, String languageID, String subtitle, String description, String features, String supplied, String save ) 
	{
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("UPDATE description_template_content SET "
					+"BrandID = '"+ languageID +"',"
					+"ProductColorID = '"+ productID +"',"
					+"LanguageID = '"+ productID +"',"
					+"Description =" + "'" + description + "',"
					+"Features ='" + description + "',"
					+"Supplied = '" + supplied + "',"
					+"Save = '" + save+ "'"
					+"WHERE BrandDescriptionID = '"+ descriptionID +"'");
			
			System.out.println("UPDATING DESCRIPTION: " + query);
			if (query.execute());
			{
				return true;
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return false;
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
				return true;
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return false;
	}
	
	public boolean checkDescription(String brandID, String productID, String languageID, String descriptionID) {
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT BrandDescriptionID FROM description_template_content WHERE BrandID ="
					+ brandID + " AND ProductColorID = " + productID + " AND LanguageID = " + languageID + " AND BrandID != "+ descriptionID +"");
			System.out.println(query);
			rs = query.executeQuery();

			if (rs.next()) {
				System.out.println(true);
				return true;
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		System.out.println(false);
		return false;

	}
	
	
}