package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.ShoppingListDao;
import com.example.androidrecepti.data.local.entity.ShoppingListEntity;
import com.example.androidrecepti.domain.model.ShoppingList;
import com.example.androidrecepti.domain.repository.ShoppingListRepository;
import java.util.ArrayList;
import java.util.List;

public class ShoppingListRepositoryImpl implements ShoppingListRepository {

    private final ShoppingListDao shoppingListDao;

    public ShoppingListRepositoryImpl(ShoppingListDao shoppingListDao) {
        this.shoppingListDao = shoppingListDao;
    }

    @Override
    public void insert(ShoppingList shoppingList) {
        shoppingListDao.insert(convertToEntity(shoppingList));
    }

    @Override
    public void update(ShoppingList shoppingList) {
        shoppingListDao.update(convertToEntity(shoppingList));
    }

    @Override
    public void delete(ShoppingList shoppingList) {
        shoppingListDao.delete(convertToEntity(shoppingList));
    }

    @Override
    public ShoppingList getById(String id) {
        ShoppingListEntity entity = shoppingListDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<ShoppingList> getAll() {
        List<ShoppingListEntity> entities = shoppingListDao.getAll();
        List<ShoppingList> shoppingLists = new ArrayList<>();

        for (ShoppingListEntity entity : entities) {
            shoppingLists.add(convertToModel(entity));
        }

        return shoppingLists;
    }

    @Override
    public List<ShoppingList> getByUserId(String userId) {
        List<ShoppingListEntity> entities = shoppingListDao.getByUserId(userId);
        List<ShoppingList> shoppingLists = new ArrayList<>();

        for (ShoppingListEntity entity : entities) {
            shoppingLists.add(convertToModel(entity));
        }

        return shoppingLists;
    }

    @Override
    public List<ShoppingList> getActiveByUserId(String userId) {
        List<ShoppingListEntity> entities =
                shoppingListDao.getActiveByUserId(userId);

        List<ShoppingList> shoppingLists = new ArrayList<>();

        for (ShoppingListEntity entity : entities) {
            shoppingLists.add(convertToModel(entity));
        }

        return shoppingLists;
    }

    private ShoppingListEntity convertToEntity(ShoppingList shoppingList) {
        ShoppingListEntity entity = new ShoppingListEntity();

        entity.setId(shoppingList.getId());
        entity.setUserId(shoppingList.getUserId());
        entity.setName(shoppingList.getName());
        entity.setCreatedAt(shoppingList.getCreatedAt());
        entity.setPlannedPurchaseDateTime(shoppingList.getPlannedPurchaseDateTime());
        entity.setPersistent(shoppingList.isPersistent());
        entity.setArchived(shoppingList.isArchived());

        return entity;
    }

    private ShoppingList convertToModel(ShoppingListEntity entity) {
        ShoppingList shoppingList = new ShoppingList();

        shoppingList.setId(entity.getId());
        shoppingList.setUserId(entity.getUserId());
        shoppingList.setName(entity.getName());
        shoppingList.setCreatedAt(entity.getCreatedAt());
        shoppingList.setPlannedPurchaseDateTime(entity.getPlannedPurchaseDateTime());
        shoppingList.setPersistent(entity.isPersistent());
        shoppingList.setArchived(entity.isArchived());

        return shoppingList;
    }
}