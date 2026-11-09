package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Favorite;
import java.util.List;

public interface FavoriteRepository {

    void insert(Favorite favorite);

    void delete(Favorite favorite);

    Favorite getById(String id);

    List<Favorite> getAll();

    List<Favorite> getByUserId(String userId);

    Favorite getByUserAndRecipe(String userId, String recipeId);
}