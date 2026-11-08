package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.MealTypeEntity;

@Dao
public interface MealTypeDao {
    @Insert
    void insert(MealTypeEntity mealType);

    @Update
    void update(MealTypeEntity mealType);

    @Delete
    void delete(MealTypeEntity mealType);

    @Query("SELECT * FROM meal_types")
    List<MealTypeEntity> getAll();

    @Query("SELECT * FROM meal_types WHERE id = :id")
    MealTypeEntity getById(String id);
}
