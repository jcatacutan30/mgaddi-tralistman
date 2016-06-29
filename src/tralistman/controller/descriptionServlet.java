package tralistman.controller;

import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tralistman.model.descriptionModel;
import tralistman.model.descriptionService;;

public class descriptionServlet extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.setContentType("text/html");
		descriptionService descService = new descriptionService();
		Map<Integer, String> brands = new TreeMap<Integer, String>();
		Map<Integer, String> productType = new TreeMap<Integer, String>();
		Map<Integer, String> language = new TreeMap<Integer, String>();
		brands = descService.getBrands();
		productType = descService.getProductTypes();
		language = descService.getLanguage();

		System.out.println(brands);

		System.out.println(productType); 

		System.out.println(productType);
		System.out.println(language);
		descriptionModel data = new descriptionModel();
		request.getSession().removeAttribute("data");
		data.setBrands(brands);
		data.setProductType(productType);
		data.setLanguage(language);
		request.getSession().setAttribute("data", data);
		request.getRequestDispatcher("create-description.jsp").forward(request, response);

	}
}

