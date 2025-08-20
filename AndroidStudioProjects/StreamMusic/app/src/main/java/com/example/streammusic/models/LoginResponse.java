package com.example.streammusic.models;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {

    @SerializedName("id")
    private String id;

    @SerializedName("isAdmin")
    private boolean isAdmin;

    @SerializedName("name")
    private String name;

    @SerializedName("subsonicSalt")
    private String subsonicSalt;

    @SerializedName("subsonicToken")
    private String subsonicToken;

    @SerializedName("token")
    private String token;

    @SerializedName("username")
    private String username;

    public LoginResponse() {
    }

    public LoginResponse(String id, boolean isAdmin, String name, String subsonicSalt,
                        String subsonicToken, String token, String username) {
        this.id = id;
        this.isAdmin = isAdmin;
        this.name = name;
        this.subsonicSalt = subsonicSalt;
        this.subsonicToken = subsonicToken;
        this.token = token;
        this.username = username;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSubsonicSalt() {
        return subsonicSalt;
    }

    public void setSubsonicSalt(String subsonicSalt) {
        this.subsonicSalt = subsonicSalt;
    }

    public String getSubsonicToken() {
        return subsonicToken;
    }

    public void setSubsonicToken(String subsonicToken) {
        this.subsonicToken = subsonicToken;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}

