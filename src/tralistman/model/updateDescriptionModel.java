package tralistman.model;


public class updateDescriptionModel {

	public String Description, Features, Supplied, Save, BrandLabel, ProductCode, Language, Subtitle;
	public int DescriptionID;

	
	public updateDescriptionModel(String Description, String Features, String Supplied, String Save, String BrandLabel, String ProductCode, String Language, String Subtitle, int DescriptionID)
	{
		this.Description = Description;
		this.Features = Features;
		this.Supplied = Supplied;
		this.Save = Save;
		this.BrandLabel = BrandLabel;
		this.ProductCode = ProductCode;
		this.Language = Language;
		this.Subtitle = Subtitle;
		this.DescriptionID = DescriptionID;
	}	

		public updateDescriptionModel() {
		// TODO Auto-generated constructor stub
	}

		
		public void setDescription(String description) {
			Description = description;
		}
	
		public String getFeatures() {
			return Features;
		}
	
		public void setFeatures(String features) {
			Features = features;
		}
	
		public String getSupplied() {
			return Supplied;
		}
	
		public void setSupplied(String supplied) {
			Supplied = supplied;
		}
	
		public String getSave() {
			return Save;
		}
	
		public void setSave(String save) {
			Save = save;
		}
		
		public String getBrandLabel() {
			return BrandLabel;
		}
	
		public void setBrandLabel(String brandLabel) {
			BrandLabel = brandLabel;
		}
		
		public String getProductCode() {
			return ProductCode;
		}
	
		public void setProductCode(String productCode) {
			ProductCode = productCode;
		}

		public String getLanguage() {
			return Language;
		}
	
		public void setLanguage(String language) 
		{
			Language = language;
		}
		
		public String getSubtitle() {
			return Subtitle;
		}
	
		public void setSubtitle(String subtitle) 
		{
			Subtitle = subtitle;
		}
		
		public int getDescriptionID() {
			return DescriptionID;
		}
	
		public void setDescriptionID(int descriptionID) {
			DescriptionID = descriptionID;
		}
	
	
}
