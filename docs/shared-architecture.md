# Shared Application Architecture

## Technology stack

- Java
- Android SDK
- AndroidX
- Material Design 3
- Room / SQLite
- Firebase Authentication
- Cloud Firestore

## Application layers

### UI Layer

Responsible for:

- Displaying data.
- Handling user interaction.
- Navigation.
- Input validation.
- Displaying loading states and errors.

Activities and fragments belong to the UI layer.

UI components should not access Room DAOs directly.

### Domain Layer

Contains:

- Domain models.
- Repository interfaces.
- Shared business logic.

Domain models must not depend on Room entities or
Android UI components.

### Data Layer

Responsible for:

- Local persistence.
- Remote data access.
- Model and entity conversion.
- Repository implementations.
- Data synchronization.

## Package structure

- data/local/database
- data/local/dao
- data/local/entity
- data/remote/auth
- data/remote/firestore
- data/repository
- data/sync
- domain/model
- domain/repository
- ui

New features should follow the existing package structure.

## Local data access

AppDatabase provides the shared Room database instance.

RepositoryProvider provides shared repository instances.

Repositories map domain models to Room entities.

Database operations must execute outside the main UI thread.

Changes to existing database tables require migrations.

## Remote data access

Firebase Authentication manages user authentication.

Firestore stores shared remote data.

Firestore collection names are defined in
FirestoreCollections.

Remote operations should be implemented in the data layer.

## Synchronization

CatalogSyncService handles catalog downloads from
Firestore into Room.

Each catalog synchronization uses a local transaction.

The synchronization order must respect entity dependencies.

User profiles are synchronized separately.

Inventory functionality requires local-first persistence
and synchronization of pending offline changes.

A failed remote request must not destroy valid local data.

## Authentication and authorization

AuthService provides authentication operations.

The application supports USER and ADMIN roles.

Administrator UI elements must not be displayed to
ordinary users.

Firestore Rules enforce actual remote permissions.

Firebase administrative credentials must not be committed.

Firestore Rules changes must be reviewed, tested and
published to the shared Firebase project.

Committing firestore.rules does not deploy the rules.

## Navigation

HomeActivity is the shared host for the main application.

The main navigation contains:

- HomeFragment
- SearchFragment
- MapFragment
- ListsFragment
- ProfileFragment

The navigation structure is introduced through the
shared-navigation feature.

Secondary forms and detail screens may use separate
activities or fragments.

Students must coordinate changes to shared navigation.

## Module communication

Modules communicate through shared domain models,
repositories and identifiers.

Recipe-related screens use recipeId.

User-related screens use userId.

Ingredient-related operations use ingredientId.

Shared entities must not be duplicated for individual
student modules.

Recipe scaling should use the selected serving count
without modifying the original stored recipe.

## UI conventions

- Use Material Design components.
- Prefer XML layouts for screen definitions.
- Store interface text in string resources.
- Use dp for spacing and layout dimensions.
- Use sp for text sizes.
- Support the shared application theme.
- Handle empty, loading, success and error states.

Final colors, typography and component styles must be
agreed upon by the team.

## Testing

Before opening a Pull Request:

- Build the application successfully.
- Test the implemented feature manually.
- Test relevant validation and error scenarios.
- Verify affected existing functionality.
- Add automated tests where appropriate.

Room schema changes must include migration verification.

Firestore Rules changes must include authorized and
unauthorized access scenarios.

## Shared component changes

Changes to the following components require team review:

- Domain models.
- Room entities and database migrations.
- Repository interfaces.
- Firestore collection structure.
- Firestore security rules.
- Authentication logic.
- Main navigation.
- Shared application theme.

## Known follow-up work

- Catalog deletion synchronization.
- Offline inventory write synchronization.
- Automated synchronization tests.
- Dedicated Firestore permissions for remaining features.
- Profile and recipe media management.
- Shared final visual design.
- Feature-specific validation and error handling.