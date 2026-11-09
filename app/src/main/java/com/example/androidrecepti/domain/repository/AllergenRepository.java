package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.Allergen;
import java.util.List;

public interface AllergenRepository {

    void insert(Allergen allergen);

    void update(Allergen allergen);

    void delete(Allergen allergen);

    Allergen getById(String id);

    List<Allergen> getAll();
}