package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class FirestoreUsernameManager {

    private final FirebaseFirestore firestore;

    public FirestoreUsernameManager() {
        firestore = FirebaseFirestore.getInstance();
    }

    public void reserveUsername(String username, String email, String userId,
                                FirebaseAuthCallback callback) {

        String normalizedUsername =
                username.trim().toLowerCase(Locale.ROOT);

        DocumentReference reference = firestore
                .collection(FirestoreCollections.USERNAMES)
                .document(normalizedUsername);

        firestore.runTransaction(transaction -> {

                    DocumentSnapshot snapshot = transaction.get(reference);

                    if (snapshot.exists()) {
                        throw new FirebaseFirestoreException(
                                "Korisničko ime je već zauzeto.",
                                FirebaseFirestoreException.Code.ABORTED
                        );
                    }

                    Map<String, Object> data = new HashMap<>();
                    data.put("userId", userId);
                    data.put("username", username.trim());
                    data.put("email", email.trim());

                    transaction.set(reference, data);

                    return null;

                }).addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void findEmailByUsername(String username,
                                    UsernameEmailCallback callback) {

        String normalizedUsername =
                username.trim().toLowerCase(Locale.ROOT);

        firestore.collection(FirestoreCollections.USERNAMES)
                .document(normalizedUsername)
                .get()
                .addOnSuccessListener(document -> {

                    if (document.exists()) {

                        String email = document.getString("email");

                        if (email != null && !email.isEmpty()) {
                            callback.onSuccess(email);
                        } else {
                            callback.onFailure(
                                    new Exception("Email adresa nije pronađena.")
                            );
                        }

                    } else {
                        callback.onFailure(
                                new Exception("Korisničko ime nije pronađeno.")
                        );
                    }

                })
                .addOnFailureListener(callback::onFailure);
    }

    public void releaseUsername(String username, String userId,
                                FirebaseAuthCallback callback) {

        String normalizedUsername =
                username.trim().toLowerCase(Locale.ROOT);

        DocumentReference reference = firestore
                .collection(FirestoreCollections.USERNAMES)
                .document(normalizedUsername);

        firestore.runTransaction(transaction -> {

                    DocumentSnapshot snapshot = transaction.get(reference);

                    if (snapshot.exists()
                            && userId.equals(snapshot.getString("userId"))) {

                        transaction.delete(reference);
                    }

                    return null;

                }).addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }
}