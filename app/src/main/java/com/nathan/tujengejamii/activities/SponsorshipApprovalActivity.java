package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.adapters.SponsorshipAdapter;
import com.nathan.tujengejamii.models.Sponsorship;

import java.util.ArrayList;
import java.util.List;

public class SponsorshipApprovalActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private SponsorshipAdapter adapter;
    private List<Sponsorship> sponsorshipList;
    private ProgressBar progressBar;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sponsorship_approval);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Sponsorship Approval");
        }

        db = FirebaseFirestore.getInstance();
        sponsorshipList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        adapter = new SponsorshipAdapter(sponsorshipList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadSponsorships();
    }

    private void loadSponsorships() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("sponsorships")
                .orderBy("status", Query.Direction.ASCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        sponsorshipList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            Sponsorship s = doc.toObject(Sponsorship.class);
                            s.setId(doc.getId());
                            sponsorshipList.add(s);
                        }
                        adapter.notifyDataSetChanged();
                        if (sponsorshipList.isEmpty()) {
                            Toast.makeText(this, "No sponsorships pending", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Failed to load: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}