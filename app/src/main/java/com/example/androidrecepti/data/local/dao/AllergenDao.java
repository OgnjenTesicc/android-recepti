package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.AllergenEntity;

@Dao
public interface AllergenDao {
    @Insert
    void insert(AllergenEntity allergen);

    @Update
    void update(AllergenEntity allergen);

    @Delete
    void delete(AllergenEntity allergen);

    @Query("SELECT * FROM allergens")
    List<AllergenEntity> getAll();

    @Query("SELECT * FROM allergens WHERE id = :id")
    AllergenEntity getById(String id);
}
