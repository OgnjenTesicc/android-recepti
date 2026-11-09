package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.DishType;
import java.util.List;

public interface DishTypeRepository {

    void insert(DishType dishType);

    void update(DishType dishType);

    void delete(DishType dishType);

    DishType getById(String id);

    List<DishType> getAll();
}