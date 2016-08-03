package tralistman.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import tralistman.model.descriptionModel;
import tralistman.model.descriptionService;

public class descriptionServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		response.setContentType("text/html");
		String method = request.getParameter("method");
		String descriptionID = request.getParameter("descriptionID");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");
		String languageID = request.getParameter("languageID");
		String subtitle = request.getParameter("subtitle");
		String description = request.getParameter("description");
		String features = request.getParameter("features");
		String supplied = request.getParameter("supplied");
		String save = request.getParameter("save");
		descriptionService methods = new descriptionService();
		if (method.equals("Update Description"))
		{
			boolean updateStatus = methods.formatDescription(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save,method);			
			 System.out.println(updateStatus);
             json = new Gson().toJson(updateStatus);                   
         }	
		else if (method.equals("Add Description"))
		{
			boolean updateStatus = methods.formatDescription(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save,method);			
			 System.out.println(updateStatus);
             json = new Gson().toJson(updateStatus);                   
         }
	    	response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");
	        response.getWriter().write(json);

	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String json = null;
		String method = request.getParameter("method");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");
		String languageID = request.getParameter("languageID");
		String descriptionID = request.getParameter("descriptionID");
		String subtitleID = request.getParameter("subtitleID");
		descriptionService methods = new descriptionService();
    	if(method.equals("Check Description"))
    	{
    		boolean status = methods.checkDescription(brandID, productID, languageID,descriptionID,method);
			json = new Gson().toJson(status);
			System.out.println(json = new Gson().toJson(status));
    	}
    	
    	else if(method.equals("View Brands"))
    	{
    		Map<Integer,String> view_brands = methods.getBrandsDescriptionView(method);
			json = new Gson().toJson(view_brands);
			System.out.println(json = new Gson().toJson(view_brands));
    	}
    	
    	else if(method.equals("View Product type"))
    	{
    		Map<Integer,String> view_product_type = methods.getProductTypesDescriptionView(brandID,method);
			json = new Gson().toJson(view_product_type);
			System.out.println(json = new Gson().toJson(view_product_type));
    	}
    	else if(method.equals("View Language"))
    	{
    		Map<Integer,String> view_language = new HashMap<Integer, String>();
    		view_language = methods.getLanguageDescriptionView(brandID, productID,method);
			System.out.println(view_language);
			json = new Gson().toJson(view_language);
    	}
    	else if(method.equals("View All Description"))
    	{
    		List<descriptionModel> description_values = new ArrayList<descriptionModel>();
    		description_values = methods.viewAllDescription(brandID, productID, languageID,method,descriptionID,subtitleID);
			System.out.println(description_values);
			json = new Gson().toJson(description_values);
    	}
    	
    	else if(method.equals("View Description"))
    	{
    		List<descriptionModel> description_values = new ArrayList<descriptionModel>();
    		description_values = methods.viewAllDescription(brandID, productID, languageID, method,descriptionID,subtitleID);
			System.out.println(description_values);
			json = new Gson().toJson(description_values);
    	}
    	else if(method.equals("Get Brands"))
    	{
    		Map<Integer,String> get_brands = methods.getBrandsDescriptionView(method);
			json = new Gson().toJson(get_brands);
			System.out.println(json = new Gson().toJson(get_brands));
    	}
    	else if(method.equals("Get Product type"))
    	{
    		Map<Integer,String> get_brands = methods.getProductTypesDescriptionView(brandID, method);
			json = new Gson().toJson(get_brands);
			System.out.println(json = new Gson().toJson(get_brands));
    	}
    	else if(method.equals("Get Language"))
    	{
    		Map<Integer,String> get_brands = methods.getLanguageDescriptionView(brandID,productID,method);
			json = new Gson().toJson(get_brands);
			System.out.println(json = new Gson().toJson(get_brands));
    	}
    	if(method.equals("Add Check Description"))
    	{
    		boolean status = methods.checkDescription(brandID, productID, languageID,descriptionID,method);
			json = new Gson().toJson(status);
			System.out.println(json = new Gson().toJson(status));
    	}
    	
      
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	
}

