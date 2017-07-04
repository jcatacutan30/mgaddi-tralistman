package tralistman.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tralistman.config.DbConnection;
import tralistman.model.descriptionModel;

public class descriptionService {
	
	public boolean checkDescription(String method, String brandID, String productID, String languageID, String descriptionID) {
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;
		String value = null;
		if(method.equals("update-description-validation")){
			value = ("SELECT BrandDescriptionID "
											+"FROM description_template_content "
											+"WHERE BrandID = "+ brandID + " "
											+"AND ProductColorID = " + productID + " "
											+"AND LanguageID = " + languageID + " "
											+"AND BrandDescriptionID != "+ descriptionID +"");			
		}
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement(value);
			rs = query.executeQuery();
			if(rs.next()){
				return true;
			}
			query.close();
			conn.close();					

		} catch (Exception e) {
			System.out.println(e);
		}
	return false;

	}
	
	/*check if subtitle is available. if not : ADD SUBTITLE*/
	public boolean checkSubtitle(String brandID, String productID, String languageID) 
	{
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("SELECT * FROM subtitles"
											+" WHERE BrandID = '"+ brandID +"' "
											+"AND ProductColorID = '"+ productID +"' "
											+"AND LanguageID = '"+ languageID +"'");
			rs = query.executeQuery();
			if(rs.next()){
				return true;
			}
			query.close();
			conn.close();		
		}
		catch (Exception e) {
			System.out.println(e);
		}

		return false;

	}
	
	/*############################ ADD NEW  DESCRIPTION #############################*/
	public boolean addDescription(String brandID,String productID,String languageID,String subtitle,String description,String features,String supplied,String save) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			//PRODUCT TYPE = H11
			if((productID.equals("22")) || (productID.equals("23")) || (productID.equals("24"))){
				query = conn.prepareStatement("INSERT INTO description_template_content "
						+ "(BrandID,ProductColorID,LanguageID,Description,Features,Supplied,Save)"
						+ "VALUES('" + brandID + "','22','" + languageID + "','" + description + "','" + features + "','" + supplied + "','" + save + "'),"
						+ "('" + brandID + "','23','" + languageID + "','" + description + "','" + features + "','" + supplied + "','" + save + "'),"
						+ "('" + brandID + "','24','" + languageID + "','" + description + "','" + features + "','" + supplied + "','" + save + "')");
			} else {
				query = conn.prepareStatement("INSERT INTO description_template_content "
						+ "(BrandID,ProductColorID,LanguageID,Description,Features,Supplied,Save)" + "VALUES('"
						+ brandID + "','" + productID + "','" + languageID + "','" + description + "','" + features + "','" + supplied + "','" + save + "')");
			}
			rs = query.executeUpdate();
			System.out.println("rs result for adding  " + rs);
			if(rs > 0){
				return true;
			}
			query.close();
			conn.close();	
		}
		catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}
	
	public boolean addSubtitle(String method, String brandID, String productID, String languageID, String subtitle) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			
			if(method.equals("add-new-description")){
				if((productID.equals("22")) || (productID.equals("23")) || (productID.equals("24"))){
					query = conn.prepareStatement("INSERT INTO subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
							+ "VALUES('" + brandID + "','" + languageID + "','22','" + subtitle + "'),"
							+ "('" + brandID + "','" + languageID + "','23','" + subtitle + "'),"
							+ "('" + brandID + "','" + languageID + "','24','" + subtitle + "')");
				} 
				else{
					query = conn.prepareStatement("INSERT INTO subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
						+ "VALUES('" + brandID + "','" + languageID + "','" + productID + "','" + subtitle + "')");
				}
			}
			else{
				query = conn.prepareStatement("INSERT INTO subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
					+ "VALUES('" + brandID + "','" + languageID + "','" + productID + "','" + subtitle + "')");
			}
			rs = query.executeUpdate();
			if(rs > 0){
				return true;
			}
			query.close();
			conn.close();	
		}

		catch (Exception e) {
			System.out.println(e);
		}
		return false;
	}
	/*############################ end ADD NEW  DESCRIPTION #############################*/
	
	/*############################### UPDATE DESCRIPTION ################################*/
	public boolean updateDescription(String descriptionID, String brandID, String productID, String languageID, String subtitle, String description, String features, String supplied, String save ) 
	{
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("UPDATE description_template_content SET "
											+"BrandID = '"+ brandID +"',"
											+"ProductColorID = '"+ productID +"',"
											+"LanguageID = '"+ languageID +"',"
											+"Description =" + "'" + description + "',"
											+"Features ='" + features + "',"
											+"Supplied = '" + supplied + "',"
											+"Save = '" + save+ "'"
											+"WHERE BrandDescriptionID = '"+ descriptionID +"'");			
			rs = query.executeUpdate();
			if(rs > 0){
				return true;
			}
			query.close();
			conn.close();	

		} catch (Exception e) {
			System.out.println(e);
		}
	

		return false;
	}
	
	public boolean updateSubtitle(String brandID, String productID, String languageID, String subtitle) 
	{
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("UPDATE subtitles SET "
											+"Subtitle =" + "'" + subtitle+ "'"
											+"WHERE BrandID = '" + brandID + "' "
											+"AND ProductColorID = '" + productID + "' "
											+"AND LanguageID = '"+ languageID + "'");
			rs = query.executeUpdate();
			if(rs > 0){
				return true;
			}
			query.close();
			conn.close();		
			
		} catch (Exception e) {
			System.out.println(e);
		}

		return false;
	}
	/*############################ end UPDATE DESCRIPTION #############################*/

	/*################################ VIEW/FILTER DESCRIPTION ###############################*/
	public Map<Integer, String> getDescriptionBrands() {
		Map<Integer, String> brands = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt  = null;
		ResultSet rs = null;
		String query = null;	
		try	{	
			query = ("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME) AS BrandName "
					+ "FROM description_template_content "
					+ "INNER JOIN brands USING(BrandID)");	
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
	
	public Map<Integer, String> getDescriptionProducts(String brandID) {
		Map<Integer, String> products = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		String condition = null;
		if (brandID == null){
			condition = "";
		} else {
			condition = "WHERE BrandID = '"+ brandID +"'";
		}
		query = ("SELECT DISTINCT (a.ProductColorID), "
				+ "CONCAT(c.`Description`, ' - ', d.`Description`) AS Description "
				+ "FROM description_template_content a "
				+ "INNER JOIN product_colors b USING (ProductColorID) "
				+ "INNER JOIN products c USING (ProductID) "
				+ "INNER JOIN colors d USING (ColorID)"
				+ condition);

		try {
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
	
	public Map<Integer, String> getDescriptionLanguages(String brandID, String productID ) {
		Map<Integer, String> languages = new HashMap<Integer, String>();
		Connection conn = DbConnection.PALServerCFXb2b();
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		String query = null;
		String condition = null;
		if((brandID == null) && (productID == null)){
			condition = "";				
		} else {
			condition = "WHERE ProductColorID = '"+ productID +"' AND BrandID = '"+ brandID +"'";
		}
		query = ("SELECT DISTINCT(LanguageID),NAME "
				+ "FROM description_template_content "
				+ "INNER JOIN languages a  USING(LanguageID) "
				+ condition);
		
		try {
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
	
	public Map<String, String> getDescriptionFormat(String productID, String languageID ) {
		Map<String, String> values = new HashMap<String, String>();
		Connection conn = DbConnection.localPALServerCFXb2b();
		PreparedStatement pstmt = null;
		ResultSet rs = null;		
		try {
			pstmt = conn.prepareStatement("SELECT Description,Features,Supplied,Save FROM cfxb2b_db.description_format WHERE ProductColorID = '"+ productID +"' AND LanguageID = '"+ languageID +"'");
			rs = pstmt.executeQuery();
			while (rs.next()) {
				values.put("Description", rs.getString("Description"));
				values.put("Features", rs.getString("Features"));
				values.put("Supplied", rs.getString("Supplied"));
				values.put("Save", rs.getString("Save"));
			}
			rs.close();
			pstmt.close();
			conn.close();	
		}
		catch (Exception e) {
			System.out.println(e);
		}		
		return values;
	}
	public List<descriptionModel> filterDescription (String method, String brandID, String productID, String languageID, String descriptionID, String subtitleID) {
		ResultSet rs_viewDescription = null;
		PreparedStatement query_description = null;
		Connection conn_description = null;
		List<descriptionModel> description_values = new ArrayList<descriptionModel>();
		String condition = null;
		String language = "";
		if(!languageID.equals("0"))	{
			language = "AND a.LanguageID = "+languageID+"";	
		}

		if(method.equals("display-description-filter")) {
			condition = ("WHERE a.BrandID = '"+ brandID +"' AND a.ProductColorID = '"+ productID +"'"+language + " ORDER BY LanguageID");
		}
		else if(method.equals("description-filter-by-language")) {
			condition = ("WHERE a.BrandDescriptionID = '"+ descriptionID +"'");
		}
		conn_description = DbConnection.PALServerCFXb2b();
        try {                        
        	query_description = conn_description.prepareStatement("SELECT a.BrandDescriptionID AS 'descriptionID', a.BrandID AS 'brandID', a.ProductColorID AS 'productID', a.LanguageID AS 'languageID', a.Description AS 'description', a.Features AS 'features', a.Supplied AS 'supplied', a.Save AS 'save', b.Label AS 'brand', CONCAT(d.ProductCode, e.ColorCode) AS 'productType', f.Name AS 'language'"
											+"FROM description_template_content a  "
											+"INNER JOIN brands b USING (BrandID)  "
											+"INNER JOIN product_colors c USING (ProductColorID) "
											+"INNER JOIN products d USING (ProductID) "
											+"INNER JOIN colors e USING (ColorID) "
											+"INNER JOIN languages f USING (LanguageID) "
											+condition);
            rs_viewDescription = query_description.executeQuery();           
            int i =0;
            while (rs_viewDescription.next()) 
            {
            	descriptionModel data = new descriptionModel();
            	String subtitle = null;

            	subtitle = displaySubitleFilter(rs_viewDescription.getString("brandID"), rs_viewDescription.getString("productID"), rs_viewDescription.getString("languageID"));
            	String[] parts = subtitle.split("-");
            	String ID = parts[0];
            	subtitle = parts[1];
            	
            	data.setDescriptionID(rs_viewDescription.getInt("descriptionID"));
            	data.setBrandID(rs_viewDescription.getInt("brandID"));
            	data.setProductID(rs_viewDescription.getInt("productID"));
            	data.setLanguageID(rs_viewDescription.getInt("languageID"));
                data.setSubtitleID(ID);
                data.setDescription(rs_viewDescription.getString("description"));
                data.setFeatures(rs_viewDescription.getString("features"));
                data.setSupplied(rs_viewDescription.getString("supplied"));
                data.setSave(rs_viewDescription.getString("save"));
                data.setBrand(rs_viewDescription.getString("brand"));
                data.setProductType(rs_viewDescription.getString("productType"));
                data.setLanguage(rs_viewDescription.getString("language"));
             	data.setSubtitle(subtitle);
             	description_values.add(i,data);
                i++;
            }
            rs_viewDescription.close();
            query_description.close();
            conn_description.close();
            
        }
       
        catch (Exception e) 
        {
            System.out.println(e);
        } 

        return description_values;

	}
	
	public String displaySubitleFilter(String brandID, String productID, String languageID) {
		PreparedStatement query = null;
		ResultSet rs = null;
		Connection conn = null;
		String data = null;
		String subtitle = null;
		String subtitleID = null;
		String language = "";
		if(!languageID.equals("0"))	{
			language = " AND LanguageID = "+languageID+"";	
		}
		conn = DbConnection.PALServerCFXb2b();
		try {		
			query = conn.prepareStatement(
					"SELECT SubtitleID, Subtitle FROM subtitles  WHERE BrandID = '"+  brandID + "' AND ProductColorID = '"+ productID +"'"+ language);
			rs = query.executeQuery();
			if(rs.next()) {
				subtitleID = rs.getString("SubtitleID");
				subtitle = rs.getString("Subtitle");
				data = subtitleID + "-" + subtitle;
			}
			else{
	            data = "NULL-Subtitle not available";      
			}
			rs.close();
			query.close();
			conn.close();			
			
		} 
		catch (Exception e) {
            System.out.println(e);
        }
		return data;
	}
	/*############################## end VIEW/FILTER DESCRIPTION #############################*/
}
