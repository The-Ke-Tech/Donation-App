package com.nathan.tujengejamii.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.adapters.AnnouncementAdapter;
import com.nathan.tujengejamii.models.Announcement;


import java.util.ArrayList;
import java.util.List;

public class AdminAnnouncementsActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private AnnouncementAdapter adapter;
    private List<Announcement> announcementList;
    private ProgressBar progressBar;
    private FloatingActionButton fabAdd;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_announcements);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Admin Announcements");
        }

        db = FirebaseFirestore.getInstance();
        announcementList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        fabAdd = findViewById(R.id.fabAddAnnouncement);

        adapter = new AnnouncementAdapter(announcementList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(v -> startActivity(new Intent(this, PostAnnouncementActivity.class)));

        loadAnnouncements();
    }

    private void loadAnnouncements() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("announcements")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        announcementList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            Announcement a = doc.toObject(Announcement.class);
                            a.setId(doc.getId());
                            announcementList.add(a);
                        }
                        adapter.notifyDataSetChanged();
                        if (announcementList.isEmpty()) {
                            Toast.makeText(this, "No announcements", Toast.LENGTH_SHORT).show();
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