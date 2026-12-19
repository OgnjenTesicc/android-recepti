# Android Recepti

Timski projekat iz predmeta Mobilne aplikacije,
FTN Novi Sad – Softversko inženjerstvo i informacione
tehnologije (SIIT), 2026/2027.

## Technologies

- Java
- Android Studio
- Android SDK 37 (minimum SDK 24)
- Gradle 9.6.0
- Material Design 3
- Room / SQLite
- Firebase Authentication
- Firebase Cloud Firestore

## Architecture

The application is organized into three layers:

- UI Layer – user interface and interaction
- Domain Layer – domain models and repository interfaces
- Data Layer – local and remote data access

## Project structure

```text
app/src/main/java/com/example/androidrecepti/
├── data/
│   ├── local/
│   │   ├── dao/
│   │   ├── database/
│   │   └── entity/
│   ├── remote/
│   └── repository/
├── domain/
│   ├── model/
│   └── repository/
└── ui/
```

## Project setup

1. Clone the repository.
2. Switch to the develop branch.
3. Open the project in Android Studio.
4. Install the required Android SDK and Gradle JDK.
5. Synchronize the project with Gradle.
6. Create an Android emulator or connect a physical device.
7. Run the application.

## Firebase configuration

The application uses Firebase Authentication and
Cloud Firestore.

The Firebase configuration file must be available at:

app/google-services.json

All team members should use the agreed Firebase project.
Firebase administrative credentials must not be committed.

## Git workflow

- main – stable application versions
- develop – shared development branch
- feature branches – individual functionalities
- chore branches – project configuration and maintenance
- fix branches – bug fixes

Every new functionality must be developed on a separate
branch created from develop.

### Branch naming examples

- s1-1-authentication
- s1-2-user-profile
- s2-6-recipe-search
- s3-7-home-page
- chore/shared-project-setup

### Development process

1. Update the local develop branch.
2. Create a new branch for the assigned functionality.
3. Implement and test the functionality.
4. Create meaningful commits.
5. Push the branch to GitHub.
6. Open a Pull Request targeting develop.
7. Review and merge the Pull Request.

Direct development on main and develop is not allowed.

## Team responsibilities

The functional responsibilities of each student follow
the official project specification.