package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Ingredient;
import java.util.List;

public interface IngredientRepository {

    void insert(Ingredient ingredient);

    void update(Ingredient ingredient);

    void delete(Ingredient ingredient);

    Ingredient getById(String id);

    List<Ingredient> getAll();

    List<Ingredient> getByCategoryId(String categoryId);

    Ingredient getByBarcode(String barcode);
}