package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.DietTypeEntity;

@Dao
public interface DietTypeDao {
    @Insert
    void insert(DietTypeEntity dietType);

    @Update
    void update(DietTypeEntity dietType);

    @Delete
    void delete(DietTypeEntity dietType);

    @Query("SELECT * FROM diet_types")
    List<DietTypeEntity> getAll();

    @Query("SELECT * FROM diet_types WHERE id = :id")
    DietTypeEntity getById(String id);
}
