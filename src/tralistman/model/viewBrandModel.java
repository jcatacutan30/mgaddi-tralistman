package tralistman.model;

public class viewBrandModel {
	
	private int Brand_id;
	private String Brand_name, Brand_Label, Template_directory, BrandFPID, Brand_packaging, Brand_max_packaging;
	
	
	public viewBrandModel()
	{}
	
	public viewBrandModel(String Brand_name, String Brand_Label, String Template_directory, String BrandFPID, String Brand_packaging, String Brand_max_packaging, int Brand_id)
	{
		this.Brand_id = Brand_id;
		this.Brand_Label = Brand_Label;
		this.Brand_name = Brand_name;
		this.Template_directory = Template_directory;
		this.BrandFPID = BrandFPID;
		this.Brand_packaging = Brand_packaging;
		this.Brand_max_packaging = Brand_max_packaging;		
	}
	
	public int getBrand_id() {
		return Brand_id;
	}

	public void setBrand_id(int brand_id) {
		Brand_id = brand_id;
	}

	public String getBrand_name() {
		return Brand_name;
	}

	public void setBrand_name(String brand_name) {
		Brand_name = brand_name;
	}

	public String getBrand_Label() {
		return Brand_Label;
	}

	public void setBrand_Label(String brand_Label) {
		Brand_Label = brand_Label;
	}

	public String getTemplate_directory() {
		return Template_directory;
	}

	public void setTemplate_directory(String template_directory) {
		Template_directory = template_directory;
	}

	public String getBrandFPID() {
		return BrandFPID;
	}

	public void setBrandFPID(String brandFPID) {
		BrandFPID = brandFPID;
	}

	public String getBrand_packaging() {
		return Brand_packaging;
	}

	public void setBrand_packaging(String brand_packaging) {
		Brand_packaging = brand_packaging;
	}

	public String getBrand_max_packaging() {
		return Brand_max_packaging;
	}

	public void setBrand_max_packaging(String brand_max_packaging) {
		Brand_max_packaging = brand_max_packaging;
	}

}
