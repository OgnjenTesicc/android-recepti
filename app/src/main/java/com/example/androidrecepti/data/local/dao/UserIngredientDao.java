package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.UserIngredientEntity;

@Dao
public interface UserIngredientDao {
    @Insert
    void insert(UserIngredientEntity userIngredient);

    @Update
    void update(UserIngredientEntity userIngredient);

    @Delete
    void delete(UserIngredientEntity userIngredient);

    @Query("SELECT * FROM user_ingredients")
    List<UserIngredientEntity> getAll();

    @Query("SELECT * FROM user_ingredients WHERE id = :id")
    UserIngredientEntity getById(String id);

    @Query("SELECT * FROM user_ingredients WHERE userId = :userId")
    List<UserIngredientEntity> getByUserId(String userId);
}
