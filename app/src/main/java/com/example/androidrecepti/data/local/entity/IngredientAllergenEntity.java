package com.example.androidrecepti.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "ingredient_allergens")
public class IngredientAllergenEntity {

    @PrimaryKey
    @NonNull
    private String id;

    @NonNull
    private String ingredientId;

    @NonNull
    private String allergenId;

    public IngredientAllergenEntity() {
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getIngredientId() {
        return ingredientId;
    }

    public void setIngredientId(@NonNull String ingredientId) {
        this.ingredientId = ingredientId;
    }

    @NonNull
    public String getAllergenId() {
        return allergenId;
    }

    public void setAllergenId(@NonNull String allergenId) {
        this.allergenId = allergenId;
    }
}