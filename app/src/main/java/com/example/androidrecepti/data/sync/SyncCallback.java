package com.example.androidrecepti.data.sync;

public interface SyncCallback {

    void onSuccess();

    void onFailure(Exception exception);
}