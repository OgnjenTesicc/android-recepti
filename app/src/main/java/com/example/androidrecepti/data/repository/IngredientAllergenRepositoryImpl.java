package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.IngredientAllergenDao;
import com.example.androidrecepti.data.local.entity.IngredientAllergenEntity;
import com.example.androidrecepti.domain.model.IngredientAllergen;
import com.example.androidrecepti.domain.repository.IngredientAllergenRepository;
import java.util.ArrayList;
import java.util.List;

public class IngredientAllergenRepositoryImpl implements IngredientAllergenRepository {

    private final IngredientAllergenDao ingredientAllergenDao;

    public IngredientAllergenRepositoryImpl(IngredientAllergenDao ingredientAllergenDao) {
        this.ingredientAllergenDao = ingredientAllergenDao;
    }

    @Override
    public void insert(IngredientAllergen ingredientAllergen) {
        ingredientAllergenDao.insert(convertToEntity(ingredientAllergen));
    }

    @Override
    public void update(IngredientAllergen ingredientAllergen) {
        ingredientAllergenDao.update(convertToEntity(ingredientAllergen));
    }

    @Override
    public void delete(IngredientAllergen ingredientAllergen) {
        ingredientAllergenDao.delete(convertToEntity(ingredientAllergen));
    }

    @Override
    public IngredientAllergen getById(String id) {
        IngredientAllergenEntity entity = ingredientAllergenDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<IngredientAllergen> getAll() {
        List<IngredientAllergenEntity> entities = ingredientAllergenDao.getAll();
        List<IngredientAllergen> ingredientAllergens = new ArrayList<>();

        for (IngredientAllergenEntity entity : entities) {
            ingredientAllergens.add(convertToModel(entity));
        }

        return ingredientAllergens;
    }

    @Override
    public List<IngredientAllergen> getByIngredientId(String ingredientId) {
        List<IngredientAllergenEntity> entities =
                ingredientAllergenDao.getByIngredientId(ingredientId);

        List<IngredientAllergen> ingredientAllergens = new ArrayList<>();

        for (IngredientAllergenEntity entity : entities) {
            ingredientAllergens.add(convertToModel(entity));
        }

        return ingredientAllergens;
    }

    @Override
    public List<IngredientAllergen> getByAllergenId(String allergenId) {
        List<IngredientAllergenEntity> entities =
                ingredientAllergenDao.getByAllergenId(allergenId);

        List<IngredientAllergen> ingredientAllergens = new ArrayList<>();

        for (IngredientAllergenEntity entity : entities) {
            ingredientAllergens.add(convertToModel(entity));
        }

        return ingredientAllergens;
    }

    private IngredientAllergenEntity convertToEntity(IngredientAllergen ingredientAllergen) {
        IngredientAllergenEntity entity = new IngredientAllergenEntity();

        entity.setId(ingredientAllergen.getId());
        entity.setIngredientId(ingredientAllergen.getIngredientId());
        entity.setAllergenId(ingredientAllergen.getAllergenId());

        return entity;
    }

    private IngredientAllergen convertToModel(IngredientAllergenEntity entity) {
        IngredientAllergen ingredientAllergen = new IngredientAllergen();

        ingredientAllergen.setId(entity.getId());
        ingredientAllergen.setIngredientId(entity.getIngredientId());
        ingredientAllergen.setAllergenId(entity.getAllergenId());

        return ingredientAllergen;
    }
}