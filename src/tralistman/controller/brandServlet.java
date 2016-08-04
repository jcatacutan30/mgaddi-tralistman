package tralistman.controller;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import tralistman.model.brandService;
import tralistman.model.viewBrandModel;

public class brandServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		boolean addBrand;
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		Date date = new Date();
		brandService methods = new brandService();
		String method = request.getParameter("method");
		String brand_name = request.getParameter("brand_name");
		String brand_label = (request.getParameter("brand_label")).toUpperCase();
		String brand_directory = request.getParameter("brand_directory");
		String brand_FPID = request.getParameter("brand_FPID");
        String brand_packaging = request.getParameter("brand_packaging");
        String brand_max_packaging = request.getParameter("brand_max_packaging"); 
		String date_added = dateFormat.format(date);
        if(method.equals("Add Brand")){
        	addBrand = methods.addBrand(brand_name, brand_label, brand_directory, brand_FPID, brand_packaging, brand_max_packaging, date_added);       	
        }
/*        addBrand = methods.addBrand(brand_name, brand_label, brand_directory, brand_FPID,brand_packaging, brand_max_packaging, date_added);
*/		/*if(addBrand)
		{
			System.out.println("Brands successfully added to the database.");
		}
		else
		{
			System.out.println("Failed to add new brand.");
		}*/
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		brandService methods = new brandService();
		String json = null;
		boolean brandLabel_status;
		String method = request.getParameter("data");		
		String brand_label = request.getParameter("brandLabel");
		String brand_ID = request.getParameter("brandID");

		int brandID;
		
		if(method.equals("check-BrandLabel"))
    	{
			brandLabel_status = methods.checkBrandLabel(brand_label);
	    	json = new Gson().toJson(brandLabel_status);
    	}
		else if(method.equals("Get BrandID"))
    	{
			brandID = methods.getBrandID();
	    	json = new Gson().toJson(brandID);
    	}
		else if(method.equals("Get All"))
    	{
			List<viewBrandModel> brands = methods.getAllBrands(brand_ID);
	    	json = new Gson().toJson(brands);
    	}
		else if(method.equals("View Brands"))
    	{
    		Map<Integer,String> view_brands = methods.getBrands();
			json = new Gson().toJson(view_brands);
			System.out.println(json = new Gson().toJson(view_brands));
    	}
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	

}
