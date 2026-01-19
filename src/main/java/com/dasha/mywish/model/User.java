package com.dasha.mywish.model;

public class User {

    private Long id;
    private String email;
    private String username;
    private String passwordHash;
    private String createdAt;

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }


    public String getCreatedAt() {
        return createdAt;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }


}
