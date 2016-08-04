package tralistman.controller;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;

import tralistman.model.productModel;
import tralistman.model.productService;

public class productServlet extends HttpServlet{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		productService methods = new productService();
		String json = null;
		String method = request.getParameter("method");		
		String product_code = request.getParameter("product_code");
		String product_description = request.getParameter("product_description");
		String product_color_id = request.getParameter("product_color_id");
		String product_strawberry_image = request.getParameter("product_strawberry_image");
		int product_id = 0;
		product_id = methods.getProductID();
		
		if(method.equals("Add Product"))
    	{
			boolean add_product_status = methods.addProduct(product_code, product_description, product_strawberry_image);
			boolean add_product_colors = methods.addProductColor(product_id, product_color_id);
			if((add_product_status) && (add_product_colors))
			{
				json = new Gson().toJson(true);
			}
			else{
				json = new Gson().toJson(false);
			}	    	
    	}	
	    	
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		productService methods = new productService();
		String json = null;
		String method = request.getParameter("method");		
		String product_code = request.getParameter("product_code");

		
		if(method.equals("Check Product Code"))
    	{
			boolean status = methods.checkProductCode(product_code);
	    	json = new Gson().toJson(status);
    	}
		else if(method.equals("Get All Colors"))
    	{
			Map<String,String> colors = methods.getAllBrands();
	    	json = new Gson().toJson(colors);
    	}
		else if(method.equals("Get All Products"))
    	{
			List<productModel> all_products = methods.getAllProducts();
	    	json = new Gson().toJson(all_products);
    	}
	    
	    	
    	response.setContentType("application/json");
	    response.setCharacterEncoding("UTF-8");
        response.getWriter().write(json);
      	        
    }
}
