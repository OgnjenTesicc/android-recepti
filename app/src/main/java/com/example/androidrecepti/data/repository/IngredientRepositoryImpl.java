package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.IngredientDao;
import com.example.androidrecepti.data.local.entity.IngredientEntity;
import com.example.androidrecepti.domain.model.Ingredient;
import com.example.androidrecepti.domain.model.IngredientType;
import com.example.androidrecepti.domain.repository.IngredientRepository;
import java.util.ArrayList;
import java.util.List;

public class IngredientRepositoryImpl implements IngredientRepository {

    private final IngredientDao ingredientDao;

    public IngredientRepositoryImpl(IngredientDao ingredientDao) {
        this.ingredientDao = ingredientDao;
    }

    @Override
    public void insert(Ingredient ingredient) {
        ingredientDao.insert(convertToEntity(ingredient));
    }

    @Override
    public void update(Ingredient ingredient) {
        ingredientDao.update(convertToEntity(ingredient));
    }

    @Override
    public void delete(Ingredient ingredient) {
        ingredientDao.delete(convertToEntity(ingredient));
    }

    @Override
    public Ingredient getById(String id) {
        IngredientEntity entity = ingredientDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Ingredient> getAll() {
        List<IngredientEntity> entities = ingredientDao.getAll();
        List<Ingredient> ingredients = new ArrayList<>();

        for (IngredientEntity entity : entities) {
            ingredients.add(convertToModel(entity));
        }

        return ingredients;
    }

    @Override
    public List<Ingredient> getByCategoryId(String categoryId) {
        List<IngredientEntity> entities = ingredientDao.getByCategoryId(categoryId);
        List<Ingredient> ingredients = new ArrayList<>();

        for (IngredientEntity entity : entities) {
            ingredients.add(convertToModel(entity));
        }

        return ingredients;
    }

    @Override
    public Ingredient getByBarcode(String barcode) {
        IngredientEntity entity = ingredientDao.getByBarcode(barcode);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    private IngredientEntity convertToEntity(Ingredient ingredient) {
        IngredientEntity entity = new IngredientEntity();

        entity.setId(ingredient.getId());
        entity.setName(ingredient.getName());
        entity.setCategoryId(ingredient.getCategoryId());
        entity.setDefaultUnit(ingredient.getDefaultUnit());
        entity.setType(ingredient.getType().name());
        entity.setBrand(ingredient.getBrand());
        entity.setBarcode(ingredient.getBarcode());
        entity.setQuantityOptional(ingredient.isQuantityOptional());

        return entity;
    }

    private Ingredient convertToModel(IngredientEntity entity) {
        Ingredient ingredient = new Ingredient();

        ingredient.setId(entity.getId());
        ingredient.setName(entity.getName());
        ingredient.setCategoryId(entity.getCategoryId());
        ingredient.setDefaultUnit(entity.getDefaultUnit());
        ingredient.setType(IngredientType.valueOf(entity.getType()));
        ingredient.setBrand(entity.getBrand());
        ingredient.setBarcode(entity.getBarcode());
        ingredient.setQuantityOptional(entity.isQuantityOptional());

        return ingredient;
    }
}