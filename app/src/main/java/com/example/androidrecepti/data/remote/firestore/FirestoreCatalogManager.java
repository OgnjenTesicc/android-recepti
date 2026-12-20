package com.example.androidrecepti.data.remote.firestore;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Source;

import java.util.List;

public class FirestoreCatalogManager {

    private final FirebaseFirestore firestore;

    public FirestoreCatalogManager() {
        firestore = FirebaseFirestore.getInstance();
    }

    public <T> void getAll(
            String collectionName,
            Class<T> modelClass,
            FirestoreListCallback<T> callback) {

        firestore.collection(collectionName)
                .get(Source.SERVER)
                .addOnSuccessListener(querySnapshot -> {

                    try {

                        List<T> items =
                                querySnapshot.toObjects(modelClass);

                        callback.onSuccess(items);

                    } catch (Exception e) {
                        callback.onFailure(e);
                    }
                })
                .addOnFailureListener(callback::onFailure);
    }
}