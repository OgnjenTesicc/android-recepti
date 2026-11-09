package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.UserIngredientDao;
import com.example.androidrecepti.data.local.entity.UserIngredientEntity;
import com.example.androidrecepti.domain.model.UserIngredient;
import com.example.androidrecepti.domain.repository.UserIngredientRepository;
import java.util.ArrayList;
import java.util.List;

public class UserIngredientRepositoryImpl implements UserIngredientRepository {

    private final UserIngredientDao userIngredientDao;

    public UserIngredientRepositoryImpl(UserIngredientDao userIngredientDao) {
        this.userIngredientDao = userIngredientDao;
    }

    @Override
    public void insert(UserIngredient userIngredient) {
        userIngredientDao.insert(convertToEntity(userIngredient));
    }

    @Override
    public void update(UserIngredient userIngredient) {
        userIngredientDao.update(convertToEntity(userIngredient));
    }

    @Override
    public void delete(UserIngredient userIngredient) {
        userIngredientDao.delete(convertToEntity(userIngredient));
    }

    @Override
    public UserIngredient getById(String id) {
        UserIngredientEntity entity = userIngredientDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<UserIngredient> getAll() {
        List<UserIngredientEntity> entities = userIngredientDao.getAll();
        List<UserIngredient> userIngredients = new ArrayList<>();

        for (UserIngredientEntity entity : entities) {
            userIngredients.add(convertToModel(entity));
        }

        return userIngredients;
    }

    @Override
    public List<UserIngredient> getByUserId(String userId) {
        List<UserIngredientEntity> entities = userIngredientDao.getByUserId(userId);
        List<UserIngredient> userIngredients = new ArrayList<>();

        for (UserIngredientEntity entity : entities) {
            userIngredients.add(convertToModel(entity));
        }

        return userIngredients;
    }

    private UserIngredientEntity convertToEntity(UserIngredient userIngredient) {
        UserIngredientEntity entity = new UserIngredientEntity();

        entity.setId(userIngredient.getId());
        entity.setUserId(userIngredient.getUserId());
        entity.setIngredientId(userIngredient.getIngredientId());
        entity.setQuantity(userIngredient.getQuantity());
        entity.setUnit(userIngredient.getUnit());
        entity.setExpirationDate(userIngredient.getExpirationDate());
        entity.setPackageCount(userIngredient.getPackageCount());

        return entity;
    }

    private UserIngredient convertToModel(UserIngredientEntity entity) {
        UserIngredient userIngredient = new UserIngredient();

        userIngredient.setId(entity.getId());
        userIngredient.setUserId(entity.getUserId());
        userIngredient.setIngredientId(entity.getIngredientId());
        userIngredient.setQuantity(entity.getQuantity());
        userIngredient.setUnit(entity.getUnit());
        userIngredient.setExpirationDate(entity.getExpirationDate());
        userIngredient.setPackageCount(entity.getPackageCount());

        return userIngredient;
    }
}