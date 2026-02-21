package com.nathan.tujengejamii.models;

import java.util.ArrayList;
import java.util.List;

public class Issue {

    private String id;
    private String title;
    private String description;
    private String category;
    private String status;
    private boolean emergency;
    private String location;
    private String reportedBy;
    private List<String> images = new ArrayList<>();

    // Required empty constructor for Firestore
    public Issue() {
    }

    // Optional constructor for convenience
    public Issue(String title, String description, String category, String status, boolean emergency) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.emergency = emergency;
    }

    public Issue(String number, String brokenRoadInEstate, String s, String infrastructure, String pending, boolean b) {

    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isEmergency() { return emergency; }
    public void setEmergency(boolean emergency) { this.emergency = emergency; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getReportedBy() { return reportedBy; }
    public void setReportedBy(String reportedBy) { this.reportedBy = reportedBy; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }
}