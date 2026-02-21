package com.nathan.tujengejamii.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;

import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.nathan.tujengejamii.R;

public class AdminDashboardActivity extends AppCompatActivity {

    private CardView cardUserManagement, cardIssueModeration, cardDonationMonitoring,
            cardAnalytics, cardAnnouncements, cardSponsorshipApproval,
            cardVolunteerManagement, cardFeedbackReview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle("Admin Control Panel");

        // Existing cards
        cardUserManagement     = findViewById(R.id.cardUserManagement);
        cardIssueModeration    = findViewById(R.id.cardIssueModeration);
        cardDonationMonitoring = findViewById(R.id.cardDonationMonitoring);
        cardAnalytics          = findViewById(R.id.cardAnalytics);
        cardAnnouncements      = findViewById(R.id.cardAnnouncements);

        // New admin cards
        cardSponsorshipApproval = findViewById(R.id.cardSponsorshipApproval);
        cardVolunteerManagement = findViewById(R.id.cardVolunteerManagement);
        cardFeedbackReview      = findViewById(R.id.cardFeedbackReview);

        // ─── Click Listeners ────────────────────────────────────────────────

        cardUserManagement.setOnClickListener(v ->
                startActivity(new Intent(this, UserManagementActivity.class)));

        cardIssueModeration.setOnClickListener(v ->
                startActivity(new Intent(this, IssueModerationActivity.class)));

        cardDonationMonitoring.setOnClickListener(v ->
                startActivity(new Intent(this, DonationMonitoringActivity.class)));

        cardAnalytics.setOnClickListener(v ->
                startActivity(new Intent(this, AnalyticsDashboardActivity.class)));

        cardAnnouncements.setOnClickListener(v ->
                startActivity(new Intent(this, AdminAnnouncementsActivity.class)));

        // New features
        cardSponsorshipApproval.setOnClickListener(v ->
                startActivity(new Intent(this, SponsorshipApprovalActivity.class)));

        cardVolunteerManagement.setOnClickListener(v ->
                startActivity(new Intent(this, VolunteerManagementActivity.class)));

        cardFeedbackReview.setOnClickListener(v ->
                startActivity(new Intent(this, FeedbackReviewActivity.class)));
    }
}