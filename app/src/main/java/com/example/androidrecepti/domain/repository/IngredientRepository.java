package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.Ingredient;

import java.util.List;

public interface IngredientRepository
        extends CatalogRepository<Ingredient> {

    List<Ingredient> getByCategoryId(String categoryId);

    Ingredient getByBarcode(String barcode);
}