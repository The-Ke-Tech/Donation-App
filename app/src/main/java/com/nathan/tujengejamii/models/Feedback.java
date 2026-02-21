package com.nathan.tujengejamii.models;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

public class Feedback {

    private String id;
    private String userId;              // UID of the person who submitted
    private String userName;            // Optional: cached name or email
    private String message;
    private String type;                // e.g. "suggestion", "bug", "complaint", "praise"
    private int rating;                 // 1–5 stars (optional)
    private String status;              // "new", "in_review", "resolved"
    @ServerTimestamp
    private Date timestamp;

    // Required empty constructor for Firestore
    public Feedback() {
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }
}