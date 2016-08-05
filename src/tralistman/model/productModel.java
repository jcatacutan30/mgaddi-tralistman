package tralistman.model;

public class productModel {
	public String product_colorID, 	productID, product_code, product_description, colorID, color_code, color_description, has_strawberry_image;
	
	public productModel(String product_colorID, String productID, String product_code, String product_description, String colorID, String color_code, String color_description,String has_strawberry_image)
	{
		this.product_colorID = product_colorID;
		this.productID = productID;
		this.product_code =product_code;
		this.product_description = product_description;
		this.colorID = colorID;
		this.color_code = color_code;
		this.color_description = color_description;
		this.has_strawberry_image = has_strawberry_image;
	}	

		public productModel() {
		// TODO Auto-generated constructor stub
	}
	
	public String getProduct_colorID() {
		return product_colorID;
	}

	public void setProduct_colorID(String product_colorID) {
		this.product_colorID = product_colorID;
	}

	public String getProductID() {
		return productID;
	}

	public void setProductID(String productID) {
		this.productID = productID;
	}

	public String getProduct_code() {
		return product_code;
	}

	public void setProduct_code(String product_code) {
		this.product_code = product_code;
	}

	public String getProduct_description() {
		return product_description;
	}

	public void setProduct_description(String product_description) {
		this.product_description = product_description;
	}

	public String getColorID() {
		return colorID;
	}

	public void setColorID(String colorID) {
		this.colorID = colorID;
	}

	public String getColor_code() {
		return color_code;
	}

	public void setColor_code(String color_code) {
		this.color_code = color_code;
	}

	public String getColor_description() {
		return color_description;
	}

	public void setColor_description(String color_description) {
		this.color_description = color_description;
	}

	public void setHas_Strawberry(String has_strawberry_image) {
		this.has_strawberry_image = has_strawberry_image;
		
	}


}
