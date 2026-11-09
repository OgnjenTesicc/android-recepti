package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.ShoppingListItemDao;
import com.example.androidrecepti.data.local.entity.ShoppingListItemEntity;
import com.example.androidrecepti.domain.model.ShoppingListItem;
import com.example.androidrecepti.domain.repository.ShoppingListItemRepository;
import java.util.ArrayList;
import java.util.List;

public class ShoppingListItemRepositoryImpl implements ShoppingListItemRepository {

    private final ShoppingListItemDao shoppingListItemDao;

    public ShoppingListItemRepositoryImpl(ShoppingListItemDao shoppingListItemDao) {
        this.shoppingListItemDao = shoppingListItemDao;
    }

    @Override
    public void insert(ShoppingListItem shoppingListItem) {
        shoppingListItemDao.insert(convertToEntity(shoppingListItem));
    }

    @Override
    public void update(ShoppingListItem shoppingListItem) {
        shoppingListItemDao.update(convertToEntity(shoppingListItem));
    }

    @Override
    public void delete(ShoppingListItem shoppingListItem) {
        shoppingListItemDao.delete(convertToEntity(shoppingListItem));
    }

    @Override
    public ShoppingListItem getById(String id) {
        ShoppingListItemEntity entity = shoppingListItemDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<ShoppingListItem> getAll() {
        List<ShoppingListItemEntity> entities = shoppingListItemDao.getAll();
        List<ShoppingListItem> items = new ArrayList<>();

        for (ShoppingListItemEntity entity : entities) {
            items.add(convertToModel(entity));
        }

        return items;
    }

    @Override
    public List<ShoppingListItem> getByShoppingListId(String shoppingListId) {
        List<ShoppingListItemEntity> entities =
                shoppingListItemDao.getByShoppingListId(shoppingListId);

        List<ShoppingListItem> items = new ArrayList<>();

        for (ShoppingListItemEntity entity : entities) {
            items.add(convertToModel(entity));
        }

        return items;
    }

    private ShoppingListItemEntity convertToEntity(ShoppingListItem item) {
        ShoppingListItemEntity entity = new ShoppingListItemEntity();

        entity.setId(item.getId());
        entity.setShoppingListId(item.getShoppingListId());
        entity.setIngredientId(item.getIngredientId());
        entity.setQuantity(item.getQuantity());
        entity.setUnit(item.getUnit());
        entity.setPurchased(item.isPurchased());

        return entity;
    }

    private ShoppingListItem convertToModel(ShoppingListItemEntity entity) {
        ShoppingListItem item = new ShoppingListItem();

        item.setId(entity.getId());
        item.setShoppingListId(entity.getShoppingListId());
        item.setIngredientId(entity.getIngredientId());
        item.setQuantity(entity.getQuantity());
        item.setUnit(entity.getUnit());
        item.setPurchased(entity.isPurchased());

        return item;
    }
}