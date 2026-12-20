package com.example.androidrecepti.domain.repository;

import java.util.List;

public interface CatalogRepository<T> {

    void insert(T item);

    void update(T item);

    void delete(T item);

    T getById(String id);

    List<T> getAll();
}