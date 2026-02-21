package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.nathan.tujengejamii.R;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class ProofUploadActivity extends AppCompatActivity {

    private EditText editTextIssueId, editTextDescription;
    private ImageView imageViewPreview;
    private Button buttonSelectImage, buttonUpload;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;
    private StorageReference storageRef;

    private String imageUrl = ""; // placeholder after upload

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_proof_upload);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Upload Proof");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();
        storageRef = FirebaseStorage.getInstance().getReference();

        editTextIssueId = findViewById(R.id.editTextIssueId);
        editTextDescription = findViewById(R.id.editTextDescription);
        imageViewPreview = findViewById(R.id.imageViewPreview);
        buttonSelectImage = findViewById(R.id.buttonSelectImage);
        buttonUpload = findViewById(R.id.buttonUpload);
        progressBar = findViewById(R.id.progressBar);

        buttonSelectImage.setOnClickListener(v -> {
            // In a real app, launch image picker (e.g., Intent.ACTION_GET_CONTENT)
            Toast.makeText(this, "Image picker would open here", Toast.LENGTH_SHORT).show();
            // For demo, set a placeholder
            imageViewPreview.setVisibility(View.VISIBLE);
            imageViewPreview.setImageResource(R.drawable.ic_upload);
            imageUrl = "https://via.placeholder.com/300"; // mock URL
        });

        buttonUpload.setOnClickListener(v -> {
            if (validateInputs()) {
                uploadProof();
            }
        });
    }

    private boolean validateInputs() {
        String issueId = editTextIssueId.getText().toString().trim();
        if (issueId.isEmpty()) {
            editTextIssueId.setError("Issue ID required");
            return false;
        }
        if (imageUrl.isEmpty()) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void uploadProof() {
        progressBar.setVisibility(View.VISIBLE);
        buttonUpload.setEnabled(false);

        String issueId = editTextIssueId.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String ngoId = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : null;

        Map<String, Object> proof = new HashMap<>();
        proof.put("ngoId", ngoId);
        proof.put("issueId", issueId);
        proof.put("description", description);
        proof.put("imageUrl", imageUrl);
        proof.put("createdAt", System.currentTimeMillis());

        db.collection("proofs").add(proof)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    buttonUpload.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Proof uploaded successfully", Toast.LENGTH_LONG).show();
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