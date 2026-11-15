package com.example.androidrecepti.data.remote.auth;
import com.google.firebase.auth.FirebaseAuth;

public class FirebaseAuthManager {

    private final FirebaseAuth firebaseAuth;

    public FirebaseAuthManager() {
        firebaseAuth = FirebaseAuth.getInstance();
    }

    public FirebaseAuth getFirebaseAuth() {
        return firebaseAuth;
    }

    public boolean isUserLoggedIn() {
        return firebaseAuth.getCurrentUser() != null;
    }

    public void register(String email, String password,
                         FirebaseAuthCallback callback) {

        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(
                                new Exception(getAuthErrorMessage(task.getException()))
                        );
                    }
                });
    }

    private String getAuthErrorMessage(Exception exception) {

        if (exception == null) {
            return "Došlo je do nepoznate greške. Pokušajte ponovo.";
        }

        if (exception instanceof com.google.firebase.auth.FirebaseAuthUserCollisionException) {
            return "Email adresa je već registrovana.";
        }

        if (exception instanceof com.google.firebase.auth.FirebaseAuthWeakPasswordException) {
            return "Lozinka nije dovoljno jaka.";
        }

        if (exception instanceof com.google.firebase.auth.FirebaseAuthInvalidCredentialsException) {
            return "Email adresa/lozinka nije ispravna.";
        }

        if (exception instanceof com.google.firebase.FirebaseNetworkException) {
            return "Problem sa internet konekcijom.";
        }

        return "Došlo je do greške. Pokušajte ponovo.";
    }
    public void login(String email, String password,
                      FirebaseAuthCallback callback) {

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {

                        firebaseAuth.getCurrentUser().reload()
                                .addOnCompleteListener(reloadTask -> {

                                    if (reloadTask.isSuccessful()) {

                                        if (firebaseAuth.getCurrentUser().isEmailVerified()) {
                                            callback.onSuccess();
                                        } else {
                                            firebaseAuth.signOut();

                                            callback.onFailure(
                                                    new Exception("Morate prvo aktivirati email adresu.")
                                            );
                                        }

                                    } else {
                                        callback.onFailure(reloadTask.getException());
                                    }
                                });

                    } else {
                        callback.onFailure(
                                new Exception(getAuthErrorMessage(task.getException()))
                        );
                    }
                });
    }

    public void logout() {
        firebaseAuth.signOut();
    }

    public void resetPassword(String email, FirebaseAuthCallback callback) {

        firebaseAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

    public void changePassword(String newPassword, FirebaseAuthCallback callback) {

        if (firebaseAuth.getCurrentUser() == null) {
            callback.onFailure(new Exception("Korisnik nije prijavljen."));
            return;
        }

        firebaseAuth.getCurrentUser().updatePassword(newPassword)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

    public void sendEmailVerification(FirebaseAuthCallback callback) {

        if (firebaseAuth.getCurrentUser() == null) {
            callback.onFailure(new Exception("Korisnik nije prijavljen."));
            return;
        }

        firebaseAuth.getCurrentUser().sendEmailVerification()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

    public void deleteCurrentUser(FirebaseAuthCallback callback) {

        if (firebaseAuth.getCurrentUser() == null) {
            callback.onFailure(new Exception("Korisnik nije prijavljen."));
            return;
        }

        firebaseAuth.getCurrentUser().delete()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

}