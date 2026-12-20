package com.example.androidrecepti.domain.model;

public class PublicProfile {

    private String id;
    private String username;
    private String profileImageUrl;
    private String region;
    private String bio;

    public PublicProfile() {
    }

    public PublicProfile(String id, String username,
                         String profileImageUrl, String region,
                         String bio) {
        this.id = id;
        this.username = username;
        this.profileImageUrl = profileImageUrl;
        this.region = region;
        this.bio = bio;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}