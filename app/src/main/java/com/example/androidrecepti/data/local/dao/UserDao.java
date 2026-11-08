package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.UserEntity;
import java.util.List;

@Dao
public interface UserDao {
    @Insert
    void insert(UserEntity user);

    @Update
    void update(UserEntity user);

    @Delete
    void delete(UserEntity user);

    @Query("SELECT * FROM users")
    List<UserEntity> getAll();

    @Query("SELECT * FROM users WHERE id = :id")
    UserEntity getById(String id);

    @Query("SELECT * FROM users WHERE username = :username")
    UserEntity getByUsername(String username);

    @Query("SELECT * FROM users WHERE email = :email")
    UserEntity getByEmail(String email);
}
