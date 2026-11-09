package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.RecentlyCookedRecipe;
import java.util.List;

public interface RecentlyCookedRecipeRepository {

    void insert(RecentlyCookedRecipe recentlyCookedRecipe);

    void update(RecentlyCookedRecipe recentlyCookedRecipe);

    void delete(RecentlyCookedRecipe recentlyCookedRecipe);

    RecentlyCookedRecipe getById(String id);

    List<RecentlyCookedRecipe> getAll();

    List<RecentlyCookedRecipe> getByUserId(String userId);
}