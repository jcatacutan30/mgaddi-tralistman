package tralistman.model;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tralistman.config.DbConnection;

public class descriptionService { 

	public static PreparedStatement query = null;
	public static PreparedStatement query_description = null;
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
			query = conn.prepareStatement("UPDATE subtitles SET "
											+"Subtitle =" + "'" + Subtitle+ "'"
											+"WHERE BrandID = '" + BrandID + "' "
											+"AND ProductColorID = '" + ProductID + "' "
											+"AND LanguageID = '"+ LanguageID + "'");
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
			query = conn.prepareStatement("SELECT BrandDescriptionID "
											+"FROM description_template_content "
											+"WHERE BrandID = "+ brandID + " "
											+"AND ProductColorID = " + productID + " "
											+"AND LanguageID = " + languageID + " "
											+"AND BrandID != "+ descriptionID +"");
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
	
	//Get Brands from description_template table
	public Map<Integer, String> getBrandsDescriptionView() {
		Map<Integer, String> descriptionBrands = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME) AS BrandName "
											+"FROM description_template_content "
											+"INNER JOIN brands  USING(BrandID)");
			System.out.println("GET EXISTINGS BRANDS TO DESCRIPTION TABLE: " + query);
			rs = query.executeQuery();
			while (rs.next()) {
				descriptionBrands.put(rs.getInt("BrandID"), rs.getString("BrandName"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		return descriptionBrands;
	}
	
	public Map<Integer, String> getProductTypesDescriptionView(String brandID) {
		Map<Integer, String> descriptionProductType = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT DISTINCT (a.ProductColorID), "
											  +"CONCAT(c.`Description`, ' - ', d.`Description`) AS Description "
											  +"FROM description_template_content a "
											  +"INNER JOIN product_colors b USING (ProductColorID) "
											  +"INNER JOIN products c USING (ProductID) "
											  +"INNER JOIN colors d USING (ColorID)"
											  +"WHERE BrandID = '"+ brandID +"'");
			System.out.println("GET EXISTINGS PRODUCTS TO DESCRIPTION TABLE: " + query);
			rs = query.executeQuery();
			while (rs.next()) {
				descriptionProductType.put(rs.getInt("ProductColorID"), rs.getString("Description"));

			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}
		return descriptionProductType;

	}
	
	public Map<Integer, String> getLanguageDescriptionView(String brandID, String productID) {
		Map<Integer, String> descriptionLanguage = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT DISTINCT(LanguageID),NAME "
											+"FROM description_template_content "
											+"INNER JOIN languages a  USING(LanguageID) "
											+"WHERE ProductColorID = '"+ productID +"' "
											+"AND BrandID = '"+ brandID +"'");
			System.out.println("GET EXISTINGS LANGUAGE TO DESCRIPTION TABLE: " + query);
			rs = query.executeQuery();
			while (rs.next()) {
				descriptionLanguage.put(rs.getInt("LanguageID"), rs.getString("NAME"));
			}
		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return descriptionLanguage;

	}

	//Get All Description by product type
	public List<descriptionModel> viewAllDescription(String brandID, String productID, String languageID, String method, String descriptionID) {
		
		
		
		List<descriptionModel> description_values = new ArrayList<descriptionModel>();
		String condition = null;
		String language = "";
		if(!languageID.equals("0"))
		{
			language = "AND a.LanguageID = "+languageID+"";	
		}
		if(method.equals("View All Description"))
		{
			condition = ("WHERE a.BrandID = '"+ brandID +"' AND a.ProductColorID = '"+ productID +"'"+language);
		}
		else if(method.equals("View Description"))
		{
			condition = ("WHERE a.BrandDescriptionID = '"+ descriptionID +"'");
		}
	
	
        conn = DbConnection.PALServerCFXb2b();
        try {                        
        	query_description = conn.prepareStatement("SELECT a.BrandDescriptionID AS 'descriptionID', a.BrandID AS 'brandID', a.ProductColorID AS 'productID', a.LanguageID AS 'languageID', g.SubtitleID AS 'subtitleID', a.Description AS 'description', a.Features AS 'features', a.Supplied AS 'supplied', a.Save AS 'save', b.Label AS 'brand', CONCAT(d.ProductCode, e.ColorCode) AS 'productType', f.Name AS 'language', g.subtitle AS 'subtitle'"
											+"FROM description_template_content a  "
											+"INNER JOIN brands b USING (BrandID)  "
											+"INNER JOIN product_colors c USING (ProductColorID) "
											+"INNER JOIN products d USING (ProductID) "
											+"INNER JOIN colors e USING (ColorID) "
											+"INNER JOIN languages f USING (LanguageID) "
											+"INNER JOIN subtitles g "
												+"ON (a.BrandID = g.BrandID "
												+"AND a.LanguageID = g.LanguageID "
												+"AND a.ProductColorID = g.ProductColorID)" 
											+condition);
        	
        	
            System.out.println("PLEASE PLEASE    " + query);
            rs = query.executeQuery();
            
            
            int i =0;
            while (rs.next()) 
            {
            	
            	descriptionModel data = new descriptionModel();
            	String subtitle = "NULL";
            	//Map<String, String>  subtitle = viewAllSubtitle(brandID, productID, languageID);
            	//System.out.println("Subtitle   " + subtitle);
            	data.setDescriptionID(rs.getInt("descriptionID"));
            	data.setBrandID(rs.getInt("brandID"));
            	data.setProductID(rs.getInt("productID"));
            	data.setLanguageID(rs.getInt("languageID"));
                data.setSubtitleID(rs.getInt("subtitleID"));
                data.setDescription(rs.getString("description"));
                data.setFeatures(rs.getString("features"));
                data.setSupplied(rs.getString("supplied"));
                data.setSave(rs.getString("save"));
                data.setBrand(rs.getString("brand"));
                data.setProductType(rs.getString("productType"));
                data.setLanguage(rs.getString("language"));
               data.setSubtitle(subtitle);
                description_values.add(i,data);
                i++;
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

        return description_values;

	}
	
	public Map<String, String> viewAllSubtitle(String brandID, String productID, String languageID) {
		String subtitle = null;
		 Map<String, String> subtitle_info = new HashMap<String, String>();
		conn = DbConnection.PALServerCFXb2b();

		try {		
			query = conn.prepareStatement(
					"SELECT SubtitleID, Subtitle FROM subtitles  WHERE BrandID = '"+  brandID + "' AND ProductColorID = '"+ productID +"' AND LanguageID = '" + languageID + "'");
			System.out.println(query);
			rs = query.executeQuery();
			while (rs.next()) 
			{
			 subtitle = rs.getString("Subtitle");
			 if(subtitle.equals(null)){
				 subtitle = "Null";
			 }
			 	subtitle_info.put("SubtitleID",rs.getString("SubtitleID"));
			 	subtitle_info.put("Subtitle",rs.getString("Subtitle"));
			 
			}
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}

		

		System.out.println(subtitle);
		return subtitle_info;
	}
}