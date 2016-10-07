package tralistman.controller;

import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import tralistman.model.brandModel;
public class brandServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		brandService methods = new brandService();
		String method = request.getParameter("method");
		String brandName = request.getParameter("brandName");
		String brandLabel = request.getParameter("brandLabel");
		String brandDirectory = request.getParameter("brandDirectory");
		String brandFPID = request.getParameter("brandFPID");
		String hasPackaging = request.getParameter("hasPackaging");
		String hasMaxSizePackaging = request.getParameter("hasMaxSizePackaging");
		String isCustom = request.getParameter("isCustom");
		String enOnly = request.getParameter("enOnly");
		String brandID = request.getParameter("brandID");
		String dateAdded = dateFormat.format(date);
		
		if (method.equals("add-new-brand")) {
			boolean addBrandStatus = methods.addNewBrand(brandName, brandLabel, brandDirectory, brandFPID, hasPackaging, hasMaxSizePackaging, isCustom, enOnly, dateAdded);
			json = new Gson().toJson(addBrandStatus);
		} else if (method.equals("update-new-brand")) {
			boolean updateBrandStatus = methods.updateBrand(brandID, method, brandName, brandLabel, brandDirectory, brandFPID, hasPackaging, hasMaxSizePackaging, isCustom, enOnly);
			json = new Gson().toJson(updateBrandStatus);

		}
			
	    	response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");
	        response.getWriter().write(json);
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		brandService methods = new brandService();
		String method = request.getParameter("method");
		String keyword = request.getParameter("keyword");
		String filter = request.getParameter("filter");
		String brandLabel = request.getParameter("brandLabel");
		String brandID = request.getParameter("brandID");
		
		
		if (method.equals("check-brand-label")){														//check Brand label if existing to brands table
			boolean status = methods.checkBrandLabel(brandLabel, brandID);
			json = new Gson().toJson(status);
			
		} else if (method.equals("filter-brand")){
			List<brandModel> brand_values = methods.filterBrand(keyword, filter);
			json = new Gson().toJson(brand_values);		
		
		} else if (method.equals("brand-filter-by-brandID")){
			List<brandModel> filterBrand_values = methods.filterBrandById(brandID);
			json = new Gson().toJson(filterBrand_values);		
		}
		
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	

}
