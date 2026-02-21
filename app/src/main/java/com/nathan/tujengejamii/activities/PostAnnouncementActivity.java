package com.nathan.tujengejamii.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.Announcement;

public class PostAnnouncementActivity extends AppCompatActivity {

    private EditText editTextTitle, editTextDescription;
    private Button buttonPost;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_announcement);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Post Announcement");
        }

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        editTextTitle = findViewById(R.id.editTextTitle);
        editTextDescription = findViewById(R.id.editTextDescription);
        buttonPost = findViewById(R.id.buttonPost);
        progressBar = findViewById(R.id.progressBar);

        buttonPost.setOnClickListener(v -> {
            if (validateInputs()) {
                postAnnouncement();
            }
        });
    }

    private boolean validateInputs() {
        String title = editTextTitle.getText().toString().trim();
        String desc = editTextDescription.getText().toString().trim();

        if (title.isEmpty()) {
            editTextTitle.setError("Title required");
            return false;
        }
        if (desc.isEmpty()) {
            editTextDescription.setError("Description required");
            return false;
        }
        return true;
    }

    private void postAnnouncement() {
        progressBar.setVisibility(View.VISIBLE);
        buttonPost.setEnabled(false);

        String title = editTextTitle.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();
        String postedBy = mAuth.getCurrentUser() != null ? mAuth.getCurrentUser().getUid() : "ngo";

        Announcement announcement = new Announcement(title, description, postedBy);
// or if you have category: new Announcement(title, description, postedBy, category);

        db.collection("announcements").add(announcement)
                .addOnCompleteListener(task -> {
                    progressBar.setVisibility(View.GONE);
                    buttonPost.setEnabled(true);
                    if (task.isSuccessful()) {
                        Toast.makeText(this, "Announcement posted successfully", Toast.LENGTH_LONG).show();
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