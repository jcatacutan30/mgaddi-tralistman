package classes;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import connection.User;
import java.util.List;

public class Description {
	public void doPost(HttpServletRequest request, HttpServletResponse response)  
			throws ServletException, IOException {  
		HttpSession session = request.getSession(false);		

		List<String> brandlist = User.getBrands();
		if(!brandlist.isEmpty())
		{
			RequestDispatcher rd=request.getRequestDispatcher("AddDescription.jsp");  
			rd.forward(request,response); 
		}
		
		if(session!=null)
		{
			session.setAttribute("brandlist", brandlist);
		}
		
		
	}
	

}
