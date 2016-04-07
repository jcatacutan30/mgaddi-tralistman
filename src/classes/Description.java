package classes;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import connection.User;
import java.util.List;

public class Description extends HttpServlet{
	private static final long serialVersionUID = 1L;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)  
			throws ServletException, IOException {  
		

		response.setContentType("text/html");  
		PrintWriter out = response.getWriter();  

		String BrandID =request.getParameter("cboBrands"); 
		String ProductID =request.getParameter("cboProducts"); 
		String LanguageID =request.getParameter("cboLanguages");  
		String Description =request.getParameter("txtDescription");  
		String Features =request.getParameter("txtFeatures");  
		String Supplied =request.getParameter("txtSupplied");  
		String Save =request.getParameter("txtSave");  

		HttpSession session = request.getSession(false);
		
		if(BrandID.equals("-"))
		{			
			
		}
	
	}
	

}
