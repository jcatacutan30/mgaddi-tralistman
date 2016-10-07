package tralistman.controller;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import tralistman.model.brandTitleModel;

public class brandTitleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;

		
		/*if (method.equals("add-new-brand")) {
			boolean addBrandStatus = methods.addNewBrand(brandName, brandLabel, brandDirectory, brandFPID, hasPackaging, hasMaxSizePackaging, isCustom, enOnly, dateAdded);
			json = new Gson().toJson(addBrandStatus);
		}*/
			
	    	response.setContentType("application/json");
		    response.setCharacterEncoding("UTF-8");
	        response.getWriter().write(json);
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		readTemplate csvReader = new readTemplate();
		brandTitleService methods = new brandTitleService();
		String method = request.getParameter("method");	
		String keyword = request.getParameter("keyword");
		String filter = request.getParameter("filter");
		
		if (method.equals("read-brandTitles")){														
			List<brandTitleModel> model = csvReader.brandTitlesReader();
			json = new Gson().toJson(model);
		} else if (method.equals("filter-brandTitles")){														
			List<brandTitleModel> brandTitles = methods.filterBrandTitle(keyword, filter);
			json = new Gson().toJson(brandTitles);
		}
		
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
	

}
