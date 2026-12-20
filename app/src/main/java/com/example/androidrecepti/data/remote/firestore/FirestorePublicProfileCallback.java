package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.domain.model.PublicProfile;

public interface FirestorePublicProfileCallback {

    void onSuccess(PublicProfile profile);

    void onFailure(Exception exception);
}