package tralistman.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import tralistman.model.descriptionModel;

public class descriptionServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		boolean DescriptionStatus = false;
		descriptionService methods = new descriptionService();
		String method = request.getParameter("method");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");
		String languageID = request.getParameter("languageID");
		String subtitle = request.getParameter("subtitle");
		String description = request.getParameter("description");
		String features = request.getParameter("features");
		String supplied = request.getParameter("supplied");
		String save = request.getParameter("save");
		String descriptionID = request.getParameter("descriptionID");
		String last_features = features.substring(features.length() - 1);
		if (last_features.equals(";")){
			features = features.substring(0, features.length() - 1);
		}
		if (method.equals("add-new-description")){
			boolean addDescriptionStatus = methods.addDescription(brandID, productID, languageID, subtitle, description, features, supplied, save);
			if (addDescriptionStatus){
				DescriptionStatus = true;
			}
			/*boolean addSubtitleStatus = methods.addSubtitle(method, brandID, productID, languageID, subtitle);
			if((addDescriptionStatus) && (addSubtitleStatus)){
				DescriptionStatus = true;
			}   */    
		} else if (method.equals("update-new-description")){
			boolean subtitleStatus = false;
			boolean updateDescriptionStatus = methods.updateDescription(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save);
			boolean checkSubtitleStatus = methods.checkSubtitle(brandID, productID, languageID);
			if(checkSubtitleStatus){
				subtitleStatus = methods.updateSubtitle(brandID, productID, languageID, subtitle);
			}
			else{
				subtitleStatus = methods.addSubtitle(method, brandID, productID, languageID, subtitle);
			}
			
			if((updateDescriptionStatus) && (subtitleStatus)){
				DescriptionStatus = true;
			}
		}
		json = new Gson().toJson(DescriptionStatus); 
		response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);

	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String json = null;
		descriptionService methods = new descriptionService();
		String method = request.getParameter("method");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");
		String languageID = request.getParameter("languageID");
		String descriptionID = request.getParameter("descriptionID");
		String subtitleID = request.getParameter("subtitleID");


    	if (method.equals("get-description-brands")) {
    		Map<Integer, String> brands = methods.getDescriptionBrands();
			json = new Gson().toJson(brands);
			
    	} else if (method.equals("get-description-products")) {
    		Map<Integer, String> products = methods.getDescriptionProducts(brandID);
			json = new Gson().toJson(products);
			
    	} else if(method.equals("get-description-languages")) {
    		Map<Integer, String> languages = methods.getDescriptionLanguages(brandID, productID);
			json = new Gson().toJson(languages);
			
    	} else if ((method.equals("display-description-filter")) || (method.equals("description-filter-by-language")))
    	{
    		List<descriptionModel> filterDesriptionValues = new ArrayList<descriptionModel>();
    		filterDesriptionValues = methods.filterDescription(method, brandID, productID, languageID, descriptionID, subtitleID);
    		json = new Gson().toJson(filterDesriptionValues);
    	} else if (method.equals("update-description-validation")){
    		boolean status = methods.checkDescription(method, brandID, productID, languageID, descriptionID);
    		json = new Gson().toJson(status);
    	}
    	else if (method.equals("get-description-format")){
    		Map<String, String> descriptionFormat = methods.getDescriptionFormat(productID,languageID);
    		json = new Gson().toJson(descriptionFormat);
    	}
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	
}

