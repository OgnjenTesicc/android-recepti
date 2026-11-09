package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Delete;
import java.util.List;
import com.example.androidrecepti.data.local.entity.IngredientEntity;

@Dao
public interface IngredientDao {
    @Insert
    void insert(IngredientEntity ingredient);

    @Update
    void update(IngredientEntity ingredient);

    @Delete
    void delete(IngredientEntity ingredient);

    @Query("SELECT * FROM ingredients")
    List<IngredientEntity> getAll();

    @Query("SELECT * FROM ingredients WHERE id = :id")
    IngredientEntity getById(String id);

    @Query("SELECT * FROM ingredients WHERE categoryId = :categoryId")
    List<IngredientEntity> getByCategoryId(String categoryId);

    @Query("SELECT * FROM ingredients WHERE barcode = :barcode LIMIT 1")
    IngredientEntity getByBarcode(String barcode);

}
