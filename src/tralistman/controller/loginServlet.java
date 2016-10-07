package tralistman.controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import tralistman.model.loginModel;
import tralistman.model.loginService;

public class loginServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String username = request.getParameter("txt-username");
		String password = request.getParameter("txt-password");
		response.setContentType("text/html");
		response.setHeader("Cache-Control", "private, no-store, no-cache, must-revalidate");
		response.addHeader("Pragma", "no-cache"); 
		response.addDateHeader ("Expires", 0);
        response.setHeader("Access-Control-Allow-Methods", "POST");
        response.setHeader("Access-Control-Allow-Headers", "Content-Type");
        response.setHeader("Access-Control-Max-Age", "86400");
 
		loginService methods = new loginService();  
		password = methods.decodePassword(password);
		
		int userID = methods.validateUser(username, password);
		System.out.print(userID);
		if(userID != 0)
		{
			loginModel model = new loginModel();
			model.setUsername(username);
			model.setPassword(password);
			model.setUserid(userID);
			request.getSession().setAttribute("model", model);
			Cookie loginCookie = new Cookie("username",username);
			loginCookie.setMaxAge(30*60);
			response.addCookie(loginCookie);
			request.getRequestDispatcher("home-page.jsp").include(request, response);

            /*request.getRequestDispatcher("home-page.jsp").forward(request, response);*/

            /*response.sendRedirect("home-page.jsp");*/
	}
		else{
			out.println("<script type=\"text/javascript\">");
			out.println("alert('Username or password incorrect.');");
			out.println("location='index.jsp';");
			out.println("</script>");
		}
		

	}

}