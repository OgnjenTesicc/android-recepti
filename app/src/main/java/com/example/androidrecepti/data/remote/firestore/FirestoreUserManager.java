package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;

import java.util.HashMap;
import java.util.Map;

public class FirestoreUserManager {

    private final FirebaseFirestore firestore;

    public FirestoreUserManager() {
        firestore = FirebaseFirestore.getInstance();
    }

    public void saveUser(User user, FirebaseAuthCallback callback) {

        Map<String, Object> data = new HashMap<>();

        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());
        data.put("role", user.getRole().name());
        data.put("profileImageUrl", user.getProfileImageUrl());
        data.put("region", user.getRegion());
        data.put("bio", user.getBio());

        firestore.collection("users")
                .document(user.getId())
                .set(data)
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void getUser(String userId, FirestoreUserCallback callback) {

        firestore.collection("users")
                .document(userId)
                .get()
                .addOnSuccessListener(document -> {

                    if (!document.exists()) {
                        callback.onFailure(
                                new Exception("Korisnički profil nije pronađen.")
                        );
                        return;
                    }

                    try {
                        User user = new User();

                        user.setId(document.getString("id"));
                        user.setUsername(document.getString("username"));
                        user.setEmail(document.getString("email"));

                        String role = document.getString("role");
                        user.setRole(UserRole.valueOf(role));

                        user.setProfileImageUrl(
                                document.getString("profileImageUrl")
                        );
                        user.setRegion(document.getString("region"));
                        user.setBio(document.getString("bio"));

                        callback.onSuccess(user);

                    } catch (Exception e) {
                        callback.onFailure(e);
                    }
                })
                .addOnFailureListener(callback::onFailure);
    }

    public void deleteUser(String userId, FirebaseAuthCallback callback) {

        firestore.collection("users")
                .document(userId)
                .delete()
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void updateProfileFields(
            String userId,
            String region,
            String bio,
            FirebaseAuthCallback callback) {

        Map<String, Object> updates = new HashMap<>();

        updates.put("region", region);
        updates.put("bio", bio);

        firestore.collection("users")
                .document(userId)
                .update(updates)
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }
}