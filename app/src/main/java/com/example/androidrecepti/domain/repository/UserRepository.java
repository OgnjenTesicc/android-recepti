package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.User;

public interface UserRepository {

    void insert(User user);

    void update(User user);

    void delete(User user);

    User getById(String id);

    User getByUsername(String username);

    User getByEmail(String email);
}