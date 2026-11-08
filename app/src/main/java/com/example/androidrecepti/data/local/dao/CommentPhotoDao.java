package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.CommentPhotoEntity;
import java.util.List;

@Dao
public interface CommentPhotoDao {
    @Insert
    void insert(CommentPhotoEntity photo);

    @Update
    void update(CommentPhotoEntity photo);

    @Delete
    void delete(CommentPhotoEntity photo);

    @Query("SELECT * FROM comment_photos")
    List<CommentPhotoEntity> getAll();

    @Query("SELECT * FROM comment_photos WHERE id = :id")
    CommentPhotoEntity getById(String id);

    @Query("SELECT * FROM comment_photos WHERE commentId = :commentId")
    List<CommentPhotoEntity> getByCommentId(String commentId);
}
