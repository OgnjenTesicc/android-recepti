package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.IngredientCategoryDao;
import com.example.androidrecepti.data.local.entity.IngredientCategoryEntity;
import com.example.androidrecepti.domain.model.IngredientCategory;
import com.example.androidrecepti.domain.repository.IngredientCategoryRepository;
import java.util.ArrayList;
import java.util.List;

public class IngredientCategoryRepositoryImpl implements IngredientCategoryRepository {

    private final IngredientCategoryDao ingredientCategoryDao;

    public IngredientCategoryRepositoryImpl(IngredientCategoryDao ingredientCategoryDao) {
        this.ingredientCategoryDao = ingredientCategoryDao;
    }

    @Override
    public void insert(IngredientCategory ingredientCategory) {
        ingredientCategoryDao.insert(convertToEntity(ingredientCategory));
    }

    @Override
    public void update(IngredientCategory ingredientCategory) {
        ingredientCategoryDao.update(convertToEntity(ingredientCategory));
    }

    @Override
    public void delete(IngredientCategory ingredientCategory) {
        ingredientCategoryDao.delete(convertToEntity(ingredientCategory));
    }

    @Override
    public IngredientCategory getById(String id) {
        IngredientCategoryEntity entity = ingredientCategoryDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<IngredientCategory> getAll() {
        List<IngredientCategoryEntity> entities = ingredientCategoryDao.getAll();
        List<IngredientCategory> categories = new ArrayList<>();

        for (IngredientCategoryEntity entity : entities) {
            categories.add(convertToModel(entity));
        }

        return categories;
    }

    private IngredientCategoryEntity convertToEntity(IngredientCategory category) {
        IngredientCategoryEntity entity = new IngredientCategoryEntity();

        entity.setId(category.getId());
        entity.setName(category.getName());
        entity.setDescription(category.getDescription());

        return entity;
    }

    private IngredientCategory convertToModel(IngredientCategoryEntity entity) {
        IngredientCategory category = new IngredientCategory();

        category.setId(entity.getId());
        category.setName(entity.getName());
        category.setDescription(entity.getDescription());

        return category;
    }
}