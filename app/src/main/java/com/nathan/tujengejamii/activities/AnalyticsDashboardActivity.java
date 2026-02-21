package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.nathan.tujengejamii.R;

public class AnalyticsDashboardActivity extends AppCompatActivity {

    private TextView tvUserCount, tvIssueCount, tvDonationTotal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_analytics_dashboard);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Analytics Dashboard");
        }

        tvUserCount = findViewById(R.id.tvUserCount);
        tvIssueCount = findViewById(R.id.tvIssueCount);
        tvDonationTotal = findViewById(R.id.tvDonationTotal);

        loadAnalytics();
    }

    private void loadAnalytics() {
        // Placeholder - In real app, query Firestore aggregates
        tvUserCount.setText("1,248 Active Users");
        tvIssueCount.setText("47 Pending Issues");
        tvDonationTotal.setText("$12,500 Total Donations");
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}