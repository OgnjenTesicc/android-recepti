package com.example.androidrecepti.data.repository;

import android.content.Context;

import com.example.androidrecepti.data.local.database.AppDatabase;

public class RepositoryProvider {

    private static RepositoryProvider instance;

    private final IngredientRepositoryImpl ingredientRepository;
    private final UserRepositoryImpl userRepository;
    private final RecipeRepositoryImpl recipeRepository;
    private final RecipeIngredientRepositoryImpl recipeIngredientRepository;
    private final RecipeStepRepositoryImpl recipeStepRepository;
    private final MealTypeRepositoryImpl mealTypeRepository;
    private final DishTypeRepositoryImpl dishTypeRepository;
    private final DietTypeRepositoryImpl dietTypeRepository;
    private final IngredientCategoryRepositoryImpl ingredientCategoryRepository;
    private final AllergenRepositoryImpl allergenRepository;
    private final IngredientAllergenRepositoryImpl ingredientAllergenRepository;
    private final UserIngredientRepositoryImpl userIngredientRepository;
    private final ShoppingListRepositoryImpl shoppingListRepository;
    private final ShoppingListItemRepositoryImpl shoppingListItemRepository;
    private final FavoriteRepositoryImpl favoriteRepository;
    private final RatingRepositoryImpl ratingRepository;
    private final CommentRepositoryImpl commentRepository;
    private final CommentPhotoRepositoryImpl commentPhotoRepository;
    private final CategoryProposalRepositoryImpl categoryProposalRepository;
    private final ReportRepositoryImpl reportRepository;
    private final RecentlyViewedRecipeRepositoryImpl recentlyViewedRecipeRepository;
    private final RecentlyCookedRecipeRepositoryImpl recentlyCookedRecipeRepository;
    private final NotificationRepositoryImpl notificationRepository;

    private RepositoryProvider(AppDatabase database) {

        ingredientRepository = new IngredientRepositoryImpl(database.ingredientDao());
        userRepository = new UserRepositoryImpl(database.userDao());
        recipeRepository = new RecipeRepositoryImpl(database.recipeDao());
        recipeIngredientRepository = new RecipeIngredientRepositoryImpl(database.recipeIngredientDao());
        recipeStepRepository = new RecipeStepRepositoryImpl(database.recipeStepDao());
        mealTypeRepository = new MealTypeRepositoryImpl(database.mealTypeDao());
        dishTypeRepository = new DishTypeRepositoryImpl(database.dishTypeDao());
        dietTypeRepository = new DietTypeRepositoryImpl(database.dietTypeDao());
        ingredientCategoryRepository = new IngredientCategoryRepositoryImpl(database.ingredientCategoryDao());
        allergenRepository = new AllergenRepositoryImpl(database.allergenDao());
        ingredientAllergenRepository = new IngredientAllergenRepositoryImpl(database.ingredientAllergenDao());
        userIngredientRepository = new UserIngredientRepositoryImpl(database.userIngredientDao());
        shoppingListRepository = new ShoppingListRepositoryImpl(database.shoppingListDao());
        shoppingListItemRepository = new ShoppingListItemRepositoryImpl(database.shoppingListItemDao());
        favoriteRepository = new FavoriteRepositoryImpl(database.favoriteDao());
        ratingRepository = new RatingRepositoryImpl(database.ratingDao());
        commentRepository = new CommentRepositoryImpl(database.commentDao());
        commentPhotoRepository = new CommentPhotoRepositoryImpl(database.commentPhotoDao());
        categoryProposalRepository = new CategoryProposalRepositoryImpl(database.categoryProposalDao());
        reportRepository = new ReportRepositoryImpl(database.reportDao());
        recentlyViewedRecipeRepository = new RecentlyViewedRecipeRepositoryImpl(database.recentlyViewedRecipeDao());
        recentlyCookedRecipeRepository = new RecentlyCookedRecipeRepositoryImpl(database.recentlyCookedRecipeDao());
        notificationRepository = new NotificationRepositoryImpl(database.notificationDao());
    }

    public static synchronized RepositoryProvider getInstance(Context context) {

        if (instance == null) {
            AppDatabase database = AppDatabase.getInstance(context);
            instance = new RepositoryProvider(database);
        }

        return instance;
    }

    public IngredientRepositoryImpl getIngredientRepository() {
        return ingredientRepository;
    }

    public UserRepositoryImpl getUserRepository() {
        return userRepository;
    }

    public RecipeRepositoryImpl getRecipeRepository() {
        return recipeRepository;
    }

    public RecipeIngredientRepositoryImpl getRecipeIngredientRepository() {
        return recipeIngredientRepository;
    }

    public RecipeStepRepositoryImpl getRecipeStepRepository() {
        return recipeStepRepository;
    }

    public MealTypeRepositoryImpl getMealTypeRepository() {
        return mealTypeRepository;
    }

    public DishTypeRepositoryImpl getDishTypeRepository() {
        return dishTypeRepository;
    }

    public DietTypeRepositoryImpl getDietTypeRepository() {
        return dietTypeRepository;
    }

    public IngredientCategoryRepositoryImpl getIngredientCategoryRepository() {
        return ingredientCategoryRepository;
    }

    public AllergenRepositoryImpl getAllergenRepository() {
        return allergenRepository;
    }

    public IngredientAllergenRepositoryImpl getIngredientAllergenRepository() {
        return ingredientAllergenRepository;
    }

    public UserIngredientRepositoryImpl getUserIngredientRepository() {
        return userIngredientRepository;
    }

    public ShoppingListRepositoryImpl getShoppingListRepository() {
        return shoppingListRepository;
    }

    public ShoppingListItemRepositoryImpl getShoppingListItemRepository() {
        return shoppingListItemRepository;
    }

    public FavoriteRepositoryImpl getFavoriteRepository() {
        return favoriteRepository;
    }

    public RatingRepositoryImpl getRatingRepository() {
        return ratingRepository;
    }

    public CommentRepositoryImpl getCommentRepository() {
        return commentRepository;
    }

    public CommentPhotoRepositoryImpl getCommentPhotoRepository() {
        return commentPhotoRepository;
    }

    public CategoryProposalRepositoryImpl getCategoryProposalRepository() {
        return categoryProposalRepository;
    }

    public ReportRepositoryImpl getReportRepository() {
        return reportRepository;
    }

    public RecentlyViewedRecipeRepositoryImpl getRecentlyViewedRecipeRepository() {
        return recentlyViewedRecipeRepository;
    }

    public RecentlyCookedRecipeRepositoryImpl getRecentlyCookedRecipeRepository() {
        return recentlyCookedRecipeRepository;
    }

    public NotificationRepositoryImpl getNotificationRepository() {
        return notificationRepository;
    }
}