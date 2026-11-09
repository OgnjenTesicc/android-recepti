package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.MealTypeDao;
import com.example.androidrecepti.data.local.entity.MealTypeEntity;
import com.example.androidrecepti.domain.model.MealType;
import com.example.androidrecepti.domain.repository.MealTypeRepository;
import java.util.ArrayList;
import java.util.List;

public class MealTypeRepositoryImpl implements MealTypeRepository {

    private final MealTypeDao mealTypeDao;

    public MealTypeRepositoryImpl(MealTypeDao mealTypeDao) {
        this.mealTypeDao = mealTypeDao;
    }

    @Override
    public void insert(MealType mealType) {
        mealTypeDao.insert(convertToEntity(mealType));
    }

    @Override
    public void update(MealType mealType) {
        mealTypeDao.update(convertToEntity(mealType));
    }

    @Override
    public void delete(MealType mealType) {
        mealTypeDao.delete(convertToEntity(mealType));
    }

    @Override
    public MealType getById(String id) {
        MealTypeEntity entity = mealTypeDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<MealType> getAll() {
        List<MealTypeEntity> entities = mealTypeDao.getAll();
        List<MealType> mealTypes = new ArrayList<>();

        for (MealTypeEntity entity : entities) {
            mealTypes.add(convertToModel(entity));
        }

        return mealTypes;
    }

    private MealTypeEntity convertToEntity(MealType mealType) {
        MealTypeEntity entity = new MealTypeEntity();

        entity.setId(mealType.getId());
        entity.setName(mealType.getName());
        entity.setDescription(mealType.getDescription());

        return entity;
    }

    private MealType convertToModel(MealTypeEntity entity) {
        MealType mealType = new MealType();

        mealType.setId(entity.getId());
        mealType.setName(entity.getName());
        mealType.setDescription(entity.getDescription());

        return mealType;
    }
}