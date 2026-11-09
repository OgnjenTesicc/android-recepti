package com.example.androidrecepti.data.local.entity;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.annotation.NonNull;

@Entity(tableName = "recipes")
public class RecipeEntity {
    @PrimaryKey
    @NonNull
    private String id;
    @NonNull
    private String name;
    @NonNull
    private String authorId;
    private String authorRegionAtCreation;

    @NonNull
    private String mealTypeId;

    @NonNull
    private String dishTypeId;
    private String dietTypeId;
    private int servings;
    private int totalPreparationTimeMinutes;
    private String mainImageUrl;
    private String story;
    private String originCountry;
    private String originRegion;
    private String originCity;
    private String originalRecipeId;
    private String modificationExplanation;
    private String imageUrls;
    private String videoUrl;
    private long createdAt;
    private long updatedAt;

    public RecipeEntity(){}

    @NonNull
    public String getId() {
        return id;
    }

    public void setId(@NonNull String id) {
        this.id = id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }
    @NonNull
    public String getAuthorId() {
        return authorId;
    }

    public void setAuthorId(@NonNull String authorId) {
        this.authorId = authorId;
    }

    public String getAuthorRegionAtCreation() {
        return authorRegionAtCreation;
    }

    public void setAuthorRegionAtCreation(String authorRegionAtCreation) {
        this.authorRegionAtCreation = authorRegionAtCreation;
    }
    @NonNull
    public String getMealTypeId() {
        return mealTypeId;
    }

    public void setMealTypeId(@NonNull String mealTypeId) {
        this.mealTypeId = mealTypeId;
    }
    @NonNull
    public String getDishTypeId() {
        return dishTypeId;
    }

    public void setDishTypeId(@NonNull String dishTypeId) {
        this.dishTypeId = dishTypeId;
    }

    public String getDietTypeId() {
        return dietTypeId;
    }

    public void setDietTypeId(String dietTypeId) {
        this.dietTypeId = dietTypeId;
    }

    public int getServings() {
        return servings;
    }

    public void setServings(int servings) {
        this.servings = servings;
    }

    public int getTotalPreparationTimeMinutes() {
        return totalPreparationTimeMinutes;
    }

    public void setTotalPreparationTimeMinutes(int totalPreparationTimeMinutes) {
        this.totalPreparationTimeMinutes = totalPreparationTimeMinutes;
    }

    public String getMainImageUrl() {
        return mainImageUrl;
    }

    public void setMainImageUrl(String mainImageUrl) {
        this.mainImageUrl = mainImageUrl;
    }

    public String getStory() {
        return story;
    }

    public void setStory(String story) {
        this.story = story;
    }

    public String getOriginCountry() {
        return originCountry;
    }

    public void setOriginCountry(String originCountry) {
        this.originCountry = originCountry;
    }

    public String getOriginRegion() {
        return originRegion;
    }

    public void setOriginRegion(String originRegion) {
        this.originRegion = originRegion;
    }

    public String getOriginCity() {
        return originCity;
    }

    public void setOriginCity(String originCity) {
        this.originCity = originCity;
    }

    public String getOriginalRecipeId() {
        return originalRecipeId;
    }

    public void setOriginalRecipeId(String originalRecipeId) {
        this.originalRecipeId = originalRecipeId;
    }

    public String getModificationExplanation() {
        return modificationExplanation;
    }

    public void setModificationExplanation(String modificationExplanation) {
        this.modificationExplanation = modificationExplanation;
    }

    public String getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(String imageUrls) {
        this.imageUrls = imageUrls;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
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
