package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.RecipeIngredientEntity;

@Dao
public interface RecipeIngredientDao {
    @Insert
    void insert(RecipeIngredientEntity recipeIngredient);

    @Update
    void update(RecipeIngredientEntity recipeIngredient);

    @Delete
    void delete(RecipeIngredientEntity recipeIngredient);

    @Query("SELECT * FROM recipe_ingredients")
    List<RecipeIngredientEntity> getAll();

    @Query("SELECT * FROM recipe_ingredients WHERE id = :id")
    RecipeIngredientEntity getById(String id);

    @Query("SELECT * FROM recipe_ingredients WHERE recipeId = :recipeId")
    List<RecipeIngredientEntity> getByRecipeId(String recipeId);
}
