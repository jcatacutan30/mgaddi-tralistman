package tralistman.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tralistman.model.loginModel;
import tralistman.model.loginService;

public class loginServlet extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * 
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException
	{        
		String username = request.getParameter("txt-username");
		String password = request.getParameter("txt-password");
		response.setContentType("text/html");
		response.setHeader("Cache-Control", "private, no-store, no-cache, must-revalidate");
		response.addHeader("Pragma", "no-cache"); 
		response.addDateHeader ("Expires", 0);
        response.setHeader("Access-Control-Allow-Methods", "POST");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setHeader("Access-Control-Max-Age", "86400");

		
		loginService loginValidation = new loginService();
        password = loginValidation.decodePassword(password);
		int userid = loginValidation.validateUserAccount(username, password);
		
		if(userid != 0)
		{
			String usertype = loginValidation.getUserType(userid);			
			loginModel data = new loginModel();
			data.setPassword(password);
			data.setUsername(username);
			data.setUserid(userid);
			data.setUsertype(usertype);	
			request.getSession().setAttribute("data", data);
            //request.getRequestDispatcher("home-page.jsp").forward(request, response);
            response.sendRedirect("home-page.jsp");
          
		}
		
	}

}
