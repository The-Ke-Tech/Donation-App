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

public class NGODashboardActivity extends AppCompatActivity {

    private CardView cardSponsorProjects, cardProofUpload, cardAnnouncements;
    private RecyclerView verifiedIssuesRecyclerView;
    private IssueAdapter verifiedIssuesAdapter;
    private List<Issue> verifiedIssues;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ngo_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        CollapsingToolbarLayout collapsingToolbar = findViewById(R.id.collapsing_toolbar);
        collapsingToolbar.setTitle("NGO Dashboard");

        cardSponsorProjects = findViewById(R.id.cardSponsorProjects);
        cardProofUpload = findViewById(R.id.cardProofUpload);
        cardAnnouncements = findViewById(R.id.cardAnnouncements);
        verifiedIssuesRecyclerView = findViewById(R.id.verifiedIssuesRecyclerView);

        // Inside onCreate, after finding views:

        cardSponsorProjects.setOnClickListener(v -> {
            startActivity(new Intent(NGODashboardActivity.this, SponsorProjectActivity.class));
        });

        cardProofUpload.setOnClickListener(v -> {
            startActivity(new Intent(NGODashboardActivity.this, ProofUploadActivity.class));
        });

        cardAnnouncements.setOnClickListener(v -> {
            // For posting new announcements
            startActivity(new Intent(NGODashboardActivity.this, PostAnnouncementActivity.class));
            // If you want to also let NGOs view announcements, you could add a separate card or combine.
            // Here we use PostAnnouncementActivity for creating new ones.
        });
        setupVerifiedIssues();
    }

    private void setupVerifiedIssues() {
        verifiedIssues = new ArrayList<>();
        verifiedIssues.add(new Issue("1", "Health camp in Kisumu", "Need medical supplies", "health", "approved", false));
        verifiedIssues.add(new Issue("2", "School renovation", "Repair classrooms", "education", "approved", true));
        verifiedIssues.add(new Issue("3", "Food distribution", "Food for flood victims", "food", "approved", false));

        verifiedIssuesAdapter = new IssueAdapter(verifiedIssues);
        verifiedIssuesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        verifiedIssuesRecyclerView.setAdapter(verifiedIssuesAdapter);
    }
}