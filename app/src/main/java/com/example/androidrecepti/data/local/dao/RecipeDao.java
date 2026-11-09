package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.RecipeEntity;

@Dao
public interface RecipeDao {
    @Insert
    void insert(RecipeEntity recipe);

    @Update
    void update(RecipeEntity recipe);

    @Delete
    void delete(RecipeEntity recipe);

    @Query("SELECT * FROM recipes")
    List<RecipeEntity> getAll();

    @Query("SELECT * FROM recipes WHERE id = :id")
    RecipeEntity getById(String id);

    @Query("SELECT * FROM recipes WHERE authorId = :authorId")
    List<RecipeEntity> getByAuthorId(String authorId);
}
