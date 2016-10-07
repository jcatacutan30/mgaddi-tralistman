package tralistman.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import tralistman.config.DbConnection;
import tralistman.model.brandModel;


public class brandService {

	public boolean checkBrandLabel(String brandLabel, String brandID)
	{		
		PreparedStatement pstmt = null;
		ResultSet rs;
		Connection conn = null;
		conn = DbConnection.PALServerCFXb2b();
		String query = null;
		
		if (brandID != "0"){
			query = "SELECT DISTINCT(label) AS Label FROM brands WHERE label = '"+ brandLabel +"' AND label != '' AND BrandID != '"+ brandID +"'";
		} else {
			query = "SELECT DISTINCT(label) AS Label FROM brands WHERE label = '"+ brandLabel +"' AND label != ''";
		}
		System.out.println(query);
		try {
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			if (rs.next())
			{
				return true;
			}
			pstmt.close();
			conn.close();	

		} catch (Exception e) {
			System.out.println(e);
		}

		return false;
	}	
	
	public int getBrandID()
	{		
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT MAX(BrandID) AS BrandID FROM brands");
			rs = query.executeQuery();
			if (rs.next())
			{
				int brandID = rs.getInt("BrandID");
				brandID = brandID +1;
				return brandID;
			}
			query.close();
			conn.close();	

		} catch (Exception e) {
			System.out.println(e);
		}
		return 0;
	}	
	
	
	/*############################ ADD NEW BRAND #############################*/
	public boolean addNewBrand(String brandName, String brandLabel, String brandDirectory, String brandFPID, String hasPackaging, String hasMaxSizePackaging, String isCustom, String enOnly, String dateAdded)
	{
		PreparedStatement query = null;
		int rs;
		Connection conn = null;
		int brandID = 0;  
		brandID = getBrandID();
		if(brandFPID.equals("BrandID")){
			brandFPID = Integer.toString(brandID);
		}
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO brands (BrandID,Name,Label,TemplateDirectory,BrandFPID,HasPackaging,HasMaxSizePackaging,IsCustom,ENOnly,DateAdded)" +
					"VALUES('" + brandID + "','" + brandName + "','" + brandLabel + "','" + brandDirectory + "'," + brandFPID + "," + hasPackaging + "," + hasMaxSizePackaging + "," + isCustom + ","+  enOnly+ ",'"+ dateAdded +"')");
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
	/*############################ end ADD NEW BRAND #############################*/
	

	/*############################ UPDATE BRAND #############################*/
	public boolean updateBrand(String brandID, String method, String brandName, String brandLabel, String brandDirectory, String brandFPID, String hasPackaging, String hasMaxSizePackaging, String isCustom, String enOnly) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("UPDATE brands SET "
											+"Name = '"+ brandName +"',"
											+"Label = '"+ brandLabel +"',"
											+"TemplateDirectory = '"+ brandDirectory +"',"
											+"BrandFPID =" + "" + brandFPID + ","
											+"HasPackaging =" + hasPackaging + ","
											+"HasMaxSizePackaging = " + hasMaxSizePackaging + ","
											+"IsCustom = " + isCustom+ ","
											+"ENOnly = " + enOnly+ ""
											+" WHERE BrandID = "+ brandID);			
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
	/*############################ end UPDATE BRAND #############################*/
	
	/*############################ FILTER BRAND #############################*/
	
	public List<brandModel> filterBrand(String keyword, String filter) 
	{
		PreparedStatement pstmt = null;
		ResultSet rs;
		Connection conn = DbConnection.PALServerCFXb2b();
		List<brandModel> brand_values = new ArrayList<brandModel>();
		String query = null;
		
		if (filter.equals("0")){
			query = "SELECT BrandID, NAME, label, TemplateDirectory, BrandFPID, HasPackaging, HasMaxSizePackaging, IsCustom, ENOnly FROM brands "+
					"WHERE CONCAT(BrandID,' ', NAME,' ', label,' ', TemplateDirectory,' ', BrandFPID,' ', HasPackaging,' ', HasMaxSizePackaging,' ', IsCustom,' ', ENOnly) LIKE '%"+ keyword +"%'";
			
		} else {
			query = "SELECT BrandID, NAME, label, TemplateDirectory, BrandFPID, HasPackaging, HasMaxSizePackaging, IsCustom, ENOnly FROM brands "+
					"WHERE " + filter + " like '%" + keyword + "%'";
		}
	
		try 
		{		
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int i = 0;
			while (rs.next()) {
				brandModel data = new brandModel();
				String label = rs.getString("label");
				
				if (label.equals("")) {
					data.setBrandLabel("HC-Custom");
				} else {
					data.setBrandLabel(rs.getString("label"));
				}
				
				data.setBrandID(rs.getInt("BrandID"));
				data.setBrandName(rs.getString("NAME"));
				data.setTemplateDirectory(rs.getString("TemplateDirectory"));
				data.setBrandFPID(rs.getInt("BrandFPID"));
				data.setHasPackaging(rs.getInt("HasPackaging"));
				data.setHasMaxSizePackaging(rs.getInt("HasMaxSizePackaging"));
				data.setIsCustom(rs.getInt("IsCustom"));
				data.setEnOnly(rs.getInt("ENOnly"));
				brand_values.add(i, data);
				i++;
			}

		}		
		catch (Exception e) 
		{
			System.out.println(e);
		}


		return brand_values;

	}
	
	public List<brandModel> filterBrandById(String brandID) 
	{
		PreparedStatement pstmt = null;
		ResultSet rs;
		Connection conn = DbConnection.PALServerCFXb2b();
		List<brandModel> brand_values = new ArrayList<brandModel>();		
		try 
		{		
			pstmt = conn.prepareStatement("SELECT BrandID, NAME, label, TemplateDirectory, BrandFPID, HasPackaging, HasMaxSizePackaging, IsCustom, ENOnly FROM brands "+
					"WHERE BrandID = '"+  brandID +"'");
			rs = pstmt.executeQuery();
			int i = 0;
			while (rs.next()) {
				brandModel data = new brandModel();
				data.setBrandLabel(rs.getString("label"));							
				data.setBrandID(rs.getInt("BrandID"));
				data.setBrandName(rs.getString("NAME"));
				data.setTemplateDirectory(rs.getString("TemplateDirectory"));
				data.setBrandFPID(rs.getInt("BrandFPID"));
				data.setHasPackaging(rs.getInt("HasPackaging"));
				data.setHasMaxSizePackaging(rs.getInt("HasMaxSizePackaging"));
				data.setIsCustom(rs.getInt("IsCustom"));
				data.setEnOnly(rs.getInt("ENOnly"));
				brand_values.add(i, data);
				i++;
			}

		}		
		catch (Exception e) 
		{
			System.out.println(e);
		}


		return brand_values;

	}/*############################ end FILTER BRAND #############################*/

}
