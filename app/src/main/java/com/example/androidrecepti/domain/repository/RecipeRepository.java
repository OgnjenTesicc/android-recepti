package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Recipe;
import java.util.List;

public interface RecipeRepository {

    void insert(Recipe recipe);

    void update(Recipe recipe);

    void delete(Recipe recipe);

    Recipe getById(String id);

    List<Recipe> getAll();

    List<Recipe> getByAuthorId(String authorId);
}