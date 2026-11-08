package com.example.androidrecepti.domain.model;

public class IngredientAllergen {

    private String id;
    private String ingredientId;
    private String allergenId;

    public IngredientAllergen(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(String ingredientId) {
        this.ingredientId = ingredientId;
    }

    public String getAllergenId() {
        return allergenId;
    }

    public void setAllergenId(String allergenId) {
        this.allergenId = allergenId;
    }
}
