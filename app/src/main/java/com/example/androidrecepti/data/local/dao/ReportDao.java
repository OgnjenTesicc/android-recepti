package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.ReportEntity;
import java.util.List;

@Dao
public interface ReportDao {
    @Insert
    void insert(ReportEntity report);

    @Update
    void update(ReportEntity report);

    @Delete
    void delete(ReportEntity report);

    @Query("SELECT * FROM reports")
    List<ReportEntity> getAll();

    @Query("SELECT * FROM reports WHERE id = :id")
    ReportEntity getById(String id);

    @Query("SELECT * FROM reports WHERE reporterUserId = :userId")
    List<ReportEntity> getByUserId(String userId);

    @Query("SELECT * FROM reports WHERE status = :status")
    List<ReportEntity> getByStatus(String status);

    @Query("SELECT * FROM reports WHERE targetType = :targetType AND targetId = :targetId")
    List<ReportEntity> getByTarget(String targetType, String targetId);
}
