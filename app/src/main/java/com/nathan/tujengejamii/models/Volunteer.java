package com.nathan.tujengejamii.models;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

public class Volunteer {

    private String id;
    private String userId;              // Firebase Auth UID
    private String fullName;
    private String email;
    private String phone;
    private String location;            // e.g. "Kakamega", "Nairobi"
    private String skills;              // e.g. "Teaching, Medical aid, Construction"
    private String motivation;          // Why they want to volunteer
    private String status;              // "pending", "approved", "rejected", "active"
    @ServerTimestamp
    private Date appliedAt;

    // Required empty constructor for Firestore
    public Volunteer() {
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public String getMotivation() { return motivation; }
    public void setMotivation(String motivation) { this.motivation = motivation; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getAppliedAt() { return appliedAt; }
    public void setAppliedAt(Date appliedAt) { this.appliedAt = appliedAt; }

    public String getStatusDisplay() {
        if (status == null) return "Pending";
        return status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();
    }
}