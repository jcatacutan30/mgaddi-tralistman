package tralistman.model;


public class brandModel {
	
	public String brandName, brandLabel, templateDirectory ;
	public int brandID, brandFPID, hasPackaging, hasMaxSizePackaging,isCustom, enOnly;

	public int getBrandID() {
		return brandID;
	}

	public void setBrandID(int brandID) {
		this.brandID = brandID;
	}

	public String getBrandName() {
		return brandName;
	}

	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}

	public String getBrandLabel() {
		return brandLabel;
	}

	public void setBrandLabel(String brandLabel) {
		this.brandLabel = brandLabel;
	}

	public String getTemplateDirectory() {
		return templateDirectory;
	}

	public void setTemplateDirectory(String templateDirectory) {
		this.templateDirectory = templateDirectory;
	}

	public int getBrandFPID() {
		return brandFPID;
	}

	public void setBrandFPID(int brandFPID) {
		this.brandFPID = brandFPID;
	}

	public int getHasPackaging() {
		return hasPackaging;
	}

	public void setHasPackaging(int hasPackaging) {
		this.hasPackaging = hasPackaging;
	}

	public int getHasMaxSizePackaging() {
		return hasMaxSizePackaging;
	}

	public void setHasMaxSizePackaging(int hasMaxSizePackaging) {
		this.hasMaxSizePackaging = hasMaxSizePackaging;
	}

	public int getIsCustom() {
		return isCustom;
	}

	public void setIsCustom(int isCustom) {
		this.isCustom = isCustom;
	}

	public int getEnOnly() {
		return enOnly;
	}

	public void setEnOnly(int enOnly) {
		this.enOnly = enOnly;
	}

	
}
