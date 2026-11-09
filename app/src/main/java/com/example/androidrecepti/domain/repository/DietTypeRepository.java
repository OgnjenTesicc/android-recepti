package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.DietType;
import java.util.List;

public interface DietTypeRepository {

    void insert(DietType dietType);

    void update(DietType dietType);

    void delete(DietType dietType);

    DietType getById(String id);

    List<DietType> getAll();
}