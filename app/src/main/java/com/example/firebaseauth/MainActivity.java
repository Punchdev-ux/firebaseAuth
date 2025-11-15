package com.example.firebaseauth;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

// ADDED: Import FirebaseAuth to handle logout
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private EditText emailField;
    private Button sendOtpBtn;
    private Button logoutBtn;
    private ProgressBar progressBar;
    private TextView userDetails;

    // ADDED: Declare FirebaseAuth instance
    private FirebaseAuth mAuth;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ADDED: Initialize FirebaseAuth
        mAuth = FirebaseAuth.getInstance();

        // Initialize UI elements
        emailField = findViewById(R.id.emailField);
        sendOtpBtn = findViewById(R.id.sendOtpBtn);
        logoutBtn = findViewById(R.id.logoutBtn);
        progressBar = findViewById(R.id.progressBar);
        userDetails = findViewById(R.id.user_details);

        // --- MODIFIED: Get user details from the current Firebase session ---
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser != null) {
            String userEmail = currentUser.getEmail();
            userDetails.setText("Welcome, " + userEmail);
            emailField.setText(userEmail); // Pre-fill email field if needed
        }
        // --- END MODIFICATION ---

        // Set the click listener for the send OTP button
        // NOTE: This OTP logic is separate from the main login/logout flow
        sendOtpBtn.setOnClickListener(v -> handleSendOtpClick());

        // Set the click listener for the logout button
        logoutBtn.setOnClickListener(v -> handleLogoutClick());
    }

    // This method remains for your front-end OTP flow.
    private void handleSendOtpClick() {
        String email = emailField.getText().toString().trim();

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            Toast.makeText(this, "Please enter a valid email address", Toast.LENGTH_SHORT).show();
            return;
        }

        setLoading(true);

        String generatedOtp = String.valueOf(new Random().nextInt(900000) + 100000);
        Toast.makeText(this, "DEV MODE: Your OTP is " + generatedOtp, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(MainActivity.this, VerifyOtpActivity.class);
        intent.putExtra("USER_EMAIL", email);
        intent.putExtra("GENERATED_OTP", generatedOtp);
        startActivity(intent);
    }

    // --- MODIFIED: This is the correct way to handle logout ---
    private void handleLogoutClick() {
        // 1. Sign the user out of Firebase
        mAuth.signOut();

        // 2. Show a confirmation message
        Toast.makeText(MainActivity.this, "You have been logged out.", Toast.LENGTH_SHORT).show();

        // 3. Redirect to LoginActivity and clear the activity stack
        Intent intent = new Intent(MainActivity.this, LoginActivity.class);
        // These flags prevent the user from pressing 'back' to return to MainActivity
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish(); // Close the MainActivity
    }
    // --- END MODIFICATION ---

    private void setLoading(boolean isLoading) {
        if (isLoading) {
            sendOtpBtn.setEnabled(false);
            progressBar.setVisibility(View.VISIBLE);
        } else {
            sendOtpBtn.setEnabled(true);
            progressBar.setVisibility(View.GONE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        setLoading(false);
    }
}