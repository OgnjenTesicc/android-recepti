package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.RecipeIngredient;

import java.util.List;

public interface RecipeIngredientRepository {

    void insert(RecipeIngredient recipeIngredient);

    void update(RecipeIngredient recipeIngredient);

    void delete(RecipeIngredient recipeIngredient);

    RecipeIngredient getById(String id);

    List<RecipeIngredient> getAll();

    List<RecipeIngredient> getByRecipeId(String recipeId);
}