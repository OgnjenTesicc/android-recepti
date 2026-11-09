package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RecentlyViewedRecipeDao;
import com.example.androidrecepti.data.local.entity.RecentlyViewedRecipeEntity;
import com.example.androidrecepti.domain.model.RecentlyViewedRecipe;
import com.example.androidrecepti.domain.repository.RecentlyViewedRecipeRepository;
import java.util.ArrayList;
import java.util.List;

public class RecentlyViewedRecipeRepositoryImpl implements RecentlyViewedRecipeRepository {

    private final RecentlyViewedRecipeDao recentlyViewedRecipeDao;

    public RecentlyViewedRecipeRepositoryImpl(RecentlyViewedRecipeDao recentlyViewedRecipeDao) {
        this.recentlyViewedRecipeDao = recentlyViewedRecipeDao;
    }

    @Override
    public void insert(RecentlyViewedRecipe recentlyViewedRecipe) {
        recentlyViewedRecipeDao.insert(convertToEntity(recentlyViewedRecipe));
    }

    @Override
    public void update(RecentlyViewedRecipe recentlyViewedRecipe) {
        recentlyViewedRecipeDao.update(convertToEntity(recentlyViewedRecipe));
    }

    @Override
    public void delete(RecentlyViewedRecipe recentlyViewedRecipe) {
        recentlyViewedRecipeDao.delete(convertToEntity(recentlyViewedRecipe));
    }

    @Override
    public RecentlyViewedRecipe getById(String id) {
        RecentlyViewedRecipeEntity entity = recentlyViewedRecipeDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<RecentlyViewedRecipe> getAll() {
        List<RecentlyViewedRecipeEntity> entities = recentlyViewedRecipeDao.getAll();
        List<RecentlyViewedRecipe> recipes = new ArrayList<>();

        for (RecentlyViewedRecipeEntity entity : entities) {
            recipes.add(convertToModel(entity));
        }

        return recipes;
    }

    @Override
    public List<RecentlyViewedRecipe> getByUserId(String userId) {
        List<RecentlyViewedRecipeEntity> entities =
                recentlyViewedRecipeDao.getByUserId(userId);

        List<RecentlyViewedRecipe> recipes = new ArrayList<>();

        for (RecentlyViewedRecipeEntity entity : entities) {
            recipes.add(convertToModel(entity));
        }

        return recipes;
    }

    private RecentlyViewedRecipeEntity convertToEntity(RecentlyViewedRecipe recipe) {
        RecentlyViewedRecipeEntity entity = new RecentlyViewedRecipeEntity();

        entity.setId(recipe.getId());
        entity.setUserId(recipe.getUserId());
        entity.setRecipeId(recipe.getRecipeId());
        entity.setViewedAt(recipe.getViewedAt());

        return entity;
    }

    private RecentlyViewedRecipe convertToModel(RecentlyViewedRecipeEntity entity) {
        RecentlyViewedRecipe recipe = new RecentlyViewedRecipe();

        recipe.setId(entity.getId());
        recipe.setUserId(entity.getUserId());
        recipe.setRecipeId(entity.getRecipeId());
        recipe.setViewedAt(entity.getViewedAt());

        return recipe;
    }
}