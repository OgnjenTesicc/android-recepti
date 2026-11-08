package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.RecentlyCookedRecipeEntity;
import java.util.List;
@Dao
public interface RecentlyCookedRecipeDao {
    @Insert
    void insert(RecentlyCookedRecipeEntity recentlyCookedRecipe);

    @Update
    void update(RecentlyCookedRecipeEntity recentlyCookedRecipe);

    @Delete
    void delete(RecentlyCookedRecipeEntity recentlyCookedRecipe);

    @Query("SELECT * FROM recently_cooked_recipes")
    List<RecentlyCookedRecipeEntity> getAll();

    @Query("SELECT * FROM recently_cooked_recipes WHERE id = :id")
    RecentlyCookedRecipeEntity getById(String id);

    @Query("SELECT * FROM recently_cooked_recipes WHERE userId = :userId ORDER BY startedAt DESC")
    List<RecentlyCookedRecipeEntity> getByUserId(String userId);
}
