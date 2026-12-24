package com.example.androidrecepti.data.remote.firestore;

public final class FirestoreCollections {

    private FirestoreCollections() {
    }

    // Users
    public static final String USERS = "users";
    public static final String USERNAMES = "usernames";
    public static final String PUBLIC_PROFILES = "publicProfiles";
    public static final String PROFILE_IMAGES = "profileImages";

    // Recipes
    public static final String RECIPES = "recipes";
    public static final String RECIPE_INGREDIENTS = "recipeIngredients";
    public static final String RECIPE_STEPS = "recipeSteps";

    // Types
    public static final String MEAL_TYPES = "mealTypes";
    public static final String DISH_TYPES = "dishTypes";
    public static final String DIET_TYPES = "dietTypes";

    // Ingredients
    public static final String INGREDIENTS = "ingredients";
    public static final String INGREDIENT_CATEGORIES = "ingredientCategories";

    // Allergens
    public static final String ALLERGENS = "allergens";
    public static final String INGREDIENT_ALLERGENS = "ingredientAllergens";

    // Social features
    public static final String FAVORITES = "favorites";
    public static final String RATINGS = "ratings";
    public static final String COMMENTS = "comments";
    public static final String COMMENT_PHOTOS = "commentPhotos";

    // Inventory
    public static final String USER_INGREDIENTS = "userIngredients";

    // Shopping
    public static final String SHOPPING_LISTS = "shoppingLists";
    public static final String SHOPPING_LIST_ITEMS = "shoppingListItems";

    // Administration
    public static final String REPORTS = "reports";
    public static final String CATEGORY_PROPOSALS = "categoryProposals";

    // User activity
    public static final String RECENTLY_VIEWED_RECIPES = "recentlyViewedRecipes";
    public static final String RECENTLY_COOKED_RECIPES = "recentlyCookedRecipes";

    // Notifications
    public static final String NOTIFICATIONS = "notifications";
}
