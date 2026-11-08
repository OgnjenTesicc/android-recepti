package com.example.androidrecepti.data.local.entity;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;
@Entity(tableName = "shopping_lists")
public class ShoppingListEntity {
    @PrimaryKey
    @NonNull
    private String id;
    private String userId;
    private String name;
    private long createdAt;
    private Long plannedPurchaseDateTime;
    private boolean persistent;
    private boolean archived;
    public ShoppingListEntity(){}

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public Long getPlannedPurchaseDateTime() {
        return plannedPurchaseDateTime;
    }

    public void setPlannedPurchaseDateTime(Long plannedPurchaseDateTime) {
        this.plannedPurchaseDateTime = plannedPurchaseDateTime;
    }

    public boolean isPersistent() {
        return persistent;
    }

    public void setPersistent(boolean persistent) {
        this.persistent = persistent;
    }

    public boolean isArchived() {
        return archived;
    }

    public void setArchived(boolean archived) {
        this.archived = archived;
    }
}
