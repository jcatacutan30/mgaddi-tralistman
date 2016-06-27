package Tralistman.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import Tralistman.model.createDescriptionService;

public class createDescriptionServlet  extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
		createDescriptionServlet addDescService = new createDescriptionServlet();
		System.out.println(BrandID);
		System.out.println(ProductID);
		System.out.println(LanguageID);
		System.out.println(Description);
		System.out.println(Features);
		System.out.println(Supplied);
		System.out.println(Save);
		System.out.println(Subtitle);
		boolean desc = addDescService.checkDescription(BrandID, ProductID, LanguageID);
		if (desc) {
			response.setContentType("text/html");
			out.println("<html>");
			out.println("<script type=\"text/javascript\">");
			out.println("alert('Description template already exists in the database!');");
			out.println("</script>");
			request.getRequestDispatcher("add-description.jsp").include(request, response);
		}
		else
		{			
			boolean addDesc = addDescService.formatDescription(BrandID, ProductID, LanguageID, Description, Features, Supplied, Save, Subtitle);
			if(addDesc)
			{
				out.println("<html>");
				out.println("<script type=\"text/javascript\">");
				out.println("alert('Done adding Description template content!');");
				out.println("</script>");
				request.getRequestDispatcher("add-description.jsp").include(request, response);				
			}
			
			
		}

	}

	private boolean formatDescription(String brandID, String productID, String languageID, String description,
			String features, String supplied, String save, String subtitle) {
		// TODO Auto-generated method stub
		return false;
	}

	private boolean checkDescription(String brandID, String productID, String languageID) {
		// TODO Auto-generated method stub
		return false;
	}
}