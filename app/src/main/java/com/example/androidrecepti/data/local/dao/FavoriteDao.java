package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.FavoriteEntity;

@Dao
public interface FavoriteDao {
    @Insert
    void insert(FavoriteEntity favorite);

    @Delete
    void delete(FavoriteEntity favorite);

    @Query("SELECT * FROM favorites")
    List<FavoriteEntity> getAll();

    @Query("SELECT * FROM favorites WHERE id = :id")
    FavoriteEntity getById(String id);

    @Query("SELECT * FROM favorites WHERE userId = :userId")
    List<FavoriteEntity> getByUserId(String userId);

    @Query("SELECT * FROM favorites WHERE userId = :userId AND recipeId = :recipeId")
    FavoriteEntity getByUserAndRecipe(String userId, String recipeId);
}
