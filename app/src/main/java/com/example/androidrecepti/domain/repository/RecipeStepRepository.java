package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.RecipeStep;

import java.util.List;

public interface RecipeStepRepository {

    void insert(RecipeStep recipeStep);

    void update(RecipeStep recipeStep);

    void delete(RecipeStep recipeStep);

    RecipeStep getById(String id);

    List<RecipeStep> getAll();

    List<RecipeStep> getByRecipeId(String recipeId);
}