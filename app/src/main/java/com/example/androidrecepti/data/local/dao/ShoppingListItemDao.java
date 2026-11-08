package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.ShoppingListItemEntity;

@Dao
public interface ShoppingListItemDao {
    @Insert
    void insert(ShoppingListItemEntity item);

    @Update
    void update(ShoppingListItemEntity item);

    @Delete
    void delete(ShoppingListItemEntity item);

    @Query("SELECT * FROM shopping_list_items")
    List<ShoppingListItemEntity> getAll();

    @Query("SELECT * FROM shopping_list_items WHERE id = :id")
    ShoppingListItemEntity getById(String id);

    @Query("SELECT * FROM shopping_list_items WHERE shoppingListId = :shoppingListId")
    List<ShoppingListItemEntity> getByShoppingListId(String shoppingListId);
}
