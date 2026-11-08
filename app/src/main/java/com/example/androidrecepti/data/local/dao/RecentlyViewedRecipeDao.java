package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.RecentlyViewedRecipeEntity;
import java.util.List;

@Dao
public interface RecentlyViewedRecipeDao {
    @Insert
    void insert(RecentlyViewedRecipeEntity recentlyViewedRecipe);

    @Update
    void update(RecentlyViewedRecipeEntity recentlyViewedRecipe);

    @Delete
    void delete(RecentlyViewedRecipeEntity recentlyViewedRecipe);

    @Query("SELECT * FROM recently_viewed_recipes")
    List<RecentlyViewedRecipeEntity> getAll();

    @Query("SELECT * FROM recently_viewed_recipes WHERE id = :id")
    RecentlyViewedRecipeEntity getById(String id);

    @Query("SELECT * FROM recently_viewed_recipes WHERE userId = :userId ORDER BY viewedAt DESC")
    List<RecentlyViewedRecipeEntity> getByUserId(String userId);
}
