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
import com.nathan.tujengejamii.adapters.VolunteerAdapter;
import com.nathan.tujengejamii.models.Volunteer;

import java.util.ArrayList;
import java.util.List;

public class VolunteerManagementActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private VolunteerAdapter adapter;
    private List<Volunteer> volunteerList;
    private ProgressBar progressBar;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer_management);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Volunteer Management");
        }

        db = FirebaseFirestore.getInstance();
        volunteerList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        adapter = new VolunteerAdapter(volunteerList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadVolunteers();
    }

    private void loadVolunteers() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("volunteers")
                .orderBy("status", Query.Direction.ASCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        volunteerList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            Volunteer v = doc.toObject(Volunteer.class);
                            v.setId(doc.getId());
                            volunteerList.add(v);
                        }
                        adapter.notifyDataSetChanged();
                        if (volunteerList.isEmpty()) {
                            Toast.makeText(this, "No volunteers", Toast.LENGTH_SHORT).show();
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