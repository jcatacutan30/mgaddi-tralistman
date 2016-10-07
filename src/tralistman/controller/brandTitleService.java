package tralistman.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import tralistman.config.DbConnection;
import tralistman.model.brandModel;
import tralistman.model.brandTitleModel;

public class brandTitleService {
	
	public List<brandTitleModel> filterBrandTitle(String keyword, String filter) 
	{
		PreparedStatement pstmt = null;
		ResultSet rs;
		Connection conn = DbConnection.PALServerCFXb2b();
		List<brandTitleModel> brandTitles = new ArrayList<brandTitleModel>();
		String query = null;
		
		if (filter.equals("0")){
			query = "SELECT a.BrandTitleId,a.BrandID,a.LanguageID,b.Label,b.Name AS Brandname,c.Name AS BrandLanguage,a.Title FROM brand_titles a "+
					"INNER JOIN brands b USING (BrandID) "+
					"INNER JOIN languages c USING (LanguageID) "+
					"WHERE CONCAT(b.Label,' ',b.Name,' ',c.Name,' ',a.Title) LIKE '%"+keyword+"%'";
		} else {
			query = "SELECT a.BrandTitleId,a.BrandID,a.LanguageID,b.Label,b.Name AS Brandname,c.Name AS BrandLanguage,a.Title FROM brand_titles a "+
					"INNER JOIN brands b USING (BrandID) "+
					"INNER JOIN languages c USING (LanguageID) "+
					"WHERE " + filter + " like '%" + keyword + "%'";
		}
		try 
		{		
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			int i = 0;
			while (rs.next()) {
				brandTitleModel data = new brandTitleModel();
				
				String label = rs.getString("b.label");
				
				if (label.equals("")) {
					data.setBrandLabel("HC-Custom");
				} else {
					data.setBrandLabel(rs.getString("label"));
				}				
				data.setBrandID(rs.getString("a.BrandID"));
				data.setBrandTitleID(rs.getString("a.BrandTitleId"));
				data.setLanguageID(rs.getString("a.LanguageID"));
				data.setBrandName(rs.getString("Brandname"));
				data.setLanguage(rs.getString("BrandLanguage"));
				data.setBrandTitle(rs.getString("a.Title"));
				brandTitles.add(i, data);
				i++;
			}

		}		
		catch (Exception e) 
		{
			System.out.println(e);
		}


		return brandTitles;

	}

}
