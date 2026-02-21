package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.nathan.tujengejamii.R;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportIssueActivity extends AppCompatActivity {

    private EditText editTextTitle, editTextDescription, editTextLocation;
    private Spinner spinnerCategory;
    private ImageView imageViewPreview;
    private Button buttonSelectImage, buttonSubmit;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private StorageReference storageRef;

    private String imageUrl = ""; // will be set after real upload (placeholder for now)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_issue);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Report Issue");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        storageRef = FirebaseStorage.getInstance().getReference();

        editTextTitle = findViewById(R.id.editTextTitle);
        editTextDescription = findViewById(R.id.editTextDescription);
        editTextLocation = findViewById(R.id.editTextLocation);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        imageViewPreview = findViewById(R.id.imageViewPreview);
        buttonSelectImage = findViewById(R.id.buttonSelectImage);
        buttonSubmit = findViewById(R.id.buttonSubmit);
        progressBar = findViewById(R.id.progressBar);

        // Category spinner
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.issue_categories, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        buttonSelectImage.setOnClickListener(v -> {
            // TODO: Implement real image picker + upload to Storage
            // For now: mock placeholder
            Toast.makeText(this, "Image selection not implemented yet", Toast.LENGTH_SHORT).show();
            imageUrl = "https://via.placeholder.com/300?text=Issue+Image";
            // You can use Glide/Picasso to load real imageUrl into preview later
            // imageViewPreview.setImageResource(...);
        });

        buttonSubmit.setOnClickListener(v -> {
            if (validateInputs()) {
                submitIssue();
            }
        });
    }

    private boolean validateInputs() {
        String title = editTextTitle.getText().toString().trim();
        String desc = editTextDescription.getText().toString().trim();
        String location = editTextLocation.getText().toString().trim();

        if (title.isEmpty()) {
            editTextTitle.setError("Title required");
            return false;
        }
        if (desc.isEmpty()) {
            editTextDescription.setError("Description required");
            return false;
        }
        if (location.isEmpty()) {
            editTextLocation.setError("Location required");
            return false;
        }
        if (spinnerCategory.getSelectedItemPosition() == 0) { // assuming first is "Select Category"
            Toast.makeText(this, "Please select a category", Toast.LENGTH_SHORT).show();
            return false;
        }

        return true;
    }

    private void submitIssue() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(this, "You must be signed in to report an issue", Toast.LENGTH_LONG).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        buttonSubmit.setEnabled(false);

        String title = editTextTitle.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String location = editTextLocation.getText().toString().trim();
        String category = spinnerCategory.getSelectedItem().toString();
        String reportedBy = currentUser.getUid();

        // Prepare images list (currently placeholder/mock)
        List<String> images = new ArrayList<>();
        if (!imageUrl.isEmpty()) {
            images.add(imageUrl);
        }

        // Use Map for Firestore write → allows serverTimestamp sentinel
        Map<String, Object> issueData = new HashMap<>();
        issueData.put("title", title);
        issueData.put("description", description);
        issueData.put("location", location);
        issueData.put("category", category);
        issueData.put("status", "pending");
        issueData.put("emergency", false);
        issueData.put("reportedBy", reportedBy);
        issueData.put("images", images);
        issueData.put("resolved", false);           // added to match your existing data
        issueData.put("createdAt", FieldValue.serverTimestamp());  // ← correct server timestamp

        // Optional: add more fields like verifiedBy, etc. later

        db.collection("issues")
                .add(issueData)  // Firestore generates the document ID
                .addOnSuccessListener(documentReference -> {
                    progressBar.setVisibility(View.GONE);
                    buttonSubmit.setEnabled(true);
                    Toast.makeText(this, "Issue reported successfully", Toast.LENGTH_SHORT).show();
                    finish(); // Close activity
                })
                .addOnFailureListener(e -> {
                    progressBar.setVisibility(View.GONE);
                    buttonSubmit.setEnabled(true);
                    Toast.makeText(this, "Failed to report issue: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}