package com.example.androidrecepti.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Index;

@Entity(
        tableName = "recipe_steps",
        indices = {
                @Index(value = {"recipeId", "stepNumber"}, unique = true)
        }
)public class RecipeStepEntity {

    @PrimaryKey
    @NonNull
    private String id;

    @NonNull
    private String recipeId;

    private int stepNumber;

    @NonNull
    private String title;

    @NonNull
    private String description;

    private String imageUrls;

    @NonNull
    private String preparationType;

    private Integer durationMinutes;

    public RecipeStepEntity() {
    }

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(@NonNull String recipeId) {
        this.recipeId = recipeId;
    }

    public int getStepNumber() {
        return stepNumber;
    }

    public void setStepNumber(int stepNumber) {
        this.stepNumber = stepNumber;
    }

    @NonNull
    public String getTitle() {
        return title;
    }

    public void setTitle(@NonNull String title) {
        this.title = title;
    }

    @NonNull
    public String getDescription() {
        return description;
    }

    public void setDescription(@NonNull String description) {
        this.description = description;
    }

    public String getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(String imageUrls) {
        this.imageUrls = imageUrls;
    }

    @NonNull
    public String getPreparationType() {
        return preparationType;
    }

    public void setPreparationType(@NonNull String preparationType) {
        this.preparationType = preparationType;
    }

    public Integer getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(Integer durationMinutes) {
        this.durationMinutes = durationMinutes;
    }
}