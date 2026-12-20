package com.example.androidrecepti.data.remote.firestore;

import java.util.List;

public interface FirestoreListCallback<T> {

    void onSuccess(List<T> items);

    void onFailure(Exception exception);
}