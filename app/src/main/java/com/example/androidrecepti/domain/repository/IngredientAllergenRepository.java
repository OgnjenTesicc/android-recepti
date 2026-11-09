package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.IngredientAllergen;
import java.util.List;

public interface IngredientAllergenRepository {

    void insert(IngredientAllergen ingredientAllergen);

    void update(IngredientAllergen ingredientAllergen);

    void delete(IngredientAllergen ingredientAllergen);

    IngredientAllergen getById(String id);

    List<IngredientAllergen> getAll();

    List<IngredientAllergen> getByIngredientId(String ingredientId);

    List<IngredientAllergen> getByAllergenId(String allergenId);
}