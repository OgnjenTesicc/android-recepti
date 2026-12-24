
package com.example.androidrecepti.data.remote.auth;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.example.androidrecepti.data.repository.RepositoryProvider;
import com.example.androidrecepti.data.remote.firestore.FirestoreUsernameManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.data.remote.firestore.UsernameEmailCallback;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.example.androidrecepti.domain.repository.UserRepository;
import com.example.androidrecepti.domain.validation.PasswordPolicy;
import com.example.androidrecepti.domain.validation.ProfilePolicy;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import com.google.firebase.auth.FirebaseUser;
import com.example.androidrecepti.data.remote.firestore.UserRoleCallback;

public class AuthService {

    private final FirebaseAuthManager firebaseAuthManager;
    private final UserRepository userRepository;

    private final ExecutorService executorService =
            Executors.newSingleThreadExecutor();

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private final FirestoreUsernameManager usernameManager;
    private final FirestoreUserManager firestoreUserManager;

    public AuthService(Context context) {

        firebaseAuthManager = new FirebaseAuthManager();
        usernameManager = new FirestoreUsernameManager();
        firestoreUserManager = new FirestoreUserManager();

        userRepository = RepositoryProvider
                .getInstance(context)
                .getUserRepository();
    }

    public void register(String username, String email, String password,
                         String region, String bio,
                         FirebaseAuthCallback callback) {

        executorService.execute(() -> {

            String cleanUsername = username == null ? null : username.trim();
            String cleanEmail = email == null ? null : email.trim();
            String cleanRegion = ProfilePolicy.normalize(region);
            String cleanBio = ProfilePolicy.normalize(bio);

            if (!isValidUsername(cleanUsername)) {
                mainHandler.post(() ->
                        callback.onFailure(
                                new Exception("Korisničko ime mora imati 3-20 karaktera i sadržati samo slova, brojeve i donju crtu.")
                        )
                );
                return;
            }

            if (!isValidEmail(cleanEmail)) {
                mainHandler.post(() ->
                        callback.onFailure(
                                new Exception("Email adresa nije ispravnog formata.")
                        )
                );
                return;
            }

            if (!PasswordPolicy.isValid(password)) {
                mainHandler.post(() ->
                        callback.onFailure(
                                new Exception(PasswordPolicy.REQUIREMENTS)
                        )
                );
                return;
            }

            if (!ProfilePolicy.isValidRegion(cleanRegion, false)) {
                mainHandler.post(() -> callback.onFailure(
                        new Exception("Region može sadržati najviše 80 znakova u jednom redu.")));
                return;
            }

            if (!ProfilePolicy.isValidBio(cleanBio)) {
                mainHandler.post(() -> callback.onFailure(
                        new Exception("Biografija može sadržati najviše 500 znakova.")));
                return;
            }

            User existingUser =
                    userRepository.getByUsername(cleanUsername);

            if (existingUser != null) {
                mainHandler.post(() ->
                        callback.onFailure(
                                new Exception("Korisničko ime je već zauzeto.")
                        )
                );
                return;
            }

            firebaseAuthManager.register(cleanEmail, password,
                    new FirebaseAuthCallback() {

                        @Override
                        public void onSuccess() {

                            firebaseAuthManager.sendEmailVerification(
                                    new FirebaseAuthCallback() {

                                        @Override
                                        public void onSuccess() {

                                            String userId = firebaseAuthManager
                                                    .getFirebaseAuth()
                                                    .getCurrentUser()
                                                    .getUid();

                                            usernameManager.reserveUsername(
                                                    cleanUsername,
                                                    cleanEmail,
                                                    userId,
                                                    new FirebaseAuthCallback() {

                                                        @Override
                                                        public void onSuccess() {

                                                            User user = new User(
                                                                    userId,
                                                                    cleanUsername,
                                                                    cleanEmail,
                                                                    UserRole.USER,
                                                                    null,
                                                                    cleanRegion,
                                                                    cleanBio
                                                            );

                                                            saveRegisteredUser(
                                                                    user,
                                                                    cleanUsername,
                                                                    userId,
                                                                    callback
                                                            );
                                                        }

                                                        @Override
                                                        public void onFailure(Exception exception) {

                                                            firebaseAuthManager.deleteCurrentUser(
                                                                    new FirebaseAuthCallback() {

                                                                        @Override
                                                                        public void onSuccess() {
                                                                            mainHandler.post(() ->
                                                                                    callback.onFailure(exception)
                                                                            );
                                                                        }

                                                                        @Override
                                                                        public void onFailure(Exception deleteException) {
                                                                            mainHandler.post(() ->
                                                                                    callback.onFailure(
                                                                                            new Exception("Rezervacija korisničkog imena nije uspela, a brisanje Firebase naloga takođe nije uspelo.")
                                                                                    )
                                                                            );
                                                                        }
                                                                    }
                                                            );
                                                        }
                                                    }
                                            );
                                        }

                                        @Override
                                        public void onFailure(Exception exception) {

                                            firebaseAuthManager.deleteCurrentUser(
                                                    new FirebaseAuthCallback() {

                                                        @Override
                                                        public void onSuccess() {
                                                            mainHandler.post(() ->
                                                                    callback.onFailure(exception)
                                                            );
                                                        }

                                                        @Override
                                                        public void onFailure(Exception deleteException) {
                                                            mainHandler.post(() ->
                                                                    callback.onFailure(
                                                                            new Exception("Slanje aktivacionog emaila nije uspelo, a brisanje Firebase naloga takođe nije uspelo.")
                                                                    )
                                                            );
                                                        }
                                                    }
                                            );
                                        }
                                    }
                            );
                        }

                        @Override
                        public void onFailure(Exception exception) {
                            mainHandler.post(() ->
                                    callback.onFailure(exception)
                            );
                        }
                    }
            );
        });
    }

    private void saveRegisteredUser(User user, String username,
                                    String userId,
                                    FirebaseAuthCallback callback) {

        firestoreUserManager.saveUser(user, new FirebaseAuthCallback() {

            @Override
            public void onSuccess() {

                executorService.execute(() -> {

                    try {
                        userRepository.insert(user);

                        firebaseAuthManager.logout();

                        mainHandler.post(callback::onSuccess);

                    } catch (Exception e) {

                        cleanupRegistration(
                                username, userId, e, callback
                        );
                    }
                });
            }

            @Override
            public void onFailure(Exception exception) {

                cleanupRegistration(
                        username, userId, exception, callback
                );
            }
        });
    }

    private void cleanupRegistration(String username, String userId,
                                     Exception originalException,
                                     FirebaseAuthCallback callback) {

        firestoreUserManager.deleteUser(userId,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {
                        releaseUsernameAndDeleteAccount(
                                username, userId, originalException, callback
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        releaseUsernameAndDeleteAccount(
                                username, userId, originalException, callback
                        );
                    }
                });
    }

    private void releaseUsernameAndDeleteAccount(
            String username,
            String userId,
            Exception originalException,
            FirebaseAuthCallback callback) {

        usernameManager.releaseUsername(username, userId,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {
                        deleteAccountAfterFailedRegistration(
                                originalException, callback
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        deleteAccountAfterFailedRegistration(
                                new Exception(
                                        "Registracija nije uspela, a oslobađanje korisničkog imena takođe nije uspelo."
                                ),
                                callback
                        );
                    }
                });
    }

    private void deleteAccountAfterFailedRegistration(
            Exception originalException,
            FirebaseAuthCallback callback) {

        firebaseAuthManager.deleteCurrentUser(
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {
                        mainHandler.post(() ->
                                callback.onFailure(originalException)
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        mainHandler.post(() ->
                                callback.onFailure(
                                        new Exception(
                                                "Registracija nije uspela, a Firebase nalog nije mogao biti obrisan."
                                        )
                                )
                        );
                    }
                }
        );
    }

    private boolean isValidUsername(String username) {

        if (username == null) {
            return false;
        }

        if (username.length() < 3 || username.length() > 20) {
            return false;
        }

        return username.matches("[a-zA-Z0-9_]+");
    }

    private boolean isValidEmail(String email) {

        if (email == null) {
            return false;
        }

        return android.util.Patterns.EMAIL_ADDRESS
                .matcher(email)
                .matches();
    }


    public void login(String usernameOrEmail, String password,
                      FirebaseAuthCallback callback) {

        if (usernameOrEmail == null || usernameOrEmail.trim().isEmpty()) {
            callback.onFailure(
                    new Exception("Unesite korisničko ime ili email adresu.")
            );
            return;
        }

        if (password == null || password.isEmpty()) {
            callback.onFailure(
                    new Exception("Unesite lozinku.")
            );
            return;
        }

        executorService.execute(() -> {

            String loginValue = usernameOrEmail.trim();

            if (loginValue.contains("@")) {

                loginWithEmail(loginValue, password, callback);

            } else {

                usernameManager.findEmailByUsername(
                        loginValue,
                        new UsernameEmailCallback() {

                            @Override
                            public void onSuccess(String email) {
                                loginWithEmail(email, password, callback);
                            }

                            @Override
                            public void onFailure(Exception exception) {
                                mainHandler.post(() ->
                                        callback.onFailure(exception)
                                );
                            }
                        }
                );
            }
        });
    }

    private void loginWithEmail(String email, String password,
                                FirebaseAuthCallback callback) {

        firebaseAuthManager.login(email, password,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {

                        String userId = firebaseAuthManager
                                .getFirebaseAuth()
                                .getCurrentUser()
                                .getUid();

                        firestoreUserManager.getUser(
                                userId,
                                new FirestoreUserCallback() {

                                    @Override
                                    public void onSuccess(User remoteUser) {

                                        if (remoteUser == null
                                                || !userId.equals(remoteUser.getId())
                                                || remoteUser.getRole() == null) {

                                            firebaseAuthManager.logout();

                                            mainHandler.post(() ->
                                                    callback.onFailure(
                                                            new Exception(
                                                                    "Podaci korisničkog profila nisu ispravni."
                                                            )
                                                    )
                                            );

                                            return;
                                        }

                                        executorService.execute(() -> {

                                            try {

                                                User localUser =
                                                        userRepository.getById(userId);

                                                if (localUser == null) {
                                                    userRepository.insert(remoteUser);
                                                } else {
                                                    userRepository.update(remoteUser);
                                                }

                                                mainHandler.post(callback::onSuccess);

                                            } catch (Exception e) {

                                                firebaseAuthManager.logout();

                                                mainHandler.post(() ->
                                                        callback.onFailure(
                                                                new Exception(
                                                                        "Sinhronizacija korisničkog profila nije uspela."
                                                                )
                                                        )
                                                );
                                            }
                                        });
                                    }

                                    @Override
                                    public void onFailure(Exception exception) {

                                        firebaseAuthManager.logout();

                                        mainHandler.post(() ->
                                                callback.onFailure(exception)
                                        );
                                    }
                                }
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        mainHandler.post(() ->
                                callback.onFailure(exception)
                        );
                    }
                }
        );
    }

    public void logout() {
        firebaseAuthManager.logout();
    }

    public boolean isUserLoggedIn() {
        return firebaseAuthManager.isUserLoggedIn();
    }

    public User getCurrentUser() {

        if (!isUserLoggedIn()) {
            return null;
        }

        String userId = firebaseAuthManager
                .getFirebaseAuth()
                .getCurrentUser()
                .getUid();

        return userRepository.getById(userId);
    }

    public void resetPassword(String email, FirebaseAuthCallback callback) {
        firebaseAuthManager.resetPassword(email, callback);
    }

    public void changePassword(
            String currentPassword,
            String newPassword,
            FirebaseAuthCallback callback
    ) {
        if (currentPassword == null || currentPassword.isEmpty()) {
            callback.onFailure(new Exception("Unesite trenutnu lozinku."));
            return;
        }

        if (!PasswordPolicy.isValid(newPassword)) {
            callback.onFailure(new Exception(PasswordPolicy.REQUIREMENTS));
            return;
        }

        if (currentPassword.equals(newPassword)) {
            callback.onFailure(new Exception("Nova lozinka mora biti različita od trenutne."));
            return;
        }

        firebaseAuthManager.changePassword(currentPassword, newPassword, callback);
    }

    public void sendEmailVerification(FirebaseAuthCallback callback) {
        firebaseAuthManager.sendEmailVerification(callback);
    }

    public void ensureCurrentPublicProfile(
            FirebaseAuthCallback callback) {

        FirebaseUser firebaseUser = firebaseAuthManager
                .getFirebaseAuth()
                .getCurrentUser();

        if (firebaseUser == null || !firebaseUser.isEmailVerified()) {
            callback.onFailure(
                    new IllegalStateException(
                            "Korisnik nije prijavljen ili aktiviran."
                    )
            );
            return;
        }

        firestoreUserManager.ensurePublicProfile(
                firebaseUser.getUid(),
                callback
        );
    }

    public void getCurrentUserRole(UserRoleCallback callback) {

        FirebaseUser firebaseUser = firebaseAuthManager
                .getFirebaseAuth()
                .getCurrentUser();

        if (firebaseUser == null || !firebaseUser.isEmailVerified()) {
            callback.onFailure(
                    new Exception("Korisnik nije prijavljen ili aktiviran.")
            );
            return;
        }

        firestoreUserManager.getUserRole(
                firebaseUser.getUid(),
                callback
        );
    }

    public String getCurrentUserId() {

        FirebaseUser user = firebaseAuthManager
                .getFirebaseAuth()
                .getCurrentUser();

        return user == null ? null : user.getUid();
    }
}
