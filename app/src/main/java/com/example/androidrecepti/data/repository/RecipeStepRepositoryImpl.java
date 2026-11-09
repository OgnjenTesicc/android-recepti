package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RecipeStepDao;
import com.example.androidrecepti.data.local.entity.RecipeStepEntity;
import com.example.androidrecepti.domain.model.PreparationType;
import com.example.androidrecepti.domain.model.RecipeStep;
import com.example.androidrecepti.domain.repository.RecipeStepRepository;
import java.util.ArrayList;
import java.util.List;
import com.example.androidrecepti.data.local.database.Converters;

public class RecipeStepRepositoryImpl implements RecipeStepRepository {

    private final RecipeStepDao recipeStepDao;

    public RecipeStepRepositoryImpl(RecipeStepDao recipeStepDao) {
        this.recipeStepDao = recipeStepDao;
    }

    @Override
    public void insert(RecipeStep recipeStep) {
        recipeStepDao.insert(convertToEntity(recipeStep));
    }

    @Override
    public void update(RecipeStep recipeStep) {
        recipeStepDao.update(convertToEntity(recipeStep));
    }

    @Override
    public void delete(RecipeStep recipeStep) {
        recipeStepDao.delete(convertToEntity(recipeStep));
    }

    @Override
    public RecipeStep getById(String id) {
        RecipeStepEntity entity = recipeStepDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<RecipeStep> getAll() {
        List<RecipeStepEntity> entities = recipeStepDao.getAll();
        List<RecipeStep> recipeSteps = new ArrayList<>();

        for (RecipeStepEntity entity : entities) {
            recipeSteps.add(convertToModel(entity));
        }

        return recipeSteps;
    }

    @Override
    public List<RecipeStep> getByRecipeId(String recipeId) {
        List<RecipeStepEntity> entities = recipeStepDao.getByRecipeId(recipeId);
        List<RecipeStep> recipeSteps = new ArrayList<>();

        for (RecipeStepEntity entity : entities) {
            recipeSteps.add(convertToModel(entity));
        }

        return recipeSteps;
    }

    private RecipeStepEntity convertToEntity(RecipeStep recipeStep) {
        RecipeStepEntity entity = new RecipeStepEntity();

        entity.setId(recipeStep.getId());
        entity.setRecipeId(recipeStep.getRecipeId());
        entity.setStepNumber(recipeStep.getStepNumber());
        entity.setTitle(recipeStep.getTitle());
        entity.setDescription(recipeStep.getDescription());
        entity.setPreparationType(recipeStep.getPreparationType().name());
        entity.setDurationMinutes(recipeStep.getDurationMinutes());
        entity.setImageUrls(Converters.fromStringList(recipeStep.getImageUrls()));

        return entity;
    }

    private RecipeStep convertToModel(RecipeStepEntity entity) {
        RecipeStep recipeStep = new RecipeStep();

        recipeStep.setId(entity.getId());
        recipeStep.setRecipeId(entity.getRecipeId());
        recipeStep.setStepNumber(entity.getStepNumber());
        recipeStep.setTitle(entity.getTitle());
        recipeStep.setDescription(entity.getDescription());
        recipeStep.setPreparationType(
                PreparationType.valueOf(entity.getPreparationType())
        );
        recipeStep.setDurationMinutes(entity.getDurationMinutes());
        recipeStep.setImageUrls(Converters.toStringList(entity.getImageUrls()));

        return recipeStep;
    }
}