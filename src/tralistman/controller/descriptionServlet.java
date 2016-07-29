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
		String method = request.getParameter("method");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");
		String languageID = request.getParameter("languageID");
		String subtitle = request.getParameter("subtitle");
		String description = request.getParameter("description");
		String features = request.getParameter("features");
		String supplied = request.getParameter("supplied");
		String save = request.getParameter("save");
		
		

	}
}

