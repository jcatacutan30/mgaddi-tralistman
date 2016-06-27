package tralistman.model;

import java.util.Map;

public class createDescriptionModel {

    private String subtitle, description, features, supplied, save;
    Map<Integer, String> brands, productType, language = null;

    public createDescriptionModel() {

    }

    public createDescriptionModel(Map<Integer, String> brands, Map<Integer, String> productType, Map<Integer, String> language,
            String subtitle, String description, String features, String supplied, String save) {
        this.brands = brands;
        this.productType = productType;
        this.language = language;
        this.subtitle = subtitle;
        this.description = description;
        this.features = features;
        this.supplied = supplied;
        this.save = save;
    }

    public Map<Integer, String> getBrands() {
        return brands;
    }

    public void setBrands(Map<Integer, String> brands) {
        this.brands = brands;
    }

    public Map<Integer, String> getProductType() {
        return productType;
    }

    public void setProductType(Map<Integer, String> productType) {
        this.productType = productType;
    }

    public Map<Integer, String> getLanguage() {
        return language;
    }

    public void setLanguage(Map<Integer, String> language) {
        this.language = language;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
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

    public String getSuppliec() {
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

}
