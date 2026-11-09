package com.example.androidrecepti.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "category_proposals")
public class CategoryProposalEntity {

    @PrimaryKey
    @NonNull
    private String id;

    @NonNull
    private String userId;

    private String targetIngredientId;

    @NonNull
    private String proposedName;

    private String explanation;

    @NonNull
    private String status;

    private String adminResponse;
    private long createdAt;
    private long updatedAt;

    public CategoryProposalEntity() {
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getUserId() {
        return userId;
    }

    public void setUserId(@NonNull String userId) {
        this.userId = userId;
    }

    public String getTargetIngredientId() {
        return targetIngredientId;
    }

    public void setTargetIngredientId(String targetIngredientId) {
        this.targetIngredientId = targetIngredientId;
    }

    @NonNull
    public String getProposedName() {
        return proposedName;
    }

    public void setProposedName(@NonNull String proposedName) {
        this.proposedName = proposedName;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    @NonNull
    public String getStatus() {
        return status;
    }

    public void setStatus(@NonNull String status) {
        this.status = status;
    }

    public String getAdminResponse() {
        return adminResponse;
    }

    public void setAdminResponse(String adminResponse) {
        this.adminResponse = adminResponse;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }
}