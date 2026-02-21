package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Issue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SponsorProjectActivity extends AppCompatActivity {

    private Spinner spinnerIssues;
    private EditText editTextAmount;
    private Button buttonSponsor;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private List<Issue> issueList;
    private List<String> issueTitles;
    private List<String> issueIds;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sponsor_project);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Sponsor a Project");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        spinnerIssues = findViewById(R.id.spinnerIssues);
        editTextAmount = findViewById(R.id.editTextAmount);
        buttonSponsor = findViewById(R.id.buttonSponsor);
        progressBar = findViewById(R.id.progressBar);

        issueList = new ArrayList<>();
        issueTitles = new ArrayList<>();
        issueIds = new ArrayList<>();

        loadVerifiedIssues();

        buttonSponsor.setOnClickListener(v -> {
            if (validateInputs()) {
                sponsorProject();
            }
        });
    }

    private void loadVerifiedIssues() {
        progressBar.setVisibility(View.VISIBLE);
        db.collection("issues")
                .whereEqualTo("status", "approved")
                .get()
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    if (task.isSuccessful()) {
                        issueTitles.clear();
                        issueIds.clear();
                        for (QueryDocumentSnapshot doc : task.getResult()) {
                            Issue issue = doc.toObject(Issue.class);
                            issue.setId(doc.getId());
                            issueList.add(issue);
                            issueTitles.add(issue.getTitle() + " (" + issue.getCategory() + ")");
                            issueIds.add(doc.getId());
                        }
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                                android.R.layout.simple_spinner_item, issueTitles);
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerIssues.setAdapter(adapter);
                    } else {
                        Toast.makeText(this, "Failed to load issues: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    private boolean validateInputs() {
        String amount = editTextAmount.getText().toString().trim();
        if (amount.isEmpty()) {
            editTextAmount.setError("Enter amount");
            return false;
        }
        if (spinnerIssues.getSelectedItem() == null) {
            Toast.makeText(this, "Select an issue", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void sponsorProject() {
        progressBar.setVisibility(View.VISIBLE);
        buttonSponsor.setEnabled(false);

        int position = spinnerIssues.getSelectedItemPosition();
        String issueId = issueIds.get(position);
        String amount = editTextAmount.getText().toString().trim();
        String ngoId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;

        Map<String, Object> sponsorship = new HashMap<>();
        sponsorship.put("ngoId", ngoId);
        sponsorship.put("issueId", issueId);
        sponsorship.put("amount", Double.parseDouble(amount));
        sponsorship.put("status", "committed");
        sponsorship.put("createdAt", System.currentTimeMillis());

        db.collection("sponsorships").add(sponsorship)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    buttonSponsor.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Sponsorship committed! Thank you.", Toast.LENGTH_LONG).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Failed: " + task.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}