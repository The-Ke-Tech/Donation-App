package com.nathan.tujengejamii.models;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

public class Sponsorship {

    private String id;
    private String sponsorId;           // UID of the NGO/organization requesting
    private String sponsorName;         // Name of the sponsoring organization
    private String beneficiary;         // Who will benefit (child, school, community, etc.)
    private double amountRequested;
    private String currency;            // e.g. "KES", "USD"
    private String purpose;             // e.g. "School fees", "Medical treatment", "Water project"
    private String description;
    private String status;              // "pending", "approved", "rejected", "completed"
    private String proofUrl;            // Optional: link to proposal/document/image
    @ServerTimestamp
    private Date createdAt;

    // Empty constructor required for Firestore deserialization
    public Sponsorship() {
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSponsorId() { return sponsorId; }
    public void setSponsorId(String sponsorId) { this.sponsorId = sponsorId; }

    public String getSponsorName() { return sponsorName; }
    public void setSponsorName(String sponsorName) { this.sponsorName = sponsorName; }

    public String getBeneficiary() { return beneficiary; }
    public void setBeneficiary(String beneficiary) { this.beneficiary = beneficiary; }

    public double getAmountRequested() { return amountRequested; }
    public void setAmountRequested(double amountRequested) { this.amountRequested = amountRequested; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getProofUrl() { return proofUrl; }
    public void setProofUrl(String proofUrl) { this.proofUrl = proofUrl; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    // Helpers
    public String getFormattedAmount() {
        return String.format("%s %,.0f", currency != null ? currency : "KES", amountRequested);
    }

    public String getStatusDisplay() {
        if (status == null) return "Pending";
        return status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase();
    }
}