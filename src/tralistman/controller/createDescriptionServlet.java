package tralistman.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import tralistman.model.createDescriptionService;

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
		createDescriptionService addDescService = new createDescriptionService();
		
		System.out.println("BrandID: " + BrandID);
		System.out.println("ProductID: " + ProductID);
		System.out.println("LanguageID: " + LanguageID);
		System.out.println("Description: " + Description);
		System.out.println("Features: " + Features);
		System.out.println("Supplied: " + Supplied);
		System.out.println("Save: " + Save);
		System.out.println("Subtitle: " + Subtitle);
		
		boolean desc = addDescService.checkDescription(BrandID, ProductID, LanguageID);
		if (desc) {
			response.setContentType("text/html");
			out.println("<html>");
			out.println("<script type=\"text/javascript\">");
			out.println("alert('Description template already exists in the database!');");
			out.println("</script>");
			response.sendRedirect("add-description.jsp");
			//request.getRequestDispatcher("create-description.jsp").include(request, response);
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
				response.setCharacterEncoding("utf-8");
				request.getRequestDispatcher("create-description.jsp").include(request, response);				
			}
			
			
		}

	}
}