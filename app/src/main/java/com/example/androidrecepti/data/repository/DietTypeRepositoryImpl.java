package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.DietTypeDao;
import com.example.androidrecepti.data.local.entity.DietTypeEntity;
import com.example.androidrecepti.domain.model.DietType;
import com.example.androidrecepti.domain.repository.DietTypeRepository;
import java.util.ArrayList;
import java.util.List;

public class DietTypeRepositoryImpl implements DietTypeRepository {

    private final DietTypeDao dietTypeDao;

    public DietTypeRepositoryImpl(DietTypeDao dietTypeDao) {
        this.dietTypeDao = dietTypeDao;
    }

    @Override
    public void insert(DietType dietType) {
        dietTypeDao.insert(convertToEntity(dietType));
    }

    @Override
    public void update(DietType dietType) {
        dietTypeDao.update(convertToEntity(dietType));
    }

    @Override
    public void delete(DietType dietType) {
        dietTypeDao.delete(convertToEntity(dietType));
    }

    @Override
    public DietType getById(String id) {
        DietTypeEntity entity = dietTypeDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<DietType> getAll() {
        List<DietTypeEntity> entities = dietTypeDao.getAll();
        List<DietType> dietTypes = new ArrayList<>();

        for (DietTypeEntity entity : entities) {
            dietTypes.add(convertToModel(entity));
        }

        return dietTypes;
    }

    private DietTypeEntity convertToEntity(DietType dietType) {
        DietTypeEntity entity = new DietTypeEntity();

        entity.setId(dietType.getId());
        entity.setName(dietType.getName());
        entity.setDescription(dietType.getDescription());

        return entity;
    }

    private DietType convertToModel(DietTypeEntity entity) {
        DietType dietType = new DietType();

        dietType.setId(entity.getId());
        dietType.setName(entity.getName());
        dietType.setDescription(entity.getDescription());

        return dietType;
    }
}