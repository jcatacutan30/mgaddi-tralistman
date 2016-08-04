package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import tralistman.config.DbConnection;

public class brandService {

	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;
	
    public boolean addBrand(String brand_name, String brand_label, String brand_directory, String brand_FPID, String brand_packaging, String brand_max_packaging, String date_added)
	{
		int brandID = 0;
		int max_packaging=1;
		int packaging = 1;
		System.out.println(brand_max_packaging);
		System.out.println(brand_packaging);

        if(brand_max_packaging == null)
        {
        	max_packaging =0;
        }        
        if(brand_packaging == null)
        {
        	packaging = 0;
        }

    

		brandID = getBrandID();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO brands "
                    + "(BrandID,Name,Label,TemplateDirectory,BrandFPID,HasPackaging,HasMaxSizePackaging, DateAdded)" + "VALUES('" + brandID + "','" + brand_name
                    + "','" + brand_label + "','" + brand_directory + "','" + brand_FPID + "'," + packaging + "," + max_packaging + ",'" + date_added + "')");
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
	
	public int getBrandID()
	{		
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT MAX(BrandID) AS BrandID FROM brands");
			rs = query.executeQuery();
			while(rs.next())
			{
				int brandID = rs.getInt("BrandID");
				brandID = brandID +1;
				return brandID;
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		finally {
			DbConnection.closeDB(conn, query, rs);
		}

		return 0;
	}	
	
	public boolean checkBrandLabel(String brand_label)
	{		
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT DISTINCT(label) AS Label FROM brands WHERE label = '"+ brand_label +"' AND label != ''");
			rs = query.executeQuery();
			System.out.println(query);
			while(rs.next())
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
	
	public List<viewBrandModel> getAllBrands(String brandID) 
	{
		String condition = null;
		List<viewBrandModel> data = new ArrayList<viewBrandModel>();
		conn = DbConnection.PALServerCFXb2b();
		String limit = "";
		if(brandID.equals("0")){
			limit = " LIMIT 12";
			condition = limit;
		}
		else{
			condition = "WHERE BrandID ="+brandID;				
		}
		try 
		{		
			query = conn.prepareStatement("SELECT BrandID, NAME, label, TemplateDirectory, BrandFPID, HasPackaging, HasMaxSizePackaging FROM brands "+ condition);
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
