package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.Rating;

import java.util.List;

public interface RatingRepository {

    void insert(Rating rating);

    void update(Rating rating);

    void delete(Rating rating);

    Rating getById(String id);

    List<Rating> getAll();

    List<Rating> getByRecipeId(String recipeId);

    Rating getByUserAndRecipe(String userId, String recipeId);
}