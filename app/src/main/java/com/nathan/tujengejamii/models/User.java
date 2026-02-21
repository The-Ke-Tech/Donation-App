package com.nathan.tujengejamii.models;

public class User {
    private String name;
    private String email;
    private String phone;
    private String role;
    private String status;
    private String profileImage;      // optional
    private long createdAt;
    private String userId; // Firestore document ID

    // Add getter and setter

    // Required empty constructor for Firestore
    public User() {
    }

    public User(String name, String email, String phone, String role, String status, long createdAt) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
        this.status = status;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }// timestamp

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }   // fixed typo
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getProfileImage() { return profileImage; }
    public void setProfileImage(String profileImage) { this.profileImage = profileImage; }

    public long getCreatedAt() { return createdAt; }
    public void setCreatedAt(long createdAt) { this.createdAt = createdAt; }
}