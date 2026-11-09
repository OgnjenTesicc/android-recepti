package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.MealType;

import java.util.List;

public interface MealTypeRepository {

    void insert(MealType mealType);

    void update(MealType mealType);

    void delete(MealType mealType);

    MealType getById(String id);

    List<MealType> getAll();
}