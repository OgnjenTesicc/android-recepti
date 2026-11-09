package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.ShoppingListItem;
import java.util.List;

public interface ShoppingListItemRepository {

    void insert(ShoppingListItem shoppingListItem);

    void update(ShoppingListItem shoppingListItem);

    void delete(ShoppingListItem shoppingListItem);

    ShoppingListItem getById(String id);

    List<ShoppingListItem> getAll();

    List<ShoppingListItem> getByShoppingListId(String shoppingListId);
}