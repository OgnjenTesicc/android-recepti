package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.IngredientAllergen;

import java.util.List;

public interface IngredientAllergenRepository
        extends CatalogRepository<IngredientAllergen> {

    List<IngredientAllergen> getByIngredientId(String ingredientId);

    List<IngredientAllergen> getByAllergenId(String allergenId);
}