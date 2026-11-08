package com.example.androidrecepti.data.local.dao;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Delete;
import androidx.room.Query;
import com.example.androidrecepti.data.local.entity.CategoryProposalEntity;
import java.util.List;

@Dao
public interface CategoryProposalDao {
    @Insert
    void insert(CategoryProposalEntity proposal);

    @Update
    void update(CategoryProposalEntity proposal);

    @Delete
    void delete(CategoryProposalEntity proposal);

    @Query("SELECT * FROM category_proposals")
    List<CategoryProposalEntity> getAll();

    @Query("SELECT * FROM category_proposals WHERE id = :id")
    CategoryProposalEntity getById(String id);

    @Query("SELECT * FROM category_proposals WHERE userId = :userId")
    List<CategoryProposalEntity> getByUserId(String userId);

    @Query("SELECT * FROM category_proposals WHERE status = :status")
    List<CategoryProposalEntity> getByStatus(String status);
}
