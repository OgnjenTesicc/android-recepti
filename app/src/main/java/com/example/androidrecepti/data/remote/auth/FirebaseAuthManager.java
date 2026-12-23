package com.example.androidrecepti.data.remote.auth;

import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseAuthWeakPasswordException;
import com.google.firebase.auth.FirebaseUser;

public class FirebaseAuthManager {

    private final FirebaseAuth firebaseAuth;

    public FirebaseAuthManager() {
        firebaseAuth = FirebaseAuth.getInstance();
    }

    public FirebaseAuth getFirebaseAuth() {
        return firebaseAuth;
    }

    public boolean isUserLoggedIn() {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        return user != null && user.isEmailVerified();
    }

    public void register(
            String email,
            String password,
            FirebaseAuthCallback callback
    ) {

        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(
                                new Exception(
                                        getAuthErrorMessage(task.getException()),
                                        task.getException()
                                )
                        );
                    }
                });
    }

    private String getAuthErrorMessage(Exception exception) {

        if (exception == null) {
            return "Došlo je do nepoznate greške. Pokušajte ponovo.";
        }

        if (exception instanceof FirebaseAuthUserCollisionException) {
            return "Email adresa je već registrovana.";
        }

        if (exception instanceof FirebaseAuthWeakPasswordException) {
            return "Lozinka nije dovoljno jaka.";
        }

        if (exception instanceof FirebaseAuthInvalidCredentialsException) {
            return "Email adresa/lozinka nije ispravna.";
        }

        if (exception instanceof FirebaseNetworkException) {
            return "Problem sa internet konekcijom.";
        }

        return "Došlo je do greške. Pokušajte ponovo.";
    }

    public void login(
            String email,
            String password,
            FirebaseAuthCallback callback
    ) {

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {

                        callback.onFailure(
                                new Exception(
                                        getAuthErrorMessage(task.getException()),
                                        task.getException()
                                )
                        );

                        return;
                    }

                    FirebaseUser user = firebaseAuth.getCurrentUser();

                    if (user == null) {
                        callback.onFailure(
                                new Exception("Korisnik nije pronađen.")
                        );
                        return;
                    }

                    user.reload().addOnCompleteListener(reloadTask -> {

                        if (!reloadTask.isSuccessful()) {

                            firebaseAuth.signOut();

                            callback.onFailure(
                                    new Exception(
                                            getAuthErrorMessage(
                                                    reloadTask.getException()
                                            ),
                                            reloadTask.getException()
                                    )
                            );

                            return;
                        }

                        FirebaseUser currentUser =
                                firebaseAuth.getCurrentUser();

                        if (currentUser == null
                                || !currentUser.isEmailVerified()) {

                            firebaseAuth.signOut();

                            callback.onFailure(
                                    new Exception(
                                            "Morate prvo aktivirati email adresu."
                                    )
                            );

                            return;
                        }

                        currentUser.getIdToken(true)
                                .addOnCompleteListener(tokenTask -> {

                                    if (tokenTask.isSuccessful()) {

                                        callback.onSuccess();

                                    } else {

                                        firebaseAuth.signOut();

                                        callback.onFailure(
                                                new Exception(
                                                        getAuthErrorMessage(
                                                                tokenTask.getException()
                                                        ),
                                                        tokenTask.getException()
                                                )
                                        );
                                    }
                                });
                    });
                });
    }

    public void logout() {
        firebaseAuth.signOut();
    }

    public void resetPassword(
            String email,
            FirebaseAuthCallback callback
    ) {

        firebaseAuth.sendPasswordResetEmail(email)
                .addOnCompleteListener(task -> {

                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

    public void changePassword(
            String currentPassword,
            String newPassword,
            FirebaseAuthCallback callback
    ) {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user == null || !user.isEmailVerified() || user.getEmail() == null) {
            callback.onFailure(
                    new Exception("Korisnik nije prijavljen ili aktiviran.")
            );
            return;
        }

        AuthCredential credential =
                EmailAuthProvider.getCredential(user.getEmail(), currentPassword);

        user.reauthenticate(credential)
                .addOnCompleteListener(reauthTask -> {

                    if (!reauthTask.isSuccessful()) {

                        Exception error = reauthTask.getException();

                        String message = error instanceof FirebaseAuthInvalidCredentialsException
                                ? "Trenutna lozinka nije ispravna."
                                : getAuthErrorMessage(error);

                        callback.onFailure(new Exception(message, error));
                        return;
                    }

                    FirebaseUser activeUser = firebaseAuth.getCurrentUser();

                    if (activeUser == null || !user.getUid().equals(activeUser.getUid())) {
                        callback.onFailure(new Exception("Korisnička sesija je promenjena."));
                        return;
                    }

                    activeUser.updatePassword(newPassword)
                            .addOnCompleteListener(updateTask -> {

                                if (updateTask.isSuccessful()) {
                                    callback.onSuccess();
                                } else {
                                    callback.onFailure(
                                            new Exception(
                                                    getAuthErrorMessage(updateTask.getException()),
                                                    updateTask.getException()
                                            )
                                    );
                                }
                            });
                });
    }

    public void sendEmailVerification(
            FirebaseAuthCallback callback
    ) {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user == null) {
            callback.onFailure(
                    new Exception("Korisnik nije prijavljen.")
            );
            return;
        }

        user.sendEmailVerification()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onFailure(task.getException());
                    }
                });
    }

    public void deleteCurrentUser(FirebaseAuthCallback callback) {

        FirebaseUser user = firebaseAuth.getCurrentUser();

        if (user == null) {
            callback.onFailure(
                    new Exception("Korisnik nije prijavljen.")
            );
            return;
        }

        user.delete().addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                callback.onSuccess();
            } else {
                callback.onFailure(task.getException());
            }
        });
    }
}
