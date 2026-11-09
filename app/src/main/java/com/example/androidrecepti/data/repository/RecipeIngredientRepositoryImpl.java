package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RecipeIngredientDao;
import com.example.androidrecepti.data.local.entity.RecipeIngredientEntity;
import com.example.androidrecepti.domain.model.RecipeIngredient;
import com.example.androidrecepti.domain.repository.RecipeIngredientRepository;
import java.util.ArrayList;
import java.util.List;

public class RecipeIngredientRepositoryImpl implements RecipeIngredientRepository {

    private final RecipeIngredientDao recipeIngredientDao;

    public RecipeIngredientRepositoryImpl(RecipeIngredientDao recipeIngredientDao) {
        this.recipeIngredientDao = recipeIngredientDao;
    }

    @Override
    public void insert(RecipeIngredient recipeIngredient) {
        recipeIngredientDao.insert(convertToEntity(recipeIngredient));
    }

    @Override
    public void update(RecipeIngredient recipeIngredient) {
        recipeIngredientDao.update(convertToEntity(recipeIngredient));
    }

    @Override
    public void delete(RecipeIngredient recipeIngredient) {
        recipeIngredientDao.delete(convertToEntity(recipeIngredient));
    }

    @Override
    public RecipeIngredient getById(String id) {
        RecipeIngredientEntity entity = recipeIngredientDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<RecipeIngredient> getAll() {
        List<RecipeIngredientEntity> entities = recipeIngredientDao.getAll();
        List<RecipeIngredient> recipeIngredients = new ArrayList<>();

        for (RecipeIngredientEntity entity : entities) {
            recipeIngredients.add(convertToModel(entity));
        }

        return recipeIngredients;
    }

    @Override
    public List<RecipeIngredient> getByRecipeId(String recipeId) {
        List<RecipeIngredientEntity> entities =
                recipeIngredientDao.getByRecipeId(recipeId);

        List<RecipeIngredient> recipeIngredients = new ArrayList<>();

        for (RecipeIngredientEntity entity : entities) {
            recipeIngredients.add(convertToModel(entity));
        }

        return recipeIngredients;
    }

    private RecipeIngredientEntity convertToEntity(RecipeIngredient recipeIngredient) {
        RecipeIngredientEntity entity = new RecipeIngredientEntity();

        entity.setId(recipeIngredient.getId());
        entity.setRecipeId(recipeIngredient.getRecipeId());
        entity.setIngredientId(recipeIngredient.getIngredientId());
        entity.setQuantity(recipeIngredient.getQuantity());
        entity.setUnit(recipeIngredient.getUnit());
        entity.setQuantityDescription(recipeIngredient.getQuantityDescription());

        return entity;
    }

    private RecipeIngredient convertToModel(RecipeIngredientEntity entity) {
        RecipeIngredient recipeIngredient = new RecipeIngredient();

        recipeIngredient.setId(entity.getId());
        recipeIngredient.setRecipeId(entity.getRecipeId());
        recipeIngredient.setIngredientId(entity.getIngredientId());
        recipeIngredient.setQuantity(entity.getQuantity());
        recipeIngredient.setUnit(entity.getUnit());
        recipeIngredient.setQuantityDescription(entity.getQuantityDescription());

        return recipeIngredient;
    }
}