package com.example.androidrecepti.data.local.database;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;
import com.example.androidrecepti.data.local.entity.IngredientEntity;
import com.example.androidrecepti.data.local.entity.RecipeEntity;
import com.example.androidrecepti.data.local.entity.RecipeIngredientEntity;
import com.example.androidrecepti.data.local.entity.RecipeStepEntity;
import com.example.androidrecepti.data.local.entity.MealTypeEntity;
import com.example.androidrecepti.data.local.entity.DishTypeEntity;
import com.example.androidrecepti.data.local.entity.DietTypeEntity;
import com.example.androidrecepti.data.local.entity.IngredientCategoryEntity;
import com.example.androidrecepti.data.local.entity.AllergenEntity;
import com.example.androidrecepti.data.local.entity.IngredientAllergenEntity;
import com.example.androidrecepti.data.local.entity.UserIngredientEntity;
import com.example.androidrecepti.data.local.entity.ShoppingListEntity;
import com.example.androidrecepti.data.local.entity.ShoppingListItemEntity;
import com.example.androidrecepti.data.local.entity.FavoriteEntity;
import com.example.androidrecepti.data.local.entity.RatingEntity;
import com.example.androidrecepti.data.local.entity.CommentEntity;
import com.example.androidrecepti.data.local.entity.CommentPhotoEntity;
import com.example.androidrecepti.data.local.entity.CategoryProposalEntity;
import com.example.androidrecepti.data.local.entity.ReportEntity;
import com.example.androidrecepti.data.local.entity.RecentlyViewedRecipeEntity;
import com.example.androidrecepti.data.local.entity.RecentlyCookedRecipeEntity;
import com.example.androidrecepti.data.local.entity.NotificationEntity;
import com.example.androidrecepti.data.local.entity.UserEntity;

import com.example.androidrecepti.data.local.dao.IngredientDao;
import com.example.androidrecepti.data.local.dao.UserDao;
import com.example.androidrecepti.data.local.dao.RecipeDao;
import com.example.androidrecepti.data.local.dao.RecipeIngredientDao;
import com.example.androidrecepti.data.local.dao.RecipeStepDao;
import com.example.androidrecepti.data.local.dao.MealTypeDao;
import com.example.androidrecepti.data.local.dao.DishTypeDao;
import com.example.androidrecepti.data.local.dao.DietTypeDao;
import com.example.androidrecepti.data.local.dao.IngredientCategoryDao;
import com.example.androidrecepti.data.local.dao.AllergenDao;
import com.example.androidrecepti.data.local.dao.IngredientAllergenDao;
import com.example.androidrecepti.data.local.dao.UserIngredientDao;
import com.example.androidrecepti.data.local.dao.ShoppingListDao;
import com.example.androidrecepti.data.local.dao.ShoppingListItemDao;
import com.example.androidrecepti.data.local.dao.FavoriteDao;
import com.example.androidrecepti.data.local.dao.RatingDao;
import com.example.androidrecepti.data.local.dao.CommentDao;
import com.example.androidrecepti.data.local.dao.CommentPhotoDao;
import com.example.androidrecepti.data.local.dao.CategoryProposalDao;
import com.example.androidrecepti.data.local.dao.ReportDao;
import com.example.androidrecepti.data.local.dao.RecentlyViewedRecipeDao;
import com.example.androidrecepti.data.local.dao.RecentlyCookedRecipeDao;
import com.example.androidrecepti.data.local.dao.NotificationDao;
import androidx.room.TypeConverters;
@TypeConverters(Converters.class)
@Database(
        entities = {
                IngredientEntity.class,
                UserEntity.class,
                RecipeEntity.class,
                RecipeIngredientEntity.class,
                RecipeStepEntity.class,
                MealTypeEntity.class,
                DishTypeEntity.class,
                DietTypeEntity.class,
                IngredientCategoryEntity.class,
                AllergenEntity.class,
                IngredientAllergenEntity.class,
                UserIngredientEntity.class,
                ShoppingListEntity.class,
                ShoppingListItemEntity.class,
                FavoriteEntity.class,
                RatingEntity.class,
                CommentEntity.class,
                CommentPhotoEntity.class,
                CategoryProposalEntity.class,
                ReportEntity.class,
                RecentlyViewedRecipeEntity.class,
                RecentlyCookedRecipeEntity.class,
                NotificationEntity.class
        },
        version = 1,
        exportSchema = false
)

public abstract class AppDatabase extends RoomDatabase{
    public abstract IngredientDao ingredientDao();

    public abstract UserDao userDao();

    public abstract RecipeDao recipeDao();

    public abstract RecipeIngredientDao recipeIngredientDao();

    public abstract RecipeStepDao recipeStepDao();

    public abstract MealTypeDao mealTypeDao();

    public abstract DishTypeDao dishTypeDao();

    public abstract DietTypeDao dietTypeDao();

    public abstract IngredientCategoryDao ingredientCategoryDao();

    public abstract AllergenDao allergenDao();

    public abstract IngredientAllergenDao ingredientAllergenDao();

    public abstract UserIngredientDao userIngredientDao();

    public abstract ShoppingListDao shoppingListDao();

    public abstract ShoppingListItemDao shoppingListItemDao();

    public abstract FavoriteDao favoriteDao();

    public abstract RatingDao ratingDao();

    public abstract CommentDao commentDao();

    public abstract CommentPhotoDao commentPhotoDao();

    public abstract CategoryProposalDao categoryProposalDao();

    public abstract ReportDao reportDao();

    public abstract RecentlyViewedRecipeDao recentlyViewedRecipeDao();

    public abstract RecentlyCookedRecipeDao recentlyCookedRecipeDao();

    public abstract NotificationDao notificationDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "recepti_database"
            ).build();
        }

        return instance;
    }
}
