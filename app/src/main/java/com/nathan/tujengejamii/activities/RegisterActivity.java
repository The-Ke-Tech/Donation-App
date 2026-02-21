package com.nathan.tujengejamii.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.nathan.tujengejamii.R;
import com.nathan.tujengejamii.models.User;

import java.util.Arrays;

public class RegisterActivity extends AppCompatActivity {

    EditText name, email, phone, password;
    Spinner spinnerRole;
    Button registerBtn, goToLoginBtn;
    ProgressBar progressBar;

    FirebaseAuth mAuth;
    FirebaseFirestore db;

    String selectedRole;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        name = findViewById(R.id.editTextName);
        email = findViewById(R.id.editTextEmail);
        phone = findViewById(R.id.editTextPhone);
        password = findViewById(R.id.editTextPassword);
        spinnerRole = findViewById(R.id.spinnerRole);
        registerBtn = findViewById(R.id.buttonRegister);
        goToLoginBtn = findViewById(R.id.buttonGoToLogin);
        progressBar = findViewById(R.id.progressBar);

        setupRoleSpinner();

        registerBtn.setOnClickListener(v -> registerUser());

        goToLoginBtn.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
    }

    private void setupRoleSpinner() {

        String[] roles = {"Citizen", "Leader", "NGO"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                roles
        );

        spinnerRole.setAdapter(adapter);

        spinnerRole.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedRole = roles[position].toLowerCase();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private void registerUser() {

        String userName = name.getText().toString().trim();
        String userEmail = email.getText().toString().trim();
        String userPhone = phone.getText().toString().trim();
        String userPass = password.getText().toString().trim();

        if(userName.isEmpty() || userEmail.isEmpty() || userPhone.isEmpty() || userPass.isEmpty()){
            Toast.makeText(this, "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if(userPass.length() < 6){
            Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        mAuth.createUserWithEmailAndPassword(userEmail, userPass)
                .addOnCompleteListener(task -> {

                    if(task.isSuccessful()){

                        String userId = mAuth.getCurrentUser().getUid();

                        User user = new User(
                                userName,
                                userEmail,
                                userPhone,
                                selectedRole,
                                "pending", // Admin approval
                                System.currentTimeMillis()
                        );

                        db.collection("users")
                                .document(userId)
                                .set(user)
                                .addOnSuccessListener(aVoid -> {

                                    progressBar.setVisibility(View.GONE);
                                    Toast.makeText(this,
                                            "Registered Successfully. Waiting for Admin approval.",
                                            Toast.LENGTH_LONG).show();

                                    mAuth.signOut();
                                    startActivity(new Intent(this, LoginActivity.class));
                                    finish();
                                });

                    } else {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(this,
                                "Registration Failed: " + task.getException().getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
