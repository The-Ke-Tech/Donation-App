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

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.adapters.VerifyIssueAdapter;
import com.nathan.tujengejamii.models.Issue;

import java.util.ArrayList;
import java.util.List;

public class VerifyIssuesActivity extends AppCompatActivity implements VerifyIssueAdapter.OnVerifyListener {

    private RecyclerView recyclerView;
    private VerifyIssueAdapter adapter;
    private List<Issue> issueList;
    private ProgressBar progressBar;

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_issues);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Verify Issues");
        }

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);
        issueList = new ArrayList<>();

        adapter = new VerifyIssueAdapter(issueList, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadPendingIssues();
    }

    private void loadPendingIssues() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("issues")
                .whereEqualTo("status", "pending")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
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
                                Toast.makeText(VerifyIssuesActivity.this, "No pending issues", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(VerifyIssuesActivity.this, "Error: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    @Override
    public void onApprove(Issue issue) {
        updateIssueStatus(issue, "approved");
    }

    @Override
    public void onReject(Issue issue) {
        updateIssueStatus(issue, "rejected");
    }

    private void updateIssueStatus(Issue issue, String newStatus) {
        String leaderId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;

        db.collection("issues").document(issue.getId())
                .update("status", newStatus, "verifiedBy", leaderId)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Issue " + newStatus, Toast.LENGTH_SHORT).show();
                        issueList.remove(issue);
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "Failed to update: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}