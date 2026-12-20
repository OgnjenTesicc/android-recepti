package com.example.androidrecepti.data.sync;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.example.androidrecepti.data.local.database.AppDatabase;
import com.example.androidrecepti.data.remote.firestore.FirestoreCatalogManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreCollections;
import com.example.androidrecepti.data.remote.firestore.FirestoreListCallback;
import com.example.androidrecepti.data.repository.RepositoryProvider;
import com.example.androidrecepti.domain.model.MealType;
import com.example.androidrecepti.domain.repository.CatalogRepository;
import com.example.androidrecepti.domain.model.DishType;
import com.example.androidrecepti.domain.model.DietType;
import com.example.androidrecepti.domain.model.Allergen;
import com.example.androidrecepti.domain.model.IngredientCategory;
import com.example.androidrecepti.domain.model.Ingredient;
import com.example.androidrecepti.domain.model.IngredientAllergen;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Function;

public class CatalogSyncService {

    private final AppDatabase database;
    private final RepositoryProvider repositories;
    private final FirestoreCatalogManager firestoreCatalogManager;

    private static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    public CatalogSyncService(Context context) {

        database = AppDatabase.getInstance(context);

        repositories = RepositoryProvider.getInstance(context);

        firestoreCatalogManager = new FirestoreCatalogManager();
    }

    private <T> void syncCollection(
            String collectionName,
            Class<T> modelClass,
            CatalogRepository<T> repository,
            Function<T, String> idExtractor,
            SyncCallback callback) {

        firestoreCatalogManager.getAll(
                collectionName,
                modelClass,
                new FirestoreListCallback<T>() {

                    @Override
                    public void onSuccess(List<T> items) {

                        executor.execute(() -> {

                            try {

                                database.runInTransaction(() -> {

                                    for (T item : items) {

                                        String id = idExtractor.apply(item);

                                        if (id == null || id.isEmpty()) {
                                            throw new IllegalStateException(
                                                    "Neispravan ID."
                                            );
                                        }

                                        if (repository.getById(id) == null) {
                                            repository.insert(item);
                                        } else {
                                            repository.update(item);
                                        }
                                    }
                                });

                                mainHandler.post(callback::onSuccess);

                            } catch (Exception e) {

                                mainHandler.post(() ->
                                        callback.onFailure(e));
                            }
                        });
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        mainHandler.post(() ->
                                callback.onFailure(exception));
                    }
                });
    }

    public void syncMealTypes(SyncCallback callback) {

        syncCollection(
                FirestoreCollections.MEAL_TYPES,
                MealType.class,
                repositories.getMealTypeRepository(),
                MealType::getId,
                callback
        );
    }

    public void syncDishTypes(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.DISH_TYPES,
                DishType.class,
                repositories.getDishTypeRepository(),
                DishType::getId,
                callback
        );
    }

    public void syncDietTypes(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.DIET_TYPES,
                DietType.class,
                repositories.getDietTypeRepository(),
                DietType::getId,
                callback
        );
    }

    public void syncAllergens(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.ALLERGENS,
                Allergen.class,
                repositories.getAllergenRepository(),
                Allergen::getId,
                callback
        );
    }

    public void syncIngredientCategories(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.INGREDIENT_CATEGORIES,
                IngredientCategory.class,
                repositories.getIngredientCategoryRepository(),
                IngredientCategory::getId,
                callback
        );
    }

    public void syncIngredients(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.INGREDIENTS,
                Ingredient.class,
                repositories.getIngredientRepository(),
                Ingredient::getId,
                callback
        );
    }

    public void syncIngredientAllergens(SyncCallback callback) {
        syncCollection(
                FirestoreCollections.INGREDIENT_ALLERGENS,
                IngredientAllergen.class,
                repositories.getIngredientAllergenRepository(),
                IngredientAllergen::getId,
                callback
        );
    }

    public void syncAllCatalogs(SyncCallback callback) {
        List<Consumer<SyncCallback>> tasks = Arrays.asList(
                this::syncMealTypes,
                this::syncDishTypes,
                this::syncDietTypes,
                this::syncAllergens,
                this::syncIngredientCategories,
                this::syncIngredients,
                this::syncIngredientAllergens
        );

        syncNext(tasks, 0, callback);
    }

    private void syncNext(
            List<Consumer<SyncCallback>> tasks,
            int index,
            SyncCallback callback
    ) {
        if (index >= tasks.size()) {
            callback.onSuccess();
            return;
        }

        tasks.get(index).accept(new SyncCallback() {
            @Override
            public void onSuccess() {
                syncNext(tasks, index + 1, callback);
            }

            @Override
            public void onFailure(Exception exception) {
                callback.onFailure(exception);
            }
        });
    }
}