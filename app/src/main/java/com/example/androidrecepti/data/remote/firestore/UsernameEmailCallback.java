package com.example.androidrecepti.data.remote.firestore;

public interface UsernameEmailCallback {
    void onSuccess(String email);
    void onFailure(Exception exception);
}