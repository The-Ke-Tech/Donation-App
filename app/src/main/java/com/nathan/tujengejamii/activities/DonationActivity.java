package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nathan.tujengejamii.R;

import java.util.HashMap;
import java.util.Map;

public class DonationActivity extends AppCompatActivity {

    private EditText editTextAmount, editTextIssueId;
    private RadioGroup radioGroupPayment;
    private RadioButton radioMpesa, radioCard;
    private Button buttonDonate;
    private ProgressBar progressBar;
    private TextView textViewIssueInfo;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_donation);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Make a Donation");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        editTextAmount = findViewById(R.id.editTextAmount);
        editTextIssueId = findViewById(R.id.editTextIssueId);
        radioGroupPayment = findViewById(R.id.radioGroupPayment);
        radioMpesa = findViewById(R.id.radioMpesa);
        radioCard = findViewById(R.id.radioCard);
        buttonDonate = findViewById(R.id.buttonDonate);
        progressBar = findViewById(R.id.progressBar);
        textViewIssueInfo = findViewById(R.id.textViewIssueInfo);

        // If an issue ID was passed via intent, pre-fill it
        String issueId = getIntent().getStringExtra("issueId");
        if (issueId != null) {
            editTextIssueId.setText(issueId);
            editTextIssueId.setEnabled(false);
            // Optionally fetch issue details and display
            textViewIssueInfo.setText("Donating to issue: " + issueId);
        }

        buttonDonate.setOnClickListener(v -> {
            if (validateInputs()) {
                processDonation();
            }
        });
    }

    private boolean validateInputs() {
        String amount = editTextAmount.getText().toString().trim();
        String issueId = editTextIssueId.getText().toString().trim();

        if (amount.isEmpty()) {
            editTextAmount.setError("Enter amount");
            return false;
        }
        if (issueId.isEmpty()) {
            editTextIssueId.setError("Enter Issue ID");
            return false;
        }
        if (radioGroupPayment.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, "Select payment method", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void processDonation() {
        progressBar.setVisibility(View.VISIBLE);
        buttonDonate.setEnabled(false);

        String amount = editTextAmount.getText().toString().trim();
        String issueId = editTextIssueId.getText().toString().trim();
        int selectedId = radioGroupPayment.getCheckedRadioButtonId();
        String paymentMethod = selectedId == R.id.radioMpesa ? "Mpesa" : "Card";

        String donorId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : "anonymous";

        Map<String, Object> donation = new HashMap<>();
        donation.put("donorId", donorId);
        donation.put("issueId", issueId);
        donation.put("amount", Double.parseDouble(amount));
        donation.put("paymentMethod", paymentMethod);
        donation.put("status", "pending");
        donation.put("createdAt", System.currentTimeMillis());

        db.collection("donations").add(donation)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    buttonDonate.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Donation recorded! Thank you.", Toast.LENGTH_LONG).show();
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