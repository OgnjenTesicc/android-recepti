package com.example.androidrecepti.domain.model;

public class User {
    private String id;
    private String username;
    private String email;
    private UserRole role;
    private String profileImageUrl;
    private String region;
    private String bio;

    public User(String id, String username, String email, UserRole role,
                String profileImageUrl, String region, String bio) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
        this.profileImageUrl = profileImageUrl;
        this.region = region;
        this.bio = bio;
    }
    public User(){}
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public UserRole getRole() {
        return role;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public String getRegion() {
        return region;
    }

    public String getBio() {
        return bio;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
