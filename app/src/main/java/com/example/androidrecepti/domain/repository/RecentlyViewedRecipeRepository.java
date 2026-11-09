package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.RecentlyViewedRecipe;
import java.util.List;

public interface RecentlyViewedRecipeRepository {

    void insert(RecentlyViewedRecipe recentlyViewedRecipe);

    void update(RecentlyViewedRecipe recentlyViewedRecipe);

    void delete(RecentlyViewedRecipe recentlyViewedRecipe);

    RecentlyViewedRecipe getById(String id);

    List<RecentlyViewedRecipe> getAll();

    List<RecentlyViewedRecipe> getByUserId(String userId);
}