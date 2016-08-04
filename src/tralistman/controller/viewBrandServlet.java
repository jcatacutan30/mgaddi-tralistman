package tralistman.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;

import tralistman.model.viewBrandModel;
import tralistman.model.viewBrandService;



public class viewBrandServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	}

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String json = null;
		String method = request.getParameter("data");
		String brandID = request.getParameter("brandID");
		viewBrandService methods = new viewBrandService();
		if(method.equals("Get All"))
    	{		
			List<viewBrandModel> data = new ArrayList<viewBrandModel>();
			data = methods.getAllBrands(brandID);
			json = new Gson().toJson(data);
			System.out.println(json = new Gson().toJson(data));

			
    	}
      
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);

	}

}
