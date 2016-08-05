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

	/*public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;*/
	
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
			query = conn.prepareStatement("INSERT INTO Subtitles " + "(BrandID,LanguageID,ProductColorID, Subtitle)"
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
		  data = data.replaceAll("&iexcl;","¡");
		  data = data.replaceAll("&cent;","¢");
		  data = data.replaceAll("&pound;","£");
		  data = data.replaceAll("&curren;","¤");
		  data = data.replaceAll("&yen;","¥");
		  data = data.replaceAll("&brvbar;","¦");
		  data = data.replaceAll("&sect;","§");
		  data = data.replaceAll("&uml;","¨");
		  data = data.replaceAll("&copy;","©");
		  data = data.replaceAll("&ordf;","ª");
		  data = data.replaceAll("&laquo;","«");
		  data = data.replaceAll("&not;","¬");
		  data = data.replaceAll("&shy;","");
		  data = data.replaceAll("&reg;","®");
		  data = data.replaceAll("&macr;","¯");
		  data = data.replaceAll("&deg;","°");
		  data = data.replaceAll("&plusmn;","±");
		  data = data.replaceAll("&sup2;","²");
		  data = data.replaceAll("&sup3;","³");
		  data = data.replaceAll("&acute;","´");
		  data = data.replaceAll("&micro;","µ");
		  data = data.replaceAll("&para;","¶");
		  data = data.replaceAll("&middot;","·");
		  data = data.replaceAll("&cedil;","¸");
		  data = data.replaceAll("&sup1;","¹");
		  data = data.replaceAll("&ordm;","º");
		  data = data.replaceAll("&raquo;","»");
		  data = data.replaceAll("&frac14;","¼");
		  data = data.replaceAll("&frac12;","½");
		  data = data.replaceAll("&frac34;","¾");
		  data = data.replaceAll("&iquest;","¿");
		  data = data.replaceAll("&times;","×");
		  data = data.replaceAll("&divide;","÷");
		  data = data.replaceAll("&Agrave;","À");
		  data = data.replaceAll("&Aacute;","Á");
		  data = data.replaceAll("&Acirc;","Â");
		  data = data.replaceAll("&Atilde;","Ã");
		  data = data.replaceAll("&Auml;","Ä");
		  data = data.replaceAll("&Aring;","Å");
		  data = data.replaceAll("&AElig;","Æ");
		  data = data.replaceAll("&Ccedil;","Ç");
		  data = data.replaceAll("&Egrave;","È");
		  data = data.replaceAll("&Eacute;","É");
		  data = data.replaceAll("&Ecirc;","Ê");
		  data = data.replaceAll("&Euml;","Ë");
		  data = data.replaceAll("&Igrave;","Ì");
		  data = data.replaceAll("&Iacute;","Í");
		  data = data.replaceAll("&Icirc;","Î");
		  data = data.replaceAll("&Iuml;","Ï");
		  data = data.replaceAll("&ETH;","Ð");
		  data = data.replaceAll("&Ntilde;","Ñ");
		  data = data.replaceAll("&Ograve;","Ò");
		  data = data.replaceAll("&Oacute;","Ó");
		  data = data.replaceAll("&Ocirc;","Ô");
		  data = data.replaceAll("&Otilde;","Õ");
		  data = data.replaceAll("&Ouml;","Ö");
		  data = data.replaceAll("&Oslash;","Ø");
		  data = data.replaceAll("&Ugrave;","Ù");
		  data = data.replaceAll("&Uacute;","Ú");
		  data = data.replaceAll("&Ucirc;","Û");
		  data = data.replaceAll("&Uuml;","Ü");
		  data = data.replaceAll("&Yacute;","Ý");
		  data = data.replaceAll("&THORN;","Þ");
		  data = data.replaceAll("&szlig;","ß");
		  data = data.replaceAll("&agrave;","à");
		  data = data.replaceAll("&aacute;","á");
		  data = data.replaceAll("&acirc;","â");
		  data = data.replaceAll("&atilde;","ã");
		  data = data.replaceAll("&auml;","ä");
		  data = data.replaceAll("&aring;","å");
		  data = data.replaceAll("&aelig;","æ");
		  data = data.replaceAll("&ccedil;","ç");
		  data = data.replaceAll("&egrave;","è");
		  data = data.replaceAll("&eacute;","é");
		  data = data.replaceAll("&ecirc;","ê");
		  data = data.replaceAll("&euml;","ë");
		  data = data.replaceAll("&igrave;","ì");
		  data = data.replaceAll("&iacute;","í");
		  data = data.replaceAll("&icirc;","î");
		  data = data.replaceAll("&iuml;","ï");
		  data = data.replaceAll("&eth;","ð");
		  data = data.replaceAll("&ntilde;","ñ");
		  data = data.replaceAll("&ograve;","ò");
		  data = data.replaceAll("&oacute;","ó");
		  data = data.replaceAll("&ocirc;","ô");
		  data = data.replaceAll("&otilde;","õ");
		  data = data.replaceAll("&ouml;","ö");
		  data = data.replaceAll("&oslash;","ø");
		  data = data.replaceAll("&ugrave;","ù");
		  data = data.replaceAll("&uacute;","ú");
		  data = data.replaceAll("&ucirc;","û");
		  data = data.replaceAll("&uuml;","ü");
		  data = data.replaceAll("&yacute;","ý");
		  data = data.replaceAll("&thorn;","þ");
		  data = data.replaceAll("&yuml;","ÿ");


		
		return data;
	}
}