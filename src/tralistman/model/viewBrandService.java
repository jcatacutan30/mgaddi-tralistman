package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import tralistman.config.DbConnection;

public class viewBrandService {

	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;

	public List<viewBrandModel> getAllBrands(String brandID) 
	{
		List<viewBrandModel> data = new ArrayList<viewBrandModel>();
		conn = DbConnection.PALServerCFXb2b();
		try 
		{
			String limit = "";
			if(brandID == "0"){
				
			}
			String filter = "WHERE BrandID ="+brandID;
			query = conn.prepareStatement("SELECT BrandID, NAME, label, TemplateDirectory, BrandFPID, HasPackaging, HasMaxSizePackaging FROM brands LIMIT 5");
			System.out.println("check this" + query);
			rs = query.executeQuery();
			int i = 0;
			while (rs.next()) {
				viewBrandModel values = new viewBrandModel();
				String label = rs.getString("label");
				if (label.equals(""))
				{
					values.setBrand_Label("HC-Custom");

				}
				else
				{
					values.setBrand_Label(rs.getString("label"));

				}
				values.setBrand_id(rs.getInt("BrandID"));
				values.setBrand_name(rs.getString("NAME"));
				values.setTemplate_directory(rs.getString("TemplateDirectory"));
				values.setBrandFPID(rs.getString("BrandFPID"));
				values.setBrand_packaging(rs.getString("HasPackaging"));
				values.setBrand_max_packaging(rs.getString("HasMaxSizePackaging"));
				data.add(i, values);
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

}
