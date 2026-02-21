package com.nathan.tujengejamii.activities;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.User;

public class LoginActivity extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;
    private Button buttonLogin, buttonGoToRegister;
    private ProgressBar progressBar;

    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Bind views
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);
        buttonGoToRegister = findViewById(R.id.buttonGoToRegister);
        progressBar = findViewById(R.id.progressBar);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        buttonGoToRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
                finish();
            }
        });
    }

    private void loginUser() {
        String email = editTextEmail.getText().toString().trim();
        String password = editTextPassword.getText().toString().trim();

        if (TextUtils.isEmpty(email)) {
            editTextEmail.setError("Email is required");
            return;
        }
        if (TextUtils.isEmpty(password)) {
            editTextPassword.setError("Password is required");
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this, new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        progressBar.setVisibility(View.GONE);
                        if (task.isSuccessful()) {
                            FirebaseUser firebaseUser = mAuth.getCurrentUser();
                            if (firebaseUser != null) {
                                checkUserStatusAndRole(firebaseUser.getUid());
                            }
                        } else {
                            Toast.makeText(LoginActivity.this,
                                    "Authentication failed: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    }
                });
    }

    private void checkUserStatusAndRole(String uid) {
        db.collection("users").document(uid).get()
                .addOnCompleteListener(new OnCompleteListener<DocumentSnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentSnapshot> task) {
                        if (task.isSuccessful()) {
                            DocumentSnapshot document = task.getResult();
                            if (document.exists()) {
                                User user = document.toObject(User.class);
                                if (user != null) {
                                    String status = user.getStatus();
                                    String role = user.getRole();

                                    if ("suspended".equals(status)) {
                                        Toast.makeText(LoginActivity.this,
                                                "Your account is suspended. Contact admin.",
                                                Toast.LENGTH_LONG).show();
                                        mAuth.signOut();

                                /*
                                // ==============================
                                // ADMIN APPROVAL CHECK (DISABLED FOR NOW)
                                // We will re-enable this when the Admin Website is ready
                                // ==============================

                                } else if ("pending".equals(status)) {
                                    Toast.makeText(LoginActivity.this,
                                            "Your account is pending admin approval.",
                                            Toast.LENGTH_LONG).show();
                                    mAuth.signOut();

                                } else if ("active".equals(status)) {
                                    redirectToDashboard(role);
                                */

                                    } else {
                                        // TEMPORARY: Allow login for pending & active users
                                        redirectToDashboard(role);
                                    }

                                }
                            } else {
                                Toast.makeText(LoginActivity.this,
                                        "User data not found.",
                                        Toast.LENGTH_LONG).show();
                                mAuth.signOut();
                            }
                        } else {
                            Toast.makeText(LoginActivity.this,
                                    "Error fetching user data: " + task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                            mAuth.signOut();
                        }
                    }
                });
    }


    private void redirectToDashboard(String role) {
        Intent intent;
        switch (role) {
            case "citizen":
                intent = new Intent(LoginActivity.this, CitizenDashboardActivity.class);
                break;
            case "leader":
                intent = new Intent(LoginActivity.this, LeaderDashboardActivity.class);
                break;
            case "ngo":
                intent = new Intent(LoginActivity.this, NGODashboardActivity.class);
                break;
            case "admin":
                intent = new Intent(LoginActivity.this, AdminDashboardActivity.class);
                break;
            default:
                Toast.makeText(this, "Unknown role: " + role, Toast.LENGTH_SHORT).show();
                return;
        }

        startActivity(intent);
        finish();
    }
}