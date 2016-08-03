package tralistman.model;


public class descriptionModel {

	public String description, features, supplied, save, brand, productType, language, subtitle,subtitleID;
	public int descriptionID, brandID, productID, languageID;
	
	public descriptionModel(String description, String features, String supplied, String save, String brand, String productType, String languge, String subtitle, int descriptionID, int brandID, int productID, int languageID, String subtitleID)
	{
		this.description = description;
		this.features = features;
		this.supplied =supplied;
		this.save = save;
		this.brand = brand;
		this.productType = productType;
		this.language = languge;
		this.subtitle = subtitle;
		this.descriptionID = descriptionID;
		this.brandID = brandID;
		this.productID = productID;
		this .languageID = languageID;
		this.subtitleID = subtitleID;
	}	

		public descriptionModel() {
		// TODO Auto-generated constructor stub
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getFeatures() {
		return features;
	}
	public void setFeatures(String features) {
		this.features = features;
	}
	public String getSupplied() {
		return supplied;
	}
	public void setSupplied(String supplied) {
		this.supplied = supplied;
	}
	public String getSave() {
		return save;
	}
	public void setSave(String save) {
		this.save = save;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getProductType() {
		return productType;
	}
	public void setProductType(String productType) {
		this.productType = productType;
	}
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	public String getSubtitle() {
		return subtitle;
	}
	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
	}
	public int getDescriptionID() {
		return descriptionID;
	}
	public void setDescriptionID(int descriptionID) {
		this.descriptionID = descriptionID;
	}
	public int getBrandID() {
		return brandID;
	}
	public void setBrandID(int brandID) {
		this.brandID = brandID;
	}
	public int getProductID() {
		return productID;
	}
	public void setProductID(int productID) {
		this.productID = productID;
	}
	public int getLanguageID() {
		return languageID;
	}
	public void setLanguageID(int languageID) {
		this.languageID = languageID;
	}
	public String getSubtitleID() {
		return subtitleID;
	}
	public void setSubtitleID(String subtitleID) {
		this.subtitleID = subtitleID;
	}


}
