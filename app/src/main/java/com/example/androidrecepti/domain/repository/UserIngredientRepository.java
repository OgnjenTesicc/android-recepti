package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.UserIngredient;
import java.util.List;

public interface UserIngredientRepository {

    void insert(UserIngredient userIngredient);

    void update(UserIngredient userIngredient);

    void delete(UserIngredient userIngredient);

    UserIngredient getById(String id);

    List<UserIngredient> getAll();

    List<UserIngredient> getByUserId(String userId);
}