package com.nathan.tujengejamii.models;

import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

public class Donation {

    private String id;
    private String donorId;             // UID of the donor
    private String donorName;           // Optional: cached name
    private double amount;
    private String currency;            // e.g. "KES", "USD"
    private String paymentMethod;       // e.g. "M-Pesa", "Card", "PayPal"
    private String status;              // "pending", "completed", "failed"
    private String purpose;             // e.g. "School fees", "Medical", "General"
    @ServerTimestamp
    private Date timestamp;

    // Required empty constructor for Firestore
    public Donation() {
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDonorId() { return donorId; }
    public void setDonorId(String donorId) { this.donorId = donorId; }

    public String getDonorName() { return donorName; }
    public void setDonorName(String donorName) { this.donorName = donorName; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPurpose() { return purpose; }
    public void setPurpose(String purpose) { this.purpose = purpose; }

    public Date getTimestamp() { return timestamp; }
    public void setTimestamp(Date timestamp) { this.timestamp = timestamp; }

    // Optional helper for formatted amount
    public String getFormattedAmount() {
        return String.format("%s %, .2f", currency != null ? currency : "KES", amount);
    }
}