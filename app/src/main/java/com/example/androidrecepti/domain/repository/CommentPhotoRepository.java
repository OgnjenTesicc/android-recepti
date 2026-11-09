package com.example.androidrecepti.domain.repository;
import com.example.androidrecepti.domain.model.CommentPhoto;
import java.util.List;

public interface CommentPhotoRepository {

    void insert(CommentPhoto commentPhoto);

    void update(CommentPhoto commentPhoto);

    void delete(CommentPhoto commentPhoto);

    CommentPhoto getById(String id);

    List<CommentPhoto> getAll();

    List<CommentPhoto> getByCommentId(String commentId);
}