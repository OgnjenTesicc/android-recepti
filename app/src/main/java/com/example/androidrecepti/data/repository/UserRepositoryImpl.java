package com.example.androidrecepti.data.repository;

import com.example.androidrecepti.data.local.dao.UserDao;
import com.example.androidrecepti.data.local.entity.UserEntity;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.example.androidrecepti.domain.repository.UserRepository;

public class UserRepositoryImpl implements UserRepository {

    private final UserDao userDao;

    public UserRepositoryImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void insert(User user) {
        userDao.insert(convertToEntity(user));
    }

    @Override
    public void update(User user) {
        userDao.update(convertToEntity(user));
    }

    @Override
    public void delete(User user) {
        userDao.delete(convertToEntity(user));
    }

    @Override
    public User getById(String id) {
        UserEntity userEntity = userDao.getById(id);

        if (userEntity == null) {
            return null;
        }

        return convertToModel(userEntity);
    }

    @Override
    public User getByUsername(String username) {
        UserEntity userEntity = userDao.getByUsername(username);

        if (userEntity == null) {
            return null;
        }

        return convertToModel(userEntity);
    }

    @Override
    public User getByEmail(String email) {
        UserEntity userEntity = userDao.getByEmail(email);

        if (userEntity == null) {
            return null;
        }

        return convertToModel(userEntity);
    }

    private UserEntity convertToEntity(User user) {
        UserEntity entity = new UserEntity();

        entity.setId(user.getId());
        entity.setUsername(user.getUsername());
        entity.setEmail(user.getEmail());
        entity.setRole(user.getRole().name());
        entity.setProfileImageUrl(user.getProfileImageUrl());
        entity.setRegion(user.getRegion());
        entity.setBio(user.getBio());

        return entity;
    }

    private User convertToModel(UserEntity entity) {
        User user = new User();

        user.setId(entity.getId());
        user.setUsername(entity.getUsername());
        user.setEmail(entity.getEmail());
        user.setRole(UserRole.valueOf(entity.getRole()));
        user.setProfileImageUrl(entity.getProfileImageUrl());
        user.setRegion(entity.getRegion());
        user.setBio(entity.getBio());

        return user;
    }
}