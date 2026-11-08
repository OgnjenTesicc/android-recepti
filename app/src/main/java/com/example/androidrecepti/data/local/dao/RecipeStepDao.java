package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.RecipeStepEntity;

@Dao
public interface RecipeStepDao {
    @Insert
    void insert(RecipeStepEntity step);

    @Update
    void update(RecipeStepEntity step);

    @Delete
    void delete(RecipeStepEntity step);

    @Query("SELECT * FROM recipe_steps")
    List<RecipeStepEntity> getAll();

    @Query("SELECT * FROM recipe_steps WHERE id = :id")
    RecipeStepEntity getById(String id);

    @Query("SELECT * FROM recipe_steps WHERE recipeId = :recipeId ORDER BY stepNumber ASC")
    List<RecipeStepEntity> getByRecipeId(String recipeId);
}
