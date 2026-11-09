package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.FavoriteDao;
import com.example.androidrecepti.data.local.entity.FavoriteEntity;
import com.example.androidrecepti.domain.model.Favorite;
import com.example.androidrecepti.domain.repository.FavoriteRepository;
import java.util.ArrayList;
import java.util.List;

public class FavoriteRepositoryImpl implements FavoriteRepository {

    private final FavoriteDao favoriteDao;

    public FavoriteRepositoryImpl(FavoriteDao favoriteDao) {
        this.favoriteDao = favoriteDao;
    }

    @Override
    public void insert(Favorite favorite) {
        favoriteDao.insert(convertToEntity(favorite));
    }

    @Override
    public void delete(Favorite favorite) {
        favoriteDao.delete(convertToEntity(favorite));
    }

    @Override
    public Favorite getById(String id) {
        FavoriteEntity entity = favoriteDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Favorite> getAll() {
        List<FavoriteEntity> entities = favoriteDao.getAll();
        List<Favorite> favorites = new ArrayList<>();

        for (FavoriteEntity entity : entities) {
            favorites.add(convertToModel(entity));
        }

        return favorites;
    }

    @Override
    public List<Favorite> getByUserId(String userId) {
        List<FavoriteEntity> entities = favoriteDao.getByUserId(userId);
        List<Favorite> favorites = new ArrayList<>();

        for (FavoriteEntity entity : entities) {
            favorites.add(convertToModel(entity));
        }

        return favorites;
    }

    @Override
    public Favorite getByUserAndRecipe(String userId, String recipeId) {
        FavoriteEntity entity =
                favoriteDao.getByUserAndRecipe(userId, recipeId);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    private FavoriteEntity convertToEntity(Favorite favorite) {
        FavoriteEntity entity = new FavoriteEntity();

        entity.setId(favorite.getId());
        entity.setUserId(favorite.getUserId());
        entity.setRecipeId(favorite.getRecipeId());

        return entity;
    }

    private Favorite convertToModel(FavoriteEntity entity) {
        Favorite favorite = new Favorite();

        favorite.setId(entity.getId());
        favorite.setUserId(entity.getUserId());
        favorite.setRecipeId(entity.getRecipeId());

        return favorite;
    }
}