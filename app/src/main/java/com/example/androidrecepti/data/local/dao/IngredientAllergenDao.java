package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import java.util.List;
import com.example.androidrecepti.data.local.entity.IngredientAllergenEntity;

@Dao
public interface IngredientAllergenDao {
    @Insert
    void insert(IngredientAllergenEntity ingredientAllergen);

    @Update
    void update(IngredientAllergenEntity ingredientAllergen);

    @Delete
    void delete(IngredientAllergenEntity ingredientAllergen);

    @Query("SELECT * FROM ingredient_allergens")
    List<IngredientAllergenEntity> getAll();

    @Query("SELECT * FROM ingredient_allergens WHERE id = :id")
    IngredientAllergenEntity getById(String id);

    @Query("SELECT * FROM ingredient_allergens WHERE ingredientId = :ingredientId")
    List<IngredientAllergenEntity> getByIngredientId(String ingredientId);

    @Query("SELECT * FROM ingredient_allergens WHERE allergenId = :allergenId")
    List<IngredientAllergenEntity> getByAllergenId(String allergenId);
}
