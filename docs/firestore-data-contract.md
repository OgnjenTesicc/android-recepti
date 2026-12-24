# Firestore Data Contract

## Purpose

This document defines the shared Firestore data structure
and conventions used by all three students.

The existing domain models and FirestoreCollections class
are the starting point for implementation.

## General conventions

- Collection names use camelCase.
- Document fields use camelCase.
- Entity identifiers are strings.
- Document ID and the id field must match, except for
  username reservations and profile image documents.
- References to other entities are stored as their IDs.
- New entity IDs should be generated before local insertion.
- Enum values use their Java enum names.
- Date and time values use Unix epoch milliseconds.
- Durations are stored in minutes.
- Optional values may be null.
- Media is normally represented by URLs. Small profile images are
  an explicit exception (see User data).
- Changes to shared models must be agreed upon by the team.

## User data

| Collection | Model |
|---|---|
| users | User |
| publicProfiles | PublicProfile |
| usernames | Username reservation |
| profileImages | Compressed profile image |

Private user data must not be exposed through public profiles.
Region and biography are strings; region has a maximum of 80 characters
and biography 500. Region may be empty during registration but is
required when saving a profile edit. Biography is optional. Client
validation and Firestore Rules must enforce these constraints.

Profile images are stored in profileImages/{userId} as a single
Firestore bytes field named image. The Android client encodes a JPEG
with a maximum dimension of 512 pixels and a maximum size of 128 KiB.
The document ID is the user ID; no additional id field is stored.
Only verified users can read individual images, and only the verified
owner may create, replace or remove their image. Image listing is denied.
The existing profileImageUrl field is retained for compatibility but is
not used for these Firestore-backed avatars. A missing document means
that the default avatar is displayed.

Verified users can browse publicProfiles using queries limited to 20
results per request. Private users documents remain inaccessible to
other users.

Username reservations support login by username.
The current email lookup mechanism requires further privacy
review.

## Recipe data

| Collection | Model |
|---|---|
| recipes | Recipe |
| recipeIngredients | RecipeIngredient |
| recipeSteps | RecipeStep |

Relationships:

- Recipe.authorId references User.id.
- Recipe.mealTypeId references MealType.id.
- Recipe.dishTypeId references DishType.id.
- Recipe.dietTypeId references DietType.id.
- Recipe.originalRecipeId optionally references Recipe.id.
- RecipeIngredient.recipeId references Recipe.id.
- RecipeIngredient.ingredientId references Ingredient.id.
- RecipeStep.recipeId references Recipe.id.

Recipe steps are ordered by stepNumber.

Recipe modifications create a separate recipe linked to
the original recipe.

Allergens are determined from recipe ingredients and their
allergen relationships.

Recipe ratings are derived from the ratings collection.

The recipes collection currently represents published recipes; there
is no draft or removed status in the shared model. The profile recipe
count is a server-side count aggregation filtered by authorId. It is not
stored in the user profile, and local unpublished changes are excluded.
If moderation or drafts introduce a visibility/status field later,
update the count query and its access rules consistently with that change.

Recipe.authorRegionAtCreation is a snapshot of the author's region when
the recipe is created. Profile edits must not update existing recipes'
region snapshots. The recipe creation implementation must populate this
field and preserve it when editing existing recipes.

## Catalog data

| Collection | Model |
|---|---|
| mealTypes | MealType |
| dishTypes | DishType |
| dietTypes | DietType |
| ingredientCategories | IngredientCategory |
| ingredients | Ingredient |
| allergens | Allergen |
| ingredientAllergens | IngredientAllergen |

Relationships:

- Ingredient.categoryId references IngredientCategory.id.
- IngredientAllergen.ingredientId references Ingredient.id.
- IngredientAllergen.allergenId references Allergen.id.

Catalog synchronization downloads remote data into Room.

Catalog writes require dedicated administrator permissions
and validation.

Branded ingredient creation must have separate access and
validation rules where required by the specification.

## Social data

| Collection | Model |
|---|---|
| favorites | Favorite |
| ratings | Rating |
| comments | Comment |
| commentPhotos | CommentPhoto |

Relationships:

- Favorite.userId references User.id.
- Favorite.recipeId references Recipe.id.
- Rating.userId references User.id.
- Rating.recipeId references Recipe.id.
- Comment.userId references User.id.
- Comment.recipeId references Recipe.id.
- Comment.parentCommentId optionally references Comment.id.
- CommentPhoto.commentId references Comment.id.

A user can have at most one favorite record and one rating
record per recipe.

Ratings must be between 1 and 5.

Favorites are private to their owner.

## Inventory and shopping

| Collection | Model |
|---|---|
| userIngredients | UserIngredient |
| shoppingLists | ShoppingList |
| shoppingListItems | ShoppingListItem |

Relationships:

- UserIngredient.userId references User.id.
- UserIngredient.ingredientId references Ingredient.id.
- ShoppingList.userId references User.id.
- ShoppingListItem.shoppingListId references ShoppingList.id.
- ShoppingListItem.ingredientId references Ingredient.id.

Inventory and shopping data is private to its owner.

Inventory changes must be persisted locally before remote
synchronization, including when the device is offline.

Pending changes must survive application restarts.

Remote synchronization must not overwrite unsynchronized
local inventory changes.

## Administration

| Collection | Model |
|---|---|
| reports | Report |
| categoryProposals | CategoryProposal |

Users can access their own reports and proposals.

Administrators can process reports and category proposals.

Status changes must be validated and restricted by role.

## User activity

| Collection | Model |
|---|---|
| recentlyViewedRecipes | RecentlyViewedRecipe |
| recentlyCookedRecipes | RecentlyCookedRecipe |
| notifications | Notification |

These records belong to the corresponding user.

Users must not access the private activity records or
notifications of other users.

## Security

- Authentication is required for protected operations.
- Email verification is required for protected features.
- All client writes must be validated by Firestore Rules.
- Authorization must not depend only on UI visibility.
- Entity ownership must be validated.
- Administrator privileges must be validated remotely.
- Undeveloped collections remain inaccessible until their
  dedicated security rules are implemented.

## Synchronization

Firestore is the shared remote data source.

Room provides local persistence.

Read-only catalog synchronization currently supports
inserting and updating local records.

Deletion synchronization, offline write synchronization,
conflict resolution and synchronization retry policies
require further implementation.

## Implementation guidelines

UI code should not directly perform Room database operations.

Local database operations must run on background threads.

Shared collection names must be taken from
FirestoreCollections instead of hardcoded strings.

Database schema changes require appropriate Room migrations.

Firestore schema and security rule changes must be reviewed
by the team before merging.
