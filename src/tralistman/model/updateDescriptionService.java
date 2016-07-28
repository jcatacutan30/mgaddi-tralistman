package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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
	
	public List<updateDescriptionModel> getAllData(String brandID, String productColorID, String languageID) {

		List<updateDescriptionModel> data = new ArrayList<updateDescriptionModel>();
		conn = DbConnection.PALServerCFXb2b();
		String language = "";
		if(!languageID.equals("0"))
		{
			language = "AND a.LanguageID = '"+ languageID +"'";	
		}
		try {			

			System.out.println("This is language => "+languageID);			
			
			query = conn.prepareStatement(
					"SELECT a.BrandDescriptionID, a.Description,a.Features,a.Supplied,a.Save, b.Label, CONCAT(c.ProductCode,c.ColorCode) AS 'ProductCode', d.Name AS 'LanguageName', e.subtitle "+
							"FROM description_template_content a "+
							"INNER JOIN brands b USING (BrandID)"+
							"INNER JOIN uv_product_colors c USING (ProductColorID) "+
							"INNER JOIN languages d USING(LanguageID)"+
							"INNER JOIN subtitles e "+
							"ON (a.`BrandID` = e.`BrandID` AND a.`LanguageID` = e.`LanguageID` AND a.`ProductColorID` = e.`ProductColorID`)"+
							"WHERE a.BrandID = '"
							+ brandID + "' AND a.ProductColorID = '"+ productColorID +"'" +language);
			System.out.println("check this" + query);
			rs = query.executeQuery();
			int i =0;
			
			while (rs.next()) 
			{
				updateDescriptionModel values = new updateDescriptionModel();				
				values.setDescription(rs.getString("a.Description"));
				values.setFeatures(rs.getString("a.Features"));
				values.setSupplied(rs.getString("a.Supplied"));
				values.setSave(rs.getString("a.Save"));
				values.setBrandLabel(rs.getString("b.Label"));
				values.setProductCode(rs.getString("ProductCode"));
				values.setLanguage(rs.getString("LanguageName"));
				values.setDescriptionID(rs.getInt("a.BrandDescriptionID"));
				values.setSubtitle(rs.getString("e.subtitle"));
				data.add(i,values);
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

		return data;

	}
	
    public Map<String, String> getDescription(String descriptionID) {

        Map<String, String> description = new HashMap<String, String>();
        conn = DbConnection.PALServerCFXb2b();
        try {            

            System.out.println("This is language => "+descriptionID);            
            
            query = conn.prepareStatement("SELECT a.BrandDescriptionID, a.Description, a.Features, a.Supplied, a.Save, b.Name, b.BrandID, c.Description, c.ProductColorID, d.Name AS 'LanguageName', d.LanguageID, e.subtitle  "+
                            "FROM description_template_content a "+
                            "INNER JOIN brands b USING (BrandID)"+
                            "INNER JOIN uv_product_colors c USING (ProductColorID) "+
                            "INNER JOIN languages d USING(LanguageID)"+
                            "INNER JOIN subtitles e "+
                            "ON (a.`BrandID` = e.`BrandID` AND a.`LanguageID` = e.`LanguageID` AND a.`ProductColorID` = e.`ProductColorID`)"+
                            "WHERE a.BrandDescriptionID = '"+ descriptionID +"'");
            System.out.println("check this" + query);
            rs = query.executeQuery();
            
            while (rs.next()) 
            {
                description.put("ID",rs.getString("a.BrandDescriptionID"));
                description.put("Description",rs.getString("a.Description"));
                description.put("Features",rs.getString("a.Features"));
                description.put("Supplied",rs.getString("a.Supplied"));
                description.put("Save",rs.getString("a.Save"));
                description.put(rs.getString("b.BrandID"),rs.getString("b.Name"));
                description.put(rs.getString("c.ProductColorID"),rs.getString("c.Description"));
                description.put(rs.getString("d.LanguageID"),rs.getString("LanguageName"));
                description.put("Subtitle",rs.getString("e.subtitle"));
                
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

        return description;

    }
    

	
	public String getSubtitle(String brandID, String productColorID, String languageID) {
		String subtitle = null;
		conn = DbConnection.PALServerCFXb2b();
		String language = "";
		if(!languageID.equals("0"))
			{
				language = "AND LanguageID = '"+ languageID +"'";	
			}
		try {		
			query = conn.prepareStatement(
					"SELECT Subtitle FROM subtitles  WHERE BrandID = '"+  brandID + "' AND ProductColorID = '"+ productColorID +"'" + language);
			System.out.println(query);
			rs = query.executeQuery();
			while (rs.next()) 
			{
			 subtitle = rs.getString("Subtitle");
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

		System.out.println(subtitle);
		return subtitle;
	}
	
	
	public boolean decodeTemplateUpdates(String BrandID, String ProductID, String LanguageID, String Description,
			String Features, String Supplied, String Save, String Subtitle)
	{
		createDescriptionService decode = new createDescriptionService();
		updateDescriptionService upd = new updateDescriptionService();
		
		String sup = "</p>%0d%0a%0d%0a<p class=\"note\">";
		String emp = "</p>%0d%0a%0d%0a<p><span class=\"emphasize\">";
		Description = Description.replaceAll("<br /><br /><strong>", emp);
		Description = Description.replaceAll("</strong>", "</span>");
		Supplied = Supplied.replaceAll("<br /><br /><em>", sup);
		Supplied = Supplied.replaceAll("<br />", "</p>%0d%0a<p>");
		Supplied = Supplied.replaceAll("</em></p>", "</p>");
		Description = decode.decodeTemplate(Description);		
		Features = decode.decodeTemplate(Features);
		Supplied = decode.decodeTemplate(Supplied);
		Subtitle = decode.decodeTemplate(Subtitle);
		Save = decode.decodeTemplate(Save);
		Subtitle = Subtitle.toUpperCase();
		
		System.out.println("UPDATE: Brand: " + BrandID);
		System.out.println("UPDATE: Product type:" + ProductID);
		System.out.println("UPDATE: Language: " + LanguageID);
		System.out.println("UPDATE: Description: " + Description);
		System.out.println("UPDATE: Features:" + Features);
		System.out.println("UPDATE: Supplied: " + Supplied);
		System.out.println("UPDATE: Save: " + Save);
		System.out.println("UPDATE: Subtitle: " + Subtitle);
		
		boolean updDescription = upd.updDescriptionTemplate(BrandID, ProductID, LanguageID, Description, Features, Supplied, Save);
		boolean updateSubtitle = upd.updSubtitle(BrandID, ProductID, LanguageID, Subtitle);
		if(updateSubtitle && updDescription)
		{
			System.out.println("Description updated.");
			return true;
		}
				
		return false;
	}
	
}