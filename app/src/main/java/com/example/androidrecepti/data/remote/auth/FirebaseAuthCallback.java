package com.example.androidrecepti.data.remote.auth;

public interface FirebaseAuthCallback {

    void onSuccess();

    void onFailure(Exception exception);
}