package com.example.androidrecepti.domain.repository;

import com.example.androidrecepti.domain.model.Comment;

import java.util.List;

public interface CommentRepository {

    void insert(Comment comment);

    void update(Comment comment);

    void delete(Comment comment);

    Comment getById(String id);

    List<Comment> getAll();

    List<Comment> getByRecipeId(String recipeId);

    List<Comment> getByUserId(String userId);

    List<Comment> getReplies(String parentCommentId);
}