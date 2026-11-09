package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RecentlyCookedRecipeDao;
import com.example.androidrecepti.data.local.entity.RecentlyCookedRecipeEntity;
import com.example.androidrecepti.domain.model.RecentlyCookedRecipe;
import com.example.androidrecepti.domain.repository.RecentlyCookedRecipeRepository;
import java.util.ArrayList;
import java.util.List;

public class RecentlyCookedRecipeRepositoryImpl implements RecentlyCookedRecipeRepository {

    private final RecentlyCookedRecipeDao recentlyCookedRecipeDao;

    public RecentlyCookedRecipeRepositoryImpl(RecentlyCookedRecipeDao recentlyCookedRecipeDao) {
        this.recentlyCookedRecipeDao = recentlyCookedRecipeDao;
    }

    @Override
    public void insert(RecentlyCookedRecipe recentlyCookedRecipe) {
        recentlyCookedRecipeDao.insert(convertToEntity(recentlyCookedRecipe));
    }

    @Override
    public void update(RecentlyCookedRecipe recentlyCookedRecipe) {
        recentlyCookedRecipeDao.update(convertToEntity(recentlyCookedRecipe));
    }

    @Override
    public void delete(RecentlyCookedRecipe recentlyCookedRecipe) {
        recentlyCookedRecipeDao.delete(convertToEntity(recentlyCookedRecipe));
    }

    @Override
    public RecentlyCookedRecipe getById(String id) {
        RecentlyCookedRecipeEntity entity = recentlyCookedRecipeDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<RecentlyCookedRecipe> getAll() {
        List<RecentlyCookedRecipeEntity> entities = recentlyCookedRecipeDao.getAll();
        List<RecentlyCookedRecipe> recipes = new ArrayList<>();

        for (RecentlyCookedRecipeEntity entity : entities) {
            recipes.add(convertToModel(entity));
        }

        return recipes;
    }

    @Override
    public List<RecentlyCookedRecipe> getByUserId(String userId) {
        List<RecentlyCookedRecipeEntity> entities =
                recentlyCookedRecipeDao.getByUserId(userId);

        List<RecentlyCookedRecipe> recipes = new ArrayList<>();

        for (RecentlyCookedRecipeEntity entity : entities) {
            recipes.add(convertToModel(entity));
        }

        return recipes;
    }

    private RecentlyCookedRecipeEntity convertToEntity(RecentlyCookedRecipe recipe) {
        RecentlyCookedRecipeEntity entity = new RecentlyCookedRecipeEntity();

        entity.setId(recipe.getId());
        entity.setUserId(recipe.getUserId());
        entity.setRecipeId(recipe.getRecipeId());
        entity.setStartedAt(recipe.getStartedAt());

        return entity;
    }

    private RecentlyCookedRecipe convertToModel(RecentlyCookedRecipeEntity entity) {
        RecentlyCookedRecipe recipe = new RecentlyCookedRecipe();

        recipe.setId(entity.getId());
        recipe.setUserId(entity.getUserId());
        recipe.setRecipeId(entity.getRecipeId());
        recipe.setStartedAt(entity.getStartedAt());

        return recipe;
    }
}