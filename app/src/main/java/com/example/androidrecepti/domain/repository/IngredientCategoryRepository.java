package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.IngredientCategory;
import java.util.List;

public interface IngredientCategoryRepository {

    void insert(IngredientCategory ingredientCategory);

    void update(IngredientCategory ingredientCategory);

    void delete(IngredientCategory ingredientCategory);

    IngredientCategory getById(String id);

    List<IngredientCategory> getAll();
}