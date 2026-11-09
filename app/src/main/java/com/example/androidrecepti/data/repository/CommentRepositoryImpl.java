package com.example.androidrecepti.data.repository;
import com.example.androidrecepti.data.local.dao.CommentDao;
import com.example.androidrecepti.data.local.entity.CommentEntity;
import com.example.androidrecepti.domain.model.Comment;
import com.example.androidrecepti.domain.repository.CommentRepository;
import java.util.ArrayList;
import java.util.List;

public class CommentRepositoryImpl implements CommentRepository {

    private final CommentDao commentDao;

    public CommentRepositoryImpl(CommentDao commentDao) {
        this.commentDao = commentDao;
    }

    @Override
    public void insert(Comment comment) {
        commentDao.insert(convertToEntity(comment));
    }

    @Override
    public void update(Comment comment) {
        commentDao.update(convertToEntity(comment));
    }

    @Override
    public void delete(Comment comment) {
        commentDao.delete(convertToEntity(comment));
    }

    @Override
    public Comment getById(String id) {
        CommentEntity entity = commentDao.getById(id);

        if (entity == null) {
            return null;
        }

        return convertToModel(entity);
    }

    @Override
    public List<Comment> getAll() {
        List<CommentEntity> entities = commentDao.getAll();
        List<Comment> comments = new ArrayList<>();

        for (CommentEntity entity : entities) {
            comments.add(convertToModel(entity));
        }

        return comments;
    }

    @Override
    public List<Comment> getByRecipeId(String recipeId) {
        List<CommentEntity> entities = commentDao.getByRecipeId(recipeId);
        List<Comment> comments = new ArrayList<>();

        for (CommentEntity entity : entities) {
            comments.add(convertToModel(entity));
        }

        return comments;
    }

    @Override
    public List<Comment> getByUserId(String userId) {
        List<CommentEntity> entities = commentDao.getByUserId(userId);
        List<Comment> comments = new ArrayList<>();

        for (CommentEntity entity : entities) {
            comments.add(convertToModel(entity));
        }

        return comments;
    }

    @Override
    public List<Comment> getReplies(String parentCommentId) {
        List<CommentEntity> entities = commentDao.getReplies(parentCommentId);
        List<Comment> comments = new ArrayList<>();

        for (CommentEntity entity : entities) {
            comments.add(convertToModel(entity));
        }

        return comments;
    }

    private CommentEntity convertToEntity(Comment comment) {
        CommentEntity entity = new CommentEntity();

        entity.setId(comment.getId());
        entity.setRecipeId(comment.getRecipeId());
        entity.setUserId(comment.getUserId());
        entity.setText(comment.getText());
        entity.setCreatedAt(comment.getCreatedAt());
        entity.setParentCommentId(comment.getParentCommentId());

        return entity;
    }

    private Comment convertToModel(CommentEntity entity) {
        Comment comment = new Comment();

        comment.setId(entity.getId());
        comment.setRecipeId(entity.getRecipeId());
        comment.setUserId(entity.getUserId());
        comment.setText(entity.getText());
        comment.setCreatedAt(entity.getCreatedAt());
        comment.setParentCommentId(entity.getParentCommentId());

        return comment;
    }
}