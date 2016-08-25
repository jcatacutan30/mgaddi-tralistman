/*package tralistman.model;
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
	public static ResultSet rs = null;
	public static Connection conn = null;
	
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
			System.out.println("UPDATING DESCRIPTION: " + query);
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
	
	public boolean updSubtitle(String BrandID, String ProductID, String LanguageID, String Subtitle) 
	{
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("UPDATE subtitles SET "
											+"Subtitle =" + "'" + Subtitle+ "'"
											+"WHERE BrandID = '" + BrandID + "' "
											+"AND ProductColorID = '" + ProductID + "' "
											+"AND LanguageID = '"+ LanguageID + "'");
			System.out.println(query);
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
	
	public boolean addSubtitle(String BrandID, String LanguageID, String ProductID, String Subtitle) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("INSERT INTO subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
					+ "VALUES('" + BrandID + "','" + LanguageID + "','" + ProductID + "','" + Subtitle + "')");
			System.out.println(query);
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
	public boolean checkSubtitle(String BrandID, String ProductID, String LanguageID, String Subtitle) 
	{
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("SELECT * FROM subtitles"
											+" WHERE BrandID = '"+ BrandID +"' "
											+"AND ProductColorID = '"+ ProductID +"' "
											+"AND LanguageID = '"+ LanguageID +"'");
			System.out.println(query);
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
	
	
	
	public boolean checkDescription(String brandID, String productID, String languageID, String descriptionID,String method) {
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;
		String value = null;
		if(method.equals("Check Description")){
			value = ("SELECT BrandDescriptionID "
											+"FROM description_template_content "
											+"WHERE BrandID = "+ brandID + " "
											+"AND ProductColorID = " + productID + " "
											+"AND LanguageID = " + languageID + " "
											+"AND BrandDescriptionID != "+ descriptionID +"");			
		}
		else if(method.equals("Add Check Description")){
			value = ("SELECT BrandDescriptionID "
											+"FROM description_template_content "
											+"WHERE BrandID = "+ brandID + " "
											+"AND ProductColorID = " + productID + " "
											+"AND LanguageID = " + languageID + "");	
		}
				conn = DbConnection.PALServerCFXb2b();
				try {
					query = conn.prepareStatement(value);
					System.out.println(query);
					rs = query.executeQuery();
					if(rs.next()){
						return true;
					}
					query.close();
					conn.close();					
		
				} catch (Exception e) {
					System.out.println(e);
				}
		
				System.out.println(false);
				return false;

	}
	
	//Get Brands from description_template table
	public Map<Integer, String> getBrandsDescriptionView(String method) {
		PreparedStatement query = null;
		ResultSet rs = null;
		Connection conn = null;
		Map<Integer, String> descriptionBrands = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		String value = null;
		
		if(method.equals("View Brands"))
		{
			value = ("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME) AS BrandName "
						+"FROM description_template_content "
						+"INNER JOIN brands  USING(BrandID)");
		}
		else if(method.equals("Get Brands"))
		{
			value = ("SELECT BrandID, CONCAT(`BrandID`,' - ', NAME)AS BrandName " + "FROM brands");
		}			
			try 
			{
					query = conn.prepareStatement(value);
					System.out.println(method + " : " + query);
					rs = query.executeQuery();
					while (rs.next()) 
					{
						descriptionBrands.put(rs.getInt("BrandID"), rs.getString("BrandName"));						
					}
					rs.close();
					query.close();
					conn.close();	
			}
			catch (Exception e) 
			{
				System.out.println(e);
			}

		return descriptionBrands;
	}
	
	public Map<Integer, String> getProductTypesDescriptionView(String brandID, String method) {
		PreparedStatement query = null;
		ResultSet rs = null;
		Connection conn = null;
		Map<Integer, String> descriptionProductType = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		String value = null;
		if(method.equals("View Product type"))
		{
			value = ("SELECT DISTINCT (a.ProductColorID), "
						+"CONCAT(c.`Description`, ' - ', d.`Description`) AS Description "
						+"FROM description_template_content a "
						+"INNER JOIN product_colors b USING (ProductColorID) "
						+"INNER JOIN products c USING (ProductID) "
						+"INNER JOIN colors d USING (ColorID)"
						+"WHERE BrandID = '"+ brandID +"'");
		}
		else if(method.equals("Get Product type"))
		{
			value = ("SELECT ProductColorID, Description FROM uv_product_colors");
		}
			
		try {
			query = conn.prepareStatement(value);
			System.out.println(method + " : " + query);
			rs = query.executeQuery();
			while (rs.next()) {
				descriptionProductType.put(rs.getInt("ProductColorID"), rs.getString("Description"));

			}
			rs.close();
			query.close();
			conn.close();	
		} catch (Exception e) {
			System.out.println(e);
		}
		return descriptionProductType;

	}
	
	public Map<Integer, String> getLanguageDescriptionView(String brandID, String productID, String method) {
		PreparedStatement query = null;
		ResultSet rs = null;
		Connection conn = null;
		Map<Integer, String> descriptionLanguage = new HashMap<Integer, String>();
		conn = DbConnection.PALServerCFXb2b();
		String value = null;
		if(method.equals("View Language"))
		{
			value = ("SELECT DISTINCT(LanguageID),NAME "
						+"FROM description_template_content "
						+"INNER JOIN languages a  USING(LanguageID) "
						+"WHERE ProductColorID = '"+ productID +"' "
						+"AND BrandID = '"+ brandID +"'");
			
		}
		else if(method.equals("Get Language"))
		{
			value = ("SELECT LanguageID,NAME FROM languages");			
		}
		
		try 
		{
			query = conn.prepareStatement(value);
			System.out.println(method + " : " + query);
			rs = query.executeQuery();
			while (rs.next()) 
			{
				descriptionLanguage.put(rs.getInt("LanguageID"), rs.getString("NAME"));
			}
			rs.close();
			query.close();
			conn.close();	
		}
		catch (Exception e) 
		{
			System.out.println(e);
		}

		return descriptionLanguage;

	}

	//Get All Description by product type
	public List<descriptionModel> viewAllDescription(String brandID, String productID, String languageID, String method, String descriptionID, String subtitleID) {
		ResultSet rs_viewDescription = null;
		PreparedStatement query_description = null;
		Connection conn_description = null;
		List<descriptionModel> description_values = new ArrayList<descriptionModel>();
		String condition = null;
		String language = "";
		if(!languageID.equals("0"))
		{
			language = "AND a.LanguageID = "+languageID+"";	
		}

		if(method.equals("View All Description"))
		{
			condition = ("WHERE a.BrandID = '"+ brandID +"' AND a.ProductColorID = '"+ productID +"'"+language + " ORDER BY LANGUAGE");
		}
		else if(method.equals("View Description"))
		{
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

            System.out.println(method + " : " + query_description);
            rs_viewDescription = query_description.executeQuery();           
            int i =0;
            while (rs_viewDescription.next()) 
            {
            	descriptionModel data = new descriptionModel();
            	String subtitle = null;

            	subtitle = viewAllSubtitle(rs_viewDescription.getString("brandID"), rs_viewDescription.getString("productID"), rs_viewDescription.getString("languageID"));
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
	
	public String viewAllSubtitle(String brandID, String productID, String languageID) {
		PreparedStatement query = null;
		ResultSet rs = null;
		Connection conn = null;
		String data = null;
		String subtitle = null;
		String subtitleID = null;
		String language = "";
		if(!languageID.equals("0"))
		{
			language = " AND LanguageID = "+languageID+"";	
		}
		conn = DbConnection.PALServerCFXb2b();

		try {		
			query = conn.prepareStatement(
					"SELECT SubtitleID, Subtitle FROM subtitles  WHERE BrandID = '"+  brandID + "' AND ProductColorID = '"+ productID +"'"+ language);
			System.out.println(query);
			rs = query.executeQuery();
			if(rs.next()) 
			{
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
		 catch (Exception e) 
        {
            System.out.println(e);
        }
		
		System.out.println(data);
		return data;

	}
	
	public boolean formatDescription(String descriptionID, String brandID, String productID, String languageID, String subtitle, String description, String features, String supplied, String save, String method) {
		boolean description_status = false;
		String sup = "</p>%0d%0a%0d%0a<p class=\"note\">";
		String emp = "</p>%0d%0a%0d%0a<p><span class=\"emphasize\">";
		description = description.replaceAll("<br /><br /><strong>", emp);
		description = description.replaceAll("</p><p><strong>", emp);
		description = description.replaceAll("</strong>", "</span>");
		supplied = supplied.replaceAll("<br /><br /><em>", sup);
		supplied = supplied.replaceAll("</p><p><br /><em>", sup);
		supplied = supplied.replaceAll("</p><p><em>", sup);
		supplied = supplied.replaceAll("</p><p></p><p><em>", sup);
		supplied = supplied.replaceAll("<br />", "</p>%0d%0a<p>");
		supplied = supplied.replaceAll("</em></p>", "</p>");
		description = decodeTemplate(description);	
		
		features = features.replaceAll("'", "''");
		
		String last_features = features.substring(features.length() - 1);
		if (last_features.equals(";")){
			features = features.substring(0, features.length() - 1);
		}
		
		System.out.println("New Features" + features);
		
		features = decodeTemplate(features);
		supplied = decodeTemplate(supplied);
		subtitle = decodeTemplate(subtitle);
		save = decodeTemplate(save);
		subtitle = subtitle.toUpperCase();
		if(method.equals("Update Description")){	
		
			description_status = updateDescription(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save );
			boolean check_subtitle = checkSubtitle(brandID, productID, languageID, subtitle);
			if(check_subtitle){
				updSubtitle(brandID, productID, languageID, subtitle);
			}
			else{
				addSubtitle(brandID, languageID,productID , subtitle);	
			}
			if(description_status)
			{
				return true;
			}
		}
		if(method.equals("Add Description")){
			boolean add_description_status = addDescription(brandID ,productID,languageID,subtitle,description,features,supplied,save);
			boolean add_subtitle_status = addSubtitle(brandID, languageID,productID , subtitle);
			if((add_description_status)&&(add_subtitle_status))
			{
				return true;
			}
		
		}
		
		
		return false;
	}
	
	public boolean addDescription(String brandID,String productID,String languageID,String subtitle,String description,String features,String supplied,String save) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO description_template_content "
					+ "(BrandID,ProductColorID,LanguageID,Description,Features,Supplied,Save)" + "VALUES('" + brandID
					+ "','" + productID + "','" + languageID + "','" + description + "','" + features + "','" + supplied
					+ "','" + save + "')");
			System.out.println(query);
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
	
	public String decodeTemplate(String data) {

		data = data.replaceAll("&quot;", "");
		  data = data.replaceAll("&#39;", "''");
		  data = data.replaceAll("&rsquo;", "''");
		  data = data.replaceAll("&ndash;", "-");
		  data = data.replaceAll("  ", " ");
		  data = data.replaceAll("&apos;","'");
		  data = data.replaceAll("&amp;","&");
		  data = data.replaceAll("&lt;","<");
		  data = data.replaceAll("&gt;",">");
		  data = data.replaceAll("&nbsp;","");
		  data = data.replaceAll("&iexcl;","�");
		  data = data.replaceAll("&cent;","�");
		  data = data.replaceAll("&pound;","�");
		  data = data.replaceAll("&curren;","�");
		  data = data.replaceAll("&yen;","�");
		  data = data.replaceAll("&brvbar;","�");
		  data = data.replaceAll("&sect;","�");
		  data = data.replaceAll("&uml;","�");
		  data = data.replaceAll("&copy;","�");
		  data = data.replaceAll("&ordf;","�");
		  data = data.replaceAll("&laquo;","�");
		  data = data.replaceAll("&not;","�");
		  data = data.replaceAll("&shy;","");
		  data = data.replaceAll("&reg;","�");
		  data = data.replaceAll("&macr;","�");
		  data = data.replaceAll("&deg;","�");
		  data = data.replaceAll("&plusmn;","�");
		  data = data.replaceAll("&sup2;","�");
		  data = data.replaceAll("&sup3;","�");
		  data = data.replaceAll("&acute;","�");
		  data = data.replaceAll("&micro;","�");
		  data = data.replaceAll("&para;","�");
		  data = data.replaceAll("&middot;","�");
		  data = data.replaceAll("&cedil;","�");
		  data = data.replaceAll("&sup1;","�");
		  data = data.replaceAll("&ordm;","�");
		  data = data.replaceAll("&raquo;","�");
		  data = data.replaceAll("&frac14;","�");
		  data = data.replaceAll("&frac12;","�");
		  data = data.replaceAll("&frac34;","�");
		  data = data.replaceAll("&iquest;","�");
		  data = data.replaceAll("&times;","�");
		  data = data.replaceAll("&divide;","�");
		  data = data.replaceAll("&Agrave;","�");
		  data = data.replaceAll("&Aacute;","�");
		  data = data.replaceAll("&Acirc;","�");
		  data = data.replaceAll("&Atilde;","�");
		  data = data.replaceAll("&Auml;","�");
		  data = data.replaceAll("&Aring;","�");
		  data = data.replaceAll("&AElig;","�");
		  data = data.replaceAll("&Ccedil;","�");
		  data = data.replaceAll("&Egrave;","�");
		  data = data.replaceAll("&Eacute;","�");
		  data = data.replaceAll("&Ecirc;","�");
		  data = data.replaceAll("&Euml;","�");
		  data = data.replaceAll("&Igrave;","�");
		  data = data.replaceAll("&Iacute;","�");
		  data = data.replaceAll("&Icirc;","�");
		  data = data.replaceAll("&Iuml;","�");
		  data = data.replaceAll("&ETH;","�");
		  data = data.replaceAll("&Ntilde;","�");
		  data = data.replaceAll("&Ograve;","�");
		  data = data.replaceAll("&Oacute;","�");
		  data = data.replaceAll("&Ocirc;","�");
		  data = data.replaceAll("&Otilde;","�");
		  data = data.replaceAll("&Ouml;","�");
		  data = data.replaceAll("&Oslash;","�");
		  data = data.replaceAll("&Ugrave;","�");
		  data = data.replaceAll("&Uacute;","�");
		  data = data.replaceAll("&Ucirc;","�");
		  data = data.replaceAll("&Uuml;","�");
		  data = data.replaceAll("&Yacute;","�");
		  data = data.replaceAll("&THORN;","�");
		  data = data.replaceAll("&szlig;","�");
		  data = data.replaceAll("&agrave;","�");
		  data = data.replaceAll("&aacute;","�");
		  data = data.replaceAll("&acirc;","�");
		  data = data.replaceAll("&atilde;","�");
		  data = data.replaceAll("&auml;","�");
		  data = data.replaceAll("&aring;","�");
		  data = data.replaceAll("&aelig;","�");
		  data = data.replaceAll("&ccedil;","�");
		  data = data.replaceAll("&egrave;","�");
		  data = data.replaceAll("&eacute;","�");
		  data = data.replaceAll("&ecirc;","�");
		  data = data.replaceAll("&euml;","�");
		  data = data.replaceAll("&igrave;","�");
		  data = data.replaceAll("&iacute;","�");
		  data = data.replaceAll("&icirc;","�");
		  data = data.replaceAll("&iuml;","�");
		  data = data.replaceAll("&eth;","�");
		  data = data.replaceAll("&ntilde;","�");
		  data = data.replaceAll("&ograve;","�");
		  data = data.replaceAll("&oacute;","�");
		  data = data.replaceAll("&ocirc;","�");
		  data = data.replaceAll("&otilde;","�");
		  data = data.replaceAll("&ouml;","�");
		  data = data.replaceAll("&oslash;","�");
		  data = data.replaceAll("&ugrave;","�");
		  data = data.replaceAll("&uacute;","�");
		  data = data.replaceAll("&ucirc;","�");
		  data = data.replaceAll("&uuml;","�");
		  data = data.replaceAll("&yacute;","�");
		  data = data.replaceAll("&thorn;","�");
		  data = data.replaceAll("&yuml;","�");


		
		return data;
	}
}*/