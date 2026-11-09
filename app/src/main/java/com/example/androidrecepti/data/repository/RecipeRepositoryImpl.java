package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RecipeDao;
import com.example.androidrecepti.data.local.entity.RecipeEntity;
import com.example.androidrecepti.domain.model.Recipe;
import com.example.androidrecepti.domain.repository.RecipeRepository;
import java.util.ArrayList;
import java.util.List;
import com.example.androidrecepti.data.local.database.Converters;

public class RecipeRepositoryImpl implements RecipeRepository {

    private final RecipeDao recipeDao;

    public RecipeRepositoryImpl(RecipeDao recipeDao) {
        this.recipeDao = recipeDao;
    }

    @Override
    public void insert(Recipe recipe) {
        RecipeEntity recipeEntity = convertToEntity(recipe);
        recipeDao.insert(recipeEntity);
    }

    @Override
    public void update(Recipe recipe) {
        RecipeEntity recipeEntity = convertToEntity(recipe);
        recipeDao.update(recipeEntity);
    }

    @Override
    public void delete(Recipe recipe) {
        RecipeEntity recipeEntity = convertToEntity(recipe);
        recipeDao.delete(recipeEntity);
    }

    @Override
    public Recipe getById(String id) {
        RecipeEntity recipeEntity = recipeDao.getById(id);

        if (recipeEntity == null) {
            return null;
        }

        return convertToModel(recipeEntity);
    }

    @Override
    public List<Recipe> getAll() {
        List<RecipeEntity> recipeEntities = recipeDao.getAll();
        List<Recipe> recipes = new ArrayList<>();

        for (RecipeEntity recipeEntity : recipeEntities) {
            recipes.add(convertToModel(recipeEntity));
        }

        return recipes;
    }

    @Override
    public List<Recipe> getByAuthorId(String authorId) {
        List<RecipeEntity> recipeEntities = recipeDao.getByAuthorId(authorId);
        List<Recipe> recipes = new ArrayList<>();

        for (RecipeEntity recipeEntity : recipeEntities) {
            recipes.add(convertToModel(recipeEntity));
        }

        return recipes;
    }

    private RecipeEntity convertToEntity(Recipe recipe) {
        RecipeEntity entity = new RecipeEntity();

        entity.setId(recipe.getId());
        entity.setName(recipe.getName());
        entity.setAuthorId(recipe.getAuthorId());
        entity.setAuthorRegionAtCreation(recipe.getAuthorRegionAtCreation());
        entity.setMealTypeId(recipe.getMealTypeId());
        entity.setDishTypeId(recipe.getDishTypeId());
        entity.setDietTypeId(recipe.getDietTypeId());
        entity.setServings(recipe.getServings());
        entity.setTotalPreparationTimeMinutes(recipe.getTotalPreparationTimeMinutes());
        entity.setMainImageUrl(recipe.getMainImageUrl());
        entity.setStory(recipe.getStory());
        entity.setOriginCountry(recipe.getOriginCountry());
        entity.setOriginRegion(recipe.getOriginRegion());
        entity.setOriginCity(recipe.getOriginCity());
        entity.setOriginalRecipeId(recipe.getOriginalRecipeId());
        entity.setModificationExplanation(recipe.getModificationExplanation());
        entity.setVideoUrl(recipe.getVideoUrl());
        entity.setCreatedAt(recipe.getCreatedAt());
        entity.setUpdatedAt(recipe.getUpdatedAt());
        entity.setImageUrls(Converters.fromStringList(recipe.getImageUrls()));

        return entity;
    }

    private Recipe convertToModel(RecipeEntity entity) {
        Recipe recipe = new Recipe();

        recipe.setId(entity.getId());
        recipe.setName(entity.getName());
        recipe.setAuthorId(entity.getAuthorId());
        recipe.setAuthorRegionAtCreation(entity.getAuthorRegionAtCreation());
        recipe.setMealTypeId(entity.getMealTypeId());
        recipe.setDishTypeId(entity.getDishTypeId());
        recipe.setDietTypeId(entity.getDietTypeId());
        recipe.setServings(entity.getServings());
        recipe.setTotalPreparationTimeMinutes(entity.getTotalPreparationTimeMinutes());
        recipe.setMainImageUrl(entity.getMainImageUrl());
        recipe.setStory(entity.getStory());
        recipe.setOriginCountry(entity.getOriginCountry());
        recipe.setOriginRegion(entity.getOriginRegion());
        recipe.setOriginCity(entity.getOriginCity());
        recipe.setOriginalRecipeId(entity.getOriginalRecipeId());
        recipe.setModificationExplanation(entity.getModificationExplanation());
        recipe.setVideoUrl(entity.getVideoUrl());
        recipe.setCreatedAt(entity.getCreatedAt());
        recipe.setUpdatedAt(entity.getUpdatedAt());
        recipe.setImageUrls(Converters.toStringList(entity.getImageUrls()));

        return recipe;
    }
}