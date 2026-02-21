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
import com.nathan.tujengejamii.adapters.IssueAdapter;
import com.nathan.tujengejamii.models.Issue;

import java.util.ArrayList;
import java.util.List;

public class IssueModerationActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private IssueAdapter adapter;
    private List<Issue> issueList;
    private ProgressBar progressBar;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_issue_moderation);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Issue Moderation");
        }

        db = FirebaseFirestore.getInstance();
        issueList = new ArrayList<>();
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        adapter = new IssueAdapter(issueList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadIssues();
    }

    private void loadIssues() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("issues")
                .orderBy("status", Query.Direction.DESCENDING)
                .get()
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        issueList.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            Issue issue = doc.toObject(Issue.class);
                            issue.setId(doc.getId());
                            issueList.add(issue);
                        }
                        adapter.notifyDataSetChanged();
                        if (issueList.isEmpty()) {
                            Toast.makeText(this, "No issues to moderate", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, "Failed to load issues: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}