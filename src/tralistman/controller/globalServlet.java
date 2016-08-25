package tralistman.controller;
import java.io.IOException;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import tralistman.model.globalService;

public class globalServlet  extends HttpServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String json = null;
		globalService methods = new globalService();
		String method = request.getParameter("method");
		String brandID = request.getParameter("brandID");
		String productID = request.getParameter("productID");

    	if(method.equals("get-all-brands"))
    	{
    		Map<Integer, String> brands = methods.getAllBrands();
			json = new Gson().toJson(brands);
    	} else if(method.equals("get-all-products"))
    	{
    		Map<Integer, String> products = methods.getAllProducts( brandID);
			json = new Gson().toJson(products);
    	} else if(method.equals("get-all-languages"))
    	{
    		Map<Integer, String> languages = methods.getAllLanguages(brandID, productID);
			json = new Gson().toJson(languages);
    	} 
      
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
}
