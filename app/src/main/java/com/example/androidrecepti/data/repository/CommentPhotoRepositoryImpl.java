package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.CommentPhotoDao;
import com.example.androidrecepti.data.local.entity.CommentPhotoEntity;
import com.example.androidrecepti.domain.model.CommentPhoto;
import com.example.androidrecepti.domain.repository.CommentPhotoRepository;
import java.util.ArrayList;
import java.util.List;

public class CommentPhotoRepositoryImpl implements CommentPhotoRepository {

    private final CommentPhotoDao commentPhotoDao;

    public CommentPhotoRepositoryImpl(CommentPhotoDao commentPhotoDao) {
        this.commentPhotoDao = commentPhotoDao;
    }

    @Override
    public void insert(CommentPhoto commentPhoto) {
        commentPhotoDao.insert(convertToEntity(commentPhoto));
    }

    @Override
    public void update(CommentPhoto commentPhoto) {
        commentPhotoDao.update(convertToEntity(commentPhoto));
    }

    @Override
    public void delete(CommentPhoto commentPhoto) {
        commentPhotoDao.delete(convertToEntity(commentPhoto));
    }

    @Override
    public CommentPhoto getById(String id) {
        CommentPhotoEntity entity = commentPhotoDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<CommentPhoto> getAll() {
        List<CommentPhotoEntity> entities = commentPhotoDao.getAll();
        List<CommentPhoto> photos = new ArrayList<>();

        for (CommentPhotoEntity entity : entities) {
            photos.add(convertToModel(entity));
        }

        return photos;
    }

    @Override
    public List<CommentPhoto> getByCommentId(String commentId) {
        List<CommentPhotoEntity> entities = commentPhotoDao.getByCommentId(commentId);
        List<CommentPhoto> photos = new ArrayList<>();

        for (CommentPhotoEntity entity : entities) {
            photos.add(convertToModel(entity));
        }

        return photos;
    }

    private CommentPhotoEntity convertToEntity(CommentPhoto commentPhoto) {
        CommentPhotoEntity entity = new CommentPhotoEntity();

        entity.setId(commentPhoto.getId());
        entity.setCommentId(commentPhoto.getCommentId());
        entity.setImageUrl(commentPhoto.getImageUrl());
        entity.setCreatedAt(commentPhoto.getCreatedAt());

        return entity;
    }

    private CommentPhoto convertToModel(CommentPhotoEntity entity) {
        CommentPhoto commentPhoto = new CommentPhoto();

        commentPhoto.setId(entity.getId());
        commentPhoto.setCommentId(entity.getCommentId());
        commentPhoto.setImageUrl(entity.getImageUrl());
        commentPhoto.setCreatedAt(entity.getCreatedAt());

        return commentPhoto;
    }
}