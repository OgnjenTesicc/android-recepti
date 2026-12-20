package com.example.androidrecepti.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.ColumnInfo;

@Entity(tableName = "ingredients")
public class IngredientEntity {

    @PrimaryKey
    @NonNull
    private String id;

    @NonNull
    private String name;

    @NonNull
    private String categoryId;

    @NonNull
    private String defaultUnit;

    @NonNull
    private String type;

    private String brand;
    private String barcode;

    @ColumnInfo(defaultValue = "0")
    private boolean quantityOptional;
    public IngredientEntity() {
    }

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
    public String getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(@NonNull String categoryId) {
        this.categoryId = categoryId;
    }

    @NonNull
    public String getDefaultUnit() {
        return defaultUnit;
    }

    public void setDefaultUnit(@NonNull String defaultUnit) {
        this.defaultUnit = defaultUnit;
    }

    @NonNull
    public String getType() {
        return type;
    }

    public void setType(@NonNull String type) {
        this.type = type;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public boolean isQuantityOptional() {
        return quantityOptional;
    }

    public void setQuantityOptional(boolean quantityOptional) {
        this.quantityOptional = quantityOptional;
    }
}