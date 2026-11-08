package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.ShoppingListEntity;
@Dao
public interface ShoppingListDao {
    @Insert
    void insert(ShoppingListEntity shoppingList);

    @Update
    void update(ShoppingListEntity shoppingList);

    @Delete
    void delete(ShoppingListEntity shoppingList);

    @Query("SELECT * FROM shopping_lists")
    List<ShoppingListEntity> getAll();

    @Query("SELECT * FROM shopping_lists WHERE id = :id")
    ShoppingListEntity getById(String id);

    @Query("SELECT * FROM shopping_lists WHERE userId = :userId")
    List<ShoppingListEntity> getByUserId(String userId);

    @Query("SELECT * FROM shopping_lists WHERE userId = :userId AND archived = 0")
    List<ShoppingListEntity> getActiveByUserId(String userId);
}
