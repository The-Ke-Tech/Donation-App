package com.nathan.tujengejamii.models;

import com.google.firebase.firestore.PropertyName;
import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

public class Announcement {

    private String id;
    private String title;
    private String description;
    private String postedBy;   // added — you're using this when posting
    private String category;   // optional — keep if you plan to use it

    @ServerTimestamp
    private Date createdAt;

    // ───────────────────────────────────────────────
    //  REQUIRED FOR FIRESTORE: public no-arg constructor
    // ───────────────────────────────────────────────
    public Announcement() {
        // Must be empty — Firestore uses reflection to fill fields via setters
    }

    // Constructor you use when creating new announcements (in PostAnnouncementActivity)
    public Announcement(String title, String description, String postedBy, long createdAtMillis) {
        this.title = title;
        this.description = description;
        this.postedBy = postedBy;
        // Note: createdAt will be set server-side via @ServerTimestamp
        //       → ignore or remove the long parameter if not needed
    }

    // Alternative constructor without timestamp (recommended)
    public Announcement(String title, String description, String postedBy) {
        this.title = title;
        this.description = description;
        this.postedBy = postedBy;
    }

    // ─── Getters & Setters ──────────────────────────────────────────────────────
    // Firestore needs BOTH getters AND setters for automatic mapping

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPostedBy() {
        return postedBy;
    }

    public void setPostedBy(String postedBy) {
        this.postedBy = postedBy;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    // Helper method used in your adapter — safe even if createdAt is null
    public long getCreatedAtMillis() {
        return (createdAt != null) ? createdAt.getTime() : 0L;
    }
}