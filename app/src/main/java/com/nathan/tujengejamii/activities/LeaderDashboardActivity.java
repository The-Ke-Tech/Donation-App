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

public class LeaderDashboardActivity extends AppCompatActivity {

    private CardView cardVerifyIssues, cardEmergencies, cardAnnouncements;
    private RecyclerView pendingIssuesRecyclerView;
    private IssueAdapter pendingIssuesAdapter;
    private List<Issue> pendingIssues;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leader_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle("Leader Dashboard");

        cardVerifyIssues = findViewById(R.id.cardVerifyIssues);
        cardEmergencies = findViewById(R.id.cardEmergencies);
        cardAnnouncements = findViewById(R.id.cardAnnouncements);
        pendingIssuesRecyclerView = findViewById(R.id.pendingIssuesRecyclerView);

        // Inside onCreate, after finding views:

        cardVerifyIssues.setOnClickListener(v -> {
            startActivity(new Intent(LeaderDashboardActivity.this, VerifyIssuesActivity.class));
        });

        cardEmergencies.setOnClickListener(v -> {
            startActivity(new Intent(LeaderDashboardActivity.this, EmergencyIssuesActivity.class));
        });

        cardAnnouncements.setOnClickListener(v -> {
            startActivity(new Intent(LeaderDashboardActivity.this, LeaderAnnouncementsActivity.class));
        });

        setupPendingIssues();
    }

    private void setupPendingIssues() {
        pendingIssues = new ArrayList<>();
        pendingIssues.add(new Issue("1", "Road damage in town", "Potholes need repair", "infrastructure", "pending", false));
        pendingIssues.add(new Issue("2", "Health camp request", "Free checkup camp", "health", "pending", true));
        pendingIssues.add(new Issue("3", "School supplies", "Need books for students", "education", "pending", false));

        pendingIssuesAdapter = new IssueAdapter(pendingIssues);
        pendingIssuesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        pendingIssuesRecyclerView.setAdapter(pendingIssuesAdapter);
    }
}