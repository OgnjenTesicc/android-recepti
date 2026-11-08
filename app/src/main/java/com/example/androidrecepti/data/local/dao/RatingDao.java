package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.RatingEntity;
import java.util.List;

@Dao
public interface RatingDao {
    @Insert
    void insert(RatingEntity rating);

    @Update
    void update(RatingEntity rating);

    @Delete
    void delete(RatingEntity rating);

    @Query("SELECT * FROM ratings")
    List<RatingEntity> getAll();

    @Query("SELECT * FROM ratings WHERE id = :id")
    RatingEntity getById(String id);

    @Query("SELECT * FROM ratings WHERE recipeId = :recipeId")
    List<RatingEntity> getByRecipeId(String recipeId);

    @Query("SELECT * FROM ratings WHERE userId = :userId AND recipeId = :recipeId")
    RatingEntity getByUserAndRecipe(String userId, String recipeId);
}
