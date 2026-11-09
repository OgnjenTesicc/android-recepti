package com.example.androidrecepti.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reports")
public class ReportEntity {

    @PrimaryKey
    @NonNull
    private String id;

    @NonNull
    private String reporterUserId;

    @NonNull
    private String targetType;

    @NonNull
    private String targetId;

    private String recipeId;

    @NonNull
    private String reason;

    @NonNull
    private String status;

    private String adminReason;
    private Long createdAt;
    private Long updatedAt;

    public ReportEntity() {
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getReporterUserId() {
        return reporterUserId;
    }

    public void setReporterUserId(@NonNull String reporterUserId) {
        this.reporterUserId = reporterUserId;
    }

    @NonNull
    public String getTargetType() {
        return targetType;
    }

    public void setTargetType(@NonNull String targetType) {
        this.targetType = targetType;
    }

    @NonNull
    public String getTargetId() {
        return targetId;
    }

    public void setTargetId(@NonNull String targetId) {
        this.targetId = targetId;
    }

    public String getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(String recipeId) {
        this.recipeId = recipeId;
    }

    @NonNull
    public String getReason() {
        return reason;
    }

    public void setReason(@NonNull String reason) {
        this.reason = reason;
    }

    @NonNull
    public String getStatus() {
        return status;
    }

    public void setStatus(@NonNull String status) {
        this.status = status;
    }

    public String getAdminReason() {
        return adminReason;
    }

    public void setAdminReason(String adminReason) {
        this.adminReason = adminReason;
    }

    public Long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Long createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Long updatedAt) {
        this.updatedAt = updatedAt;
    }
}