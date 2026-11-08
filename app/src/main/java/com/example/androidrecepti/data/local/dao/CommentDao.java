package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.CommentEntity;
import java.util.List;
@Dao
public interface CommentDao {
    @Insert
    void insert(CommentEntity comment);

    @Update
    void update(CommentEntity comment);

    @Delete
    void delete(CommentEntity comment);

    @Query("SELECT * FROM comments")
    List<CommentEntity> getAll();

    @Query("SELECT * FROM comments WHERE id = :id")
    CommentEntity getById(String id);

    @Query("SELECT * FROM comments WHERE recipeId = :recipeId")
    List<CommentEntity> getByRecipeId(String recipeId);

    @Query("SELECT * FROM comments WHERE userId = :userId")
    List<CommentEntity> getByUserId(String userId);

    @Query("SELECT * FROM comments WHERE parentCommentId = :parentCommentId")
    List<CommentEntity> getReplies(String parentCommentId);
}
