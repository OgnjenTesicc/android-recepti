package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.DishTypeEntity;

@Dao
public interface DishTypeDao {
    @Insert
    void insert(DishTypeEntity dishType);

    @Update
    void update(DishTypeEntity dishType);

    @Delete
    void delete(DishTypeEntity dishType);

    @Query("SELECT * FROM dish_types")
    List<DishTypeEntity> getAll();

    @Query("SELECT * FROM dish_types WHERE id = :id")
    DishTypeEntity getById(String id);
}
