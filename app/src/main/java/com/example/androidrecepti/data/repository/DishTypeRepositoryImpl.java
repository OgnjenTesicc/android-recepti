package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.DishTypeDao;
import com.example.androidrecepti.data.local.entity.DishTypeEntity;
import com.example.androidrecepti.domain.model.DishType;
import com.example.androidrecepti.domain.repository.DishTypeRepository;
import java.util.ArrayList;
import java.util.List;

public class DishTypeRepositoryImpl implements DishTypeRepository {

    private final DishTypeDao dishTypeDao;

    public DishTypeRepositoryImpl(DishTypeDao dishTypeDao) {
        this.dishTypeDao = dishTypeDao;
    }

    @Override
    public void insert(DishType dishType) {
        dishTypeDao.insert(convertToEntity(dishType));
    }

    @Override
    public void update(DishType dishType) {
        dishTypeDao.update(convertToEntity(dishType));
    }

    @Override
    public void delete(DishType dishType) {
        dishTypeDao.delete(convertToEntity(dishType));
    }

    @Override
    public DishType getById(String id) {
        DishTypeEntity entity = dishTypeDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<DishType> getAll() {
        List<DishTypeEntity> entities = dishTypeDao.getAll();
        List<DishType> dishTypes = new ArrayList<>();

        for (DishTypeEntity entity : entities) {
            dishTypes.add(convertToModel(entity));
        }

        return dishTypes;
    }

    private DishTypeEntity convertToEntity(DishType dishType) {
        DishTypeEntity entity = new DishTypeEntity();

        entity.setId(dishType.getId());
        entity.setName(dishType.getName());
        entity.setDescription(dishType.getDescription());

        return entity;
    }

    private DishType convertToModel(DishTypeEntity entity) {
        DishType dishType = new DishType();

        dishType.setId(entity.getId());
        dishType.setName(entity.getName());
        dishType.setDescription(entity.getDescription());

        return dishType;
    }
}