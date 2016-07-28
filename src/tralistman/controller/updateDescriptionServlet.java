package tralistman.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import tralistman.model.updateDescriptionModel;
import tralistman.model.updateDescriptionService;

public class updateDescriptionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

		public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
		{
			response.setContentType("text/html");
			PrintWriter out = response.getWriter();
			String BrandID = request.getParameter("cboBrands");
			String ProductID = request.getParameter("cboProductTypes");
			String LanguageID = request.getParameter("cboLanguages");
			String Description = request.getParameter("txtDescription");
			String Features = request.getParameter("txtFeatures");
			String Supplied = request.getParameter("txtSupplied");
			String Save = request.getParameter("txtSave");
			String Subtitle = request.getParameter("txtSubtitle");
			updateDescriptionService updDescService = new updateDescriptionService();
			
			System.out.println("Brand: " + BrandID);
			System.out.println("Product type:" + ProductID);
			System.out.println("Language: " + LanguageID);
			System.out.println("Description: " + Description);
			System.out.println("Features:" + Features);
			System.out.println("Supplied: " + Supplied);
			System.out.println("Save: " + Save);
			System.out.println("Subtitle: " + Subtitle);
			
			
			boolean updateStatus = updDescService.decodeTemplateUpdates(BrandID, ProductID, LanguageID, Description, Features, Supplied, Save, Subtitle);
			if (updateStatus) {
				out.println("<html>");
				out.println("<script type=\"text/javascript\">");
				out.println("alert('Done adding Description template content!');");
				out.println("</script>");
				request.getRequestDispatcher("update-description.jsp").include(request, response);	
			}
			
		}
		

		public void doGet(HttpServletRequest request,
	            HttpServletResponse response) throws ServletException, IOException {
			String json = null;
			String method = request.getParameter("data");
	    	String BrandID = request.getParameter("brandID");
	    	String ProductType = request.getParameter("productType");
	    	String language = request.getParameter("languageID");
            String descriptionID = request.getParameter("descriptionID");


	    	System.out.println("Method: " + method);
	    	System.out.println("Language: " + language);
	    	System.out.println("Brand: " + BrandID);
	    	System.out.println("Product Type: " + ProductType);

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
	    		List<updateDescriptionModel> dataList = new ArrayList<updateDescriptionModel>();
	    		dataList = descService.getAllData(BrandID, ProductType, language);
	    		System.out.println(dataList);
				json = new Gson().toJson(dataList);   	    		
	    	}
            else if(method.equals("Update Description"))
            {                
                Map<String, String> description = new HashMap<String, String>();
                description = descService.getDescription(descriptionID);
                System.out.println(description);
                json = new Gson().toJson(description);                   
            }
          

	      
	    	response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");
	        response.getWriter().write(json);
	      	        
	    }

	}