package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.NotificationEntity;
import java.util.List;
@Dao
public interface NotificationDao {
    @Insert
    void insert(NotificationEntity notification);

    @Update
    void update(NotificationEntity notification);

    @Delete
    void delete(NotificationEntity notification);

    @Query("SELECT * FROM notifications")
    List<NotificationEntity> getAll();

    @Query("SELECT * FROM notifications WHERE id = :id")
    NotificationEntity getById(String id);

    @Query("SELECT * FROM notifications WHERE userId = :userId ORDER BY createdAt DESC")
    List<NotificationEntity> getByUserId(String userId);

    @Query("SELECT * FROM notifications WHERE userId = :userId AND `read` = 0 ORDER BY createdAt DESC")
    List<NotificationEntity> getUnreadByUserId(String userId);
}
