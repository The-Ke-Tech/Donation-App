package com.nathan.tujengejamii.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.adapters.IssueAdapter;
import com.nathan.tujengejamii.models.Issue;

import java.util.ArrayList;
import java.util.List;

public class CitizenDashboardActivity extends AppCompatActivity {

    private CardView cardReportIssue, cardDonate, cardVolunteer, cardAnnouncements;
    private RecyclerView recentIssuesRecyclerView;
    private IssueAdapter issueAdapter;
    private List<Issue> recentIssues;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_citizen_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle("Citizen Dashboard");

        // Initialize cards
        cardReportIssue = findViewById(R.id.cardReportIssue);
        cardDonate = findViewById(R.id.cardDonate);
        cardVolunteer = findViewById(R.id.cardVolunteer);
        cardAnnouncements = findViewById(R.id.cardAnnouncements);
        recentIssuesRecyclerView = findViewById(R.id.recentIssuesRecyclerView);

        // Set click listeners
        // Set click listeners
        cardReportIssue.setOnClickListener(v -> {
            startActivity(new Intent(CitizenDashboardActivity.this, ReportIssueActivity.class));
        });

        cardDonate.setOnClickListener(v -> {
            // If you want to pass an optional issue ID, you can add extras
            startActivity(new Intent(CitizenDashboardActivity.this, DonationActivity.class));
        });

        cardVolunteer.setOnClickListener(v -> {
            startActivity(new Intent(CitizenDashboardActivity.this, VolunteerActivity.class));
        });

        cardAnnouncements.setOnClickListener(v -> {
            startActivity(new Intent(CitizenDashboardActivity.this, AnnouncementsActivity.class));
        });

        // Setup recent issues RecyclerView (placeholder data)
        setupRecentIssues();
    }

    private void setupRecentIssues() {
        recentIssues = new ArrayList<>();
        // Placeholder data
        recentIssues.add(new Issue("1", "Broken road in estate", "The road is full of potholes", "infrastructure", "pending", false));
        recentIssues.add(new Issue("2", "Health camp needed", "Free medical camp for children", "health", "approved", true));
        recentIssues.add(new Issue("3", "School fees support", "Need assistance for orphans", "education", "in_progress", false));

        issueAdapter = new IssueAdapter(recentIssues);
        recentIssuesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        recentIssuesRecyclerView.setAdapter(issueAdapter);
    }
}