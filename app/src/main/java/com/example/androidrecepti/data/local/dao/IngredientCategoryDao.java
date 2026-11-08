package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.IngredientCategoryEntity;

@Dao
public interface IngredientCategoryDao {
    @Insert
    void insert(IngredientCategoryEntity category);

    @Update
    void update(IngredientCategoryEntity category);

    @Delete
    void delete(IngredientCategoryEntity category);

    @Query("SELECT * FROM ingredient_categories")
    List<IngredientCategoryEntity> getAll();

    @Query("SELECT * FROM ingredient_categories WHERE id = :id")
    IngredientCategoryEntity getById(String id);
}
