package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import tralistman.config.DbConnection;

public class addBrandService {

	public static PreparedStatement query = null;
	public static ResultSet rs = null;
	public static Connection conn = null;
	
    public boolean addBrand(String brand_name, String brand_label, String brand_directory, String brand_FPID, String brand_packaging, String brand_max_packaging, String date_added)
	{
		int brandID = 0;
        if(brand_max_packaging == "on")
        {
            brand_max_packaging = "1";
        }
        else if (brand_packaging == "on")
        {
            brand_packaging = "1";
        }
        else
        {
            brand_packaging = "0";
            brand_max_packaging = "0";
        }

		brandID = getBrandID();
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("INSERT INTO brands "
                    + "(BrandID,Name,Label,TemplateDirectory,BrandFPID,HasPackaging,HasMaxSizePackaging, DateAdded)" + "VALUES('" + brandID + "','" + brand_name
                    + "','" + brand_label + "','" + brand_directory + "','" + brand_FPID + "'," + brand_packaging + "," + brand_max_packaging + ",'" + date_added + "')");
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
	
}
