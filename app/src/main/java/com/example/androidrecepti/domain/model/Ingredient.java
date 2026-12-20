package com.example.androidrecepti.domain.model;

public class Ingredient {
    private String id;
    private String name;
    private String categoryId;
    private String defaultUnit;
    private IngredientType type;
    private String barcode;

    private String brand;

    private boolean quantityOptional;

    public Ingredient() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(String categoryId) {
        this.categoryId = categoryId;
    }

    public String getDefaultUnit() {
        return defaultUnit;
    }

    public void setDefaultUnit(String defaultUnit) {
        this.defaultUnit = defaultUnit;
    }

    public IngredientType getType() {
        return type;
    }

    public void setType(IngredientType type) {
        this.type = type;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getBrand(){
        return brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public boolean isQuantityOptional() {
        return quantityOptional;
    }

    public void setQuantityOptional(boolean quantityOptional) {
        this.quantityOptional = quantityOptional;
    }
}
