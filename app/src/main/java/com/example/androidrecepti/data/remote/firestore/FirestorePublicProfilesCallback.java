package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.domain.model.PublicProfile;

import java.util.List;

public interface FirestorePublicProfilesCallback {

    void onSuccess(List<PublicProfile> profiles);

    void onFailure(Exception exception);
}