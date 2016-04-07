package classes;

import java.io.IOException;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import connection.User;


public class Login extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	public static String UserType = null;
	
	public void doPost(HttpServletRequest request, HttpServletResponse response)  
			throws ServletException, IOException {  

		response.setContentType("text/html");  
		PrintWriter out = response.getWriter();  		
		int UserID;

		String Username=request.getParameter("username");  
		String Password=request.getParameter("password"); 	
		HttpSession session = request.getSession(false);		

		if(!Password.isEmpty())
		{			
			MessageDigest messageDigest;
			try 
				{
					
					messageDigest = MessageDigest.getInstance("sha-1");
					byte[] passBytes = Password.getBytes();
					messageDigest.reset();
					byte[] digested = messageDigest.digest(passBytes);
					StringBuffer sb = new StringBuffer();
					  for(int i = 0; i < digested.length; i++)
					  {
				            sb.append(Integer.toString((digested[i] & 0xff) + 0x100, 16).substring(1));
				        }
				        Password = sb.toString();							
				} 
			
			catch (NoSuchAlgorithmException e) 
				{
					// TODO Auto-generated catch block
					e.printStackTrace();
				}				
		}
		
		UserID = User.validateUserAccount(Username, Password);
		
		if(UserID !=0)
		{  	
			UserType = User.validateUserType(UserID);
			if(UserType!= null)
				{
				RequestDispatcher rd=request.getRequestDispatcher("Main.jsp");  
				rd.forward(request,response); 
				}
		}
		else{  
			out.print("<p style=\"color:red\">Please check your username or password!</p>");  
			RequestDispatcher rd=request.getRequestDispatcher("index.jsp");  
			rd.include(request,response);  
		} 
		
		if(session!=null)
		{
			session.setAttribute("Username", Username);
			session.setAttribute("UserType", UserType);
		}

		out.close();  
	}  


}
