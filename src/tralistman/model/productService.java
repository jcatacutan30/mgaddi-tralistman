package tralistman.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import tralistman.config.DbConnection;

public class productService {
	
	public boolean checkProductCode(String product_code)
	{		
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT * FROM products WHERE ProductCode  = '"+ product_code +"'");
			System.out.println(query);
			rs = query.executeQuery();
				while(rs.next())
				{
					return true;
				}
				
			query.close();
			conn.close();

		} catch (Exception e) {
			System.out.println(e);
		}		

		return false;
	}	
	public Map<String,String> getAllBrands() 
	{
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;		
		Map<String, String> data = new HashMap<String, String>();
		conn = DbConnection.PALServerCFXb2b();
		try 
		{		
			query = conn.prepareStatement("SELECT ColorID, CONCAT(ColorCode, ' - ' ,Description) AS Colors FROM colors");
			rs = query.executeQuery();
			while (rs.next()) {
				data.put(rs.getString("ColorID"), rs.getString("Colors"));	

			}

		}
		catch (Exception e) {
			System.out.println(e);
		}	
		return data;
	}
	public boolean addProduct(String product_code, String product_description, String product_strawberry_image) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("INSERT INTO products (ProductCode,Description,ListingImageSuffix,ListingImageThumbnail,HasStrawberryImage)"
					+ "VALUES('" + product_code + "','" + product_description + "','" + "" + "','"+""+"',"+ product_strawberry_image +")");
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
	public boolean addProductColor(int product_id, String product_color_id) {
		PreparedStatement query = null;
		int rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		
		try {
			query = conn.prepareStatement("INSERT INTO product_colors (ProductID,ColorID)"
					+ " VALUES (" + product_id + "," + product_color_id + ")");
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
	public int getProductID()
	{	
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;		
		conn = DbConnection.PALServerCFXb2b();
		try {
			query = conn.prepareStatement("SELECT MAX(ProductID) AS ProductID FROM products");
			rs = query.executeQuery();
			while(rs.next())
			{
				int ProductID = rs.getInt("ProductID");
				ProductID = ProductID +1;
				return ProductID;
			}
			rs.close();
			query.close();
			conn.close();	

		} catch (Exception e) {
			System.out.println(e);
		}

		return 0;
	}
	public List<productModel> getAllProducts() 	{
		PreparedStatement query = null;
		ResultSet rs;
		Connection conn = null;				
		List<productModel> values = new ArrayList<productModel>();
		conn = DbConnection.PALServerCFXb2b();		
		try 
		{		
			query = conn.prepareStatement("SELECT a.ProductColorID, a.ColorID, a.ProductID, a.ProductCode, a.ColorCode, a.ColorDescription, a.ProductDescription, b.HasStrawberryImage FROM uv_product_colors AS `a` INNER JOIN products AS `b` USING(ProductID)");
			
			System.out.println("check this" + query);
			rs = query.executeQuery();
			int i = 0;
			while (rs.next()) {
				productModel data = new productModel();
				data.setProduct_colorID(rs.getString("ProductColorID"));
				data.setProductID(rs.getString("ProductID"));
				data.setProduct_code(rs.getString("ProductCode"));
				data.setProduct_description(rs.getString("ProductDescription"));
				data.setColorID(rs.getString("ColorID"));
				data.setColor_code(rs.getString("ColorCode"));
				data.setColor_description(rs.getString("ColorDescription"));
				data.setHas_Strawberry(rs.getString("HasStrawberryImage"));
				values.add(i,data);
				i++;				
			}
			rs.close();
			query.close();
			conn.close();	

		}
		
		catch (Exception e) 
		{
			System.out.println(e);
		}

		
		return values;

	}
		
}
