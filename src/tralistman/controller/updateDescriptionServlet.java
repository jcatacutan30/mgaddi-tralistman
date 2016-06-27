package tralistman.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import tralistman.model.updateDescriptionService;

public class updateDescriptionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/*	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			String BrandID = request.getParameter("cboBrands");
			Map<Integer,String> Products = new TreeMap<Integer, String>();
			String json = null;
			descriptionService descService = new descriptionService();
			Products = descService.getExistingProductTypes(BrandID);
			
			json = new Gson().toJson(Products);
			response.setContentType("application/json");
	        response.getWriter().write(json);
	        
			String ProductID = request.getParameter("cboProductTypes");
			String LanguageID = request.getParameter("cboLanguages");
			String Description = request.getParameter("txtDescription");
			String Features = request.getParameter("txtFeatures");
			String Supplied = request.getParameter("txtSupplied");
			String Save = request.getParameter("txtSave");
			String Subtitle = request.getParameter("txtSubtitle");
			updDescriptionService updDescService = new updDescriptionService();
			System.out.println(BrandID);
			System.out.println(ProductID);
			System.out.println(LanguageID);
			System.out.println(Description);
			System.out.println(Features);
			System.out.println(Supplied);
			System.out.println(Save);
			System.out.println(Subtitle);
			
			boolean updateResult = updDescService.updDescriptionTemplate(BrandID, ProductID, LanguageID, Description, Features, Supplied, Save, Subtitle);
			
			
			
			
		}*/
		

		public void doGet(HttpServletRequest request,
	            HttpServletResponse response) throws ServletException, IOException {
			String json = null;
			String method = request.getParameter("data");
	    	String BrandID = request.getParameter("brandID");
	    	String ProductType = request.getParameter("productType");
	    	String language = request.getParameter("languageID");
	    	//#
	    	System.out.println("Method: " + method);
	    	System.out.println(language);
	    	System.out.println(BrandID);
	    	System.out.println(ProductType);
	    	//#
	    	updateDescriptionService descService = new updateDescriptionService();

	    	if(method.equals("Product type"))
	    	{
				Map<Integer,String> Products = new HashMap<Integer, String>();
				Products = descService.getExistingProductTypes(BrandID);
				json = new Gson().toJson(Products);
				System.out.println(json = new Gson().toJson(Products));
	    	}
	    	
	    	else if(method.equals("Language"))

	    	{
				Map<Integer,String> Languages = new HashMap<Integer, String>();
				Languages = descService.getExistingLanguage(ProductType, BrandID);
				System.out.println(Languages);
				json = new Gson().toJson(Languages);			
	    	}
	    	
	    	else if(method.equals("Brand"))

	    	{	
				Map<Integer,String> Brands = new HashMap<Integer, String>();
				Brands = descService.getExistingBrands();
				System.out.println(Brands);
				json = new Gson().toJson(Brands);			
	    	}
	    	else if(method.equals("Get All"))
	    	{
				Map<Integer, String> dataList = new HashMap<Integer, String>();
	    		dataList = descService.getAllData(BrandID, ProductType, language);
	    		System.out.println(dataList);
				json = new Gson().toJson(dataList);   		
	    		
	    	}
	      
	    	response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");
	        response.getWriter().write(json);
	      
	        
	    }

	}