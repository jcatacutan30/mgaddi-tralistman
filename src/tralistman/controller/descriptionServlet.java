package tralistman.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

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
			boolean updateStatus = methods.updateDescription(descriptionID, brandID, productID, languageID, subtitle, description, features, supplied, save);			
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
		descriptionService methods = new descriptionService();
    	if(method.equals("Check Description"))
    	{
    		boolean status = methods.checkDescription(brandID, productID, languageID,descriptionID);
			json = new Gson().toJson(status);
			System.out.println(json = new Gson().toJson(status));
    	}
    	
      
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	
}

