package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.RatingDao;
import com.example.androidrecepti.data.local.entity.RatingEntity;
import com.example.androidrecepti.domain.model.Rating;
import com.example.androidrecepti.domain.repository.RatingRepository;
import java.util.ArrayList;
import java.util.List;

public class RatingRepositoryImpl implements RatingRepository {

    private final RatingDao ratingDao;

    public RatingRepositoryImpl(RatingDao ratingDao) {
        this.ratingDao = ratingDao;
    }

    @Override
    public void insert(Rating rating) {
        ratingDao.insert(convertToEntity(rating));
    }

    @Override
    public void update(Rating rating) {
        ratingDao.update(convertToEntity(rating));
    }

    @Override
    public void delete(Rating rating) {
        ratingDao.delete(convertToEntity(rating));
    }

    @Override
    public Rating getById(String id) {
        RatingEntity entity = ratingDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Rating> getAll() {
        List<RatingEntity> entities = ratingDao.getAll();
        List<Rating> ratings = new ArrayList<>();

        for (RatingEntity entity : entities) {
            ratings.add(convertToModel(entity));
        }

        return ratings;
    }

    @Override
    public List<Rating> getByRecipeId(String recipeId) {
        List<RatingEntity> entities = ratingDao.getByRecipeId(recipeId);
        List<Rating> ratings = new ArrayList<>();

        for (RatingEntity entity : entities) {
            ratings.add(convertToModel(entity));
        }

        return ratings;
    }

    @Override
    public Rating getByUserAndRecipe(String userId, String recipeId) {
        RatingEntity entity = ratingDao.getByUserAndRecipe(userId, recipeId);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    private RatingEntity convertToEntity(Rating rating) {
        RatingEntity entity = new RatingEntity();

        entity.setId(rating.getId());
        entity.setUserId(rating.getUserId());
        entity.setRecipeId(rating.getRecipeId());
        entity.setValue(rating.getValue());
        entity.setCreatedAt(rating.getCreatedAt());
        entity.setUpdatedAt(rating.getUpdatedAt());

        return entity;
    }

    private Rating convertToModel(RatingEntity entity) {
        Rating rating = new Rating();

        rating.setId(entity.getId());
        rating.setUserId(entity.getUserId());
        rating.setRecipeId(entity.getRecipeId());
        rating.setValue(entity.getValue());
        rating.setCreatedAt(entity.getCreatedAt());
        rating.setUpdatedAt(entity.getUpdatedAt());

        return rating;
    }
}