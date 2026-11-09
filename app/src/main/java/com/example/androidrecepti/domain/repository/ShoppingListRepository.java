package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.ShoppingList;
import java.util.List;

public interface ShoppingListRepository {

    void insert(ShoppingList shoppingList);

    void update(ShoppingList shoppingList);

    void delete(ShoppingList shoppingList);

    ShoppingList getById(String id);

    List<ShoppingList> getAll();

    List<ShoppingList> getByUserId(String userId);

    List<ShoppingList> getActiveByUserId(String userId);
}