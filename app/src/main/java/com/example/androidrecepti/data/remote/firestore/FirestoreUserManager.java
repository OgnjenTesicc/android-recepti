package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.HashMap;
import java.util.Map;
import com.google.firebase.firestore.WriteBatch;
import com.google.firebase.firestore.DocumentReference;
import com.example.androidrecepti.domain.model.PublicProfile;
import java.util.List;
import java.util.ArrayList;
import com.google.firebase.firestore.Source;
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

        DocumentReference userRef = firestore
                .collection(FirestoreCollections.USERS)
                .document(user.getId());

        DocumentReference publicProfileRef = firestore
                .collection(FirestoreCollections.PUBLIC_PROFILES)
                .document(user.getId());

        WriteBatch batch = firestore.batch();

        batch.set(userRef, data);
        batch.set(publicProfileRef, toPublicProfileData(user));

        batch.commit()
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void getUser(String userId, FirestoreUserCallback callback) {

        firestore.collection(FirestoreCollections.USERS)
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

    public void deleteUser(String userId,
                           FirebaseAuthCallback callback) {

        WriteBatch batch = firestore.batch();

        batch.delete(firestore.collection(FirestoreCollections.USERS)
                .document(userId));

        batch.delete(firestore.collection(FirestoreCollections.PUBLIC_PROFILES)
                .document(userId));

        batch.commit()
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void updateProfileFields(
            User user,
            String region,
            String bio,
            FirebaseAuthCallback callback) {

        Map<String, Object> updates = new HashMap<>();
        updates.put("region", region);
        updates.put("bio", bio);

        Map<String, Object> publicData = toPublicProfileData(user);
        publicData.put("region", region);
        publicData.put("bio", bio);

        DocumentReference userRef = firestore
                .collection(FirestoreCollections.USERS)
                .document(user.getId());

        DocumentReference publicProfileRef = firestore
                .collection(FirestoreCollections.PUBLIC_PROFILES)
                .document(user.getId());

        WriteBatch batch = firestore.batch();

        batch.update(userRef, updates);
        batch.set(publicProfileRef, publicData);

        batch.commit()
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    private Map<String, Object> toPublicProfileData(User user) {

        Map<String, Object> data = new HashMap<>();

        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("profileImageUrl", user.getProfileImageUrl());
        data.put("region", user.getRegion());
        data.put("bio", user.getBio());

        return data;
    }
    public void getPublicProfile(
            String userId,
            FirestorePublicProfileCallback callback) {

        firestore.collection(FirestoreCollections.PUBLIC_PROFILES)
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

                        PublicProfile profile =
                                document.toObject(PublicProfile.class);

                        if (profile == null) {
                            callback.onFailure(
                                    new Exception("Podaci profila nisu ispravni.")
                            );
                            return;
                        }

                        callback.onSuccess(profile);

                    } catch (Exception e) {
                        callback.onFailure(e);
                    }
                })
                .addOnFailureListener(callback::onFailure);
    }


    public void ensurePublicProfile(
            String userId,
            FirebaseAuthCallback callback) {

        DocumentReference userRef = firestore
                .collection(FirestoreCollections.USERS)
                .document(userId);

        DocumentReference publicProfileRef = firestore
                .collection(FirestoreCollections.PUBLIC_PROFILES)
                .document(userId);

        firestore.runTransaction(transaction -> {

                    DocumentSnapshot publicDocument =
                            transaction.get(publicProfileRef);

                    if (publicDocument.exists()) {
                        return null;
                    }

                    DocumentSnapshot userDocument =
                            transaction.get(userRef);

                    if (!userDocument.exists()) {
                        throw new IllegalStateException(
                                "Korisnički profil nije pronađen."
                        );
                    }

                    Map<String, Object> data = new HashMap<>();

                    data.put("id", userId);
                    data.put("username", userDocument.getString("username"));
                    data.put("profileImageUrl", userDocument.getString("profileImageUrl"));
                    data.put("region", userDocument.getString("region"));
                    data.put("bio", userDocument.getString("bio"));

                    transaction.set(publicProfileRef, data);

                    return null;

                }).addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void promoteToAdmin(
            String userId,
            FirebaseAuthCallback callback) {

        firestore.collection(FirestoreCollections.USERS)
                .document(userId)
                .update("role", UserRole.ADMIN.name())
                .addOnSuccessListener(result -> callback.onSuccess())
                .addOnFailureListener(callback::onFailure);
    }

    public void getPublicProfiles(
            FirestorePublicProfilesCallback callback) {

        firestore.collection(FirestoreCollections.PUBLIC_PROFILES)
                .get()
                .addOnSuccessListener(querySnapshot -> {

                    List<PublicProfile> profiles = new ArrayList<>();

                    for (DocumentSnapshot document : querySnapshot) {

                        PublicProfile profile =
                                document.toObject(PublicProfile.class);

                        if (profile != null) {
                            profiles.add(profile);
                        }
                    }

                    callback.onSuccess(profiles);
                })
                .addOnFailureListener(callback::onFailure);
    }

    public void getUserRole(
            String userId,
            UserRoleCallback callback) {

        firestore.collection(FirestoreCollections.USERS)
                .document(userId)
                .get(Source.SERVER)
                .addOnSuccessListener(document -> {

                    if (!document.exists()) {
                        callback.onFailure(
                                new Exception("Korisnik nije pronađen.")
                        );
                        return;
                    }

                    try {
                        String role = document.getString("role");

                        callback.onSuccess(UserRole.valueOf(role));

                    } catch (Exception e) {
                        callback.onFailure(e);
                    }
                })
                .addOnFailureListener(callback::onFailure);
    }
}