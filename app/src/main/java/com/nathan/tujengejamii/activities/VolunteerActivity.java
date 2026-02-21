package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nathan.tujengejamii.R;

import java.util.HashMap;
import java.util.Map;

public class VolunteerActivity extends AppCompatActivity {

    private EditText editTextIssueId, editTextMessage;
    private CheckBox checkBoxTerms;
    private Button buttonJoin;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_volunteer);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Volunteer");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        editTextIssueId = findViewById(R.id.editTextIssueId);
        editTextMessage = findViewById(R.id.editTextMessage);
        checkBoxTerms = findViewById(R.id.checkBoxTerms);
        buttonJoin = findViewById(R.id.buttonJoin);
        progressBar = findViewById(R.id.progressBar);

        // If issue ID passed via intent
        String issueId = getIntent().getStringExtra("issueId");
        if (issueId != null) {
            editTextIssueId.setText(issueId);
            editTextIssueId.setEnabled(false);
        }

        buttonJoin.setOnClickListener(v -> {
            if (validateInputs()) {
                joinVolunteer();
            }
        });
    }

    private boolean validateInputs() {
        String issueId = editTextIssueId.getText().toString().trim();

        if (issueId.isEmpty()) {
            editTextIssueId.setError("Issue ID required");
            return false;
        }
        if (!checkBoxTerms.isChecked()) {
            Toast.makeText(this, "You must agree to the terms", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void joinVolunteer() {
        progressBar.setVisibility(View.VISIBLE);
        buttonJoin.setEnabled(false);

        String userId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;
        String issueId = editTextIssueId.getText().toString().trim();
        String message = editTextMessage.getText().toString().trim();

        Map<String, Object> volunteer = new HashMap<>();
        volunteer.put("userId", userId);
        volunteer.put("issueId", issueId);
        volunteer.put("message", message);
        volunteer.put("status", "joined");
        volunteer.put("joinedAt", System.currentTimeMillis());

        db.collection("volunteers").add(volunteer)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    buttonJoin.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "You have joined as a volunteer! Thank you.", Toast.LENGTH_LONG).show();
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