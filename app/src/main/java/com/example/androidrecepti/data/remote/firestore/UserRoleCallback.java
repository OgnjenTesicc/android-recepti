package com.example.androidrecepti.data.remote.firestore;

import com.example.androidrecepti.domain.model.UserRole;

public interface UserRoleCallback {

    void onSuccess(UserRole role);

    void onFailure(Exception exception);
}