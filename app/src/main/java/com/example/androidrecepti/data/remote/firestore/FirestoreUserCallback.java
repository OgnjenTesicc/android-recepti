package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.domain.model.User;

public interface FirestoreUserCallback {
    void onSuccess(User user);
    void onFailure(Exception exception);
}