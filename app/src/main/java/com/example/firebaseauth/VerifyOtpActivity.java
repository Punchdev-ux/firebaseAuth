package com.example.firebaseauth;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class VerifyOtpActivity extends AppCompatActivity {

    private TextView infoText;
    private EditText otp1, otp2, otp3, otp4, otp5, otp6;
    private Button verifyBtn;
    private TextView changeEmail, resendCode;

    private String correctOtp; // To store the OTP passed from MainActivity
    private String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_verify_otp);

        // Initialize UI elements
        infoText = findViewById(R.id.infoText);
        otp1 = findViewById(R.id.otp1);
        otp2 = findViewById(R.id.otp2);
        otp3 = findViewById(R.id.otp3);
        otp4 = findViewById(R.id.otp4);
        otp5 = findViewById(R.id.otp5);
        otp6 = findViewById(R.id.otp6);
        verifyBtn = findViewById(R.id.verifyBtn);
        changeEmail = findViewById(R.id.changeEmail);
        resendCode = findViewById(R.id.resendCode);

        // Retrieve the data passed from MainActivity
        userEmail = getIntent().getStringExtra("USER_EMAIL");
        correctOtp = getIntent().getStringExtra("GENERATED_OTP");

        // Display a message to the user
        infoText.setText("Enter the 6-digit verification code sent to " + userEmail);

        // Setup OTP auto-focus functionality
        setupOtpInputs();

        // Set click listeners
        verifyBtn.setOnClickListener(v -> handleVerifyClick());
        changeEmail.setOnClickListener(v -> changeEmailAddress());
        resendCode.setOnClickListener(v -> handleResendCode());

        // Request focus on first OTP field
        otp1.requestFocus();
    }

    private void setupOtpInputs() {
        otp1.addTextChangedListener(new OtpTextWatcher(otp1, otp2));
        otp2.addTextChangedListener(new OtpTextWatcher(otp2, otp3));
        otp3.addTextChangedListener(new OtpTextWatcher(otp3, otp4));
        otp4.addTextChangedListener(new OtpTextWatcher(otp4, otp5));
        otp5.addTextChangedListener(new OtpTextWatcher(otp5, otp6));
        otp6.addTextChangedListener(new OtpTextWatcher(otp6, null));

        // Handle backspace to move to previous field
        setupBackspaceHandling(otp2, otp1);
        setupBackspaceHandling(otp3, otp2);
        setupBackspaceHandling(otp4, otp3);
        setupBackspaceHandling(otp5, otp4);
        setupBackspaceHandling(otp6, otp5);
    }

    private void setupBackspaceHandling(EditText currentField, EditText previousField) {
        currentField.setOnKeyListener((v, keyCode, event) -> {
            if (keyCode == android.view.KeyEvent.KEYCODE_DEL && currentField.getText().toString().isEmpty()) {
                previousField.requestFocus();
                return true;
            }
            return false;
        });
    }

    private class OtpTextWatcher implements TextWatcher {
        private EditText currentView;
        private EditText nextView;

        public OtpTextWatcher(EditText currentView, EditText nextView) {
            this.currentView = currentView;
            this.nextView = nextView;
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {}

        @Override
        public void afterTextChanged(Editable s) {
            if (s.length() == 1) {
                if (nextView != null) {
                    nextView.requestFocus();
                } else {
                    // Last field filled, optionally auto-verify
                    currentView.clearFocus();
                }
            }
        }
    }

    private void handleVerifyClick() {
        // Collect OTP from all fields
        String enteredOtp = otp1.getText().toString().trim() +
                otp2.getText().toString().trim() +
                otp3.getText().toString().trim() +
                otp4.getText().toString().trim() +
                otp5.getText().toString().trim() +
                otp6.getText().toString().trim();

        if (enteredOtp.length() < 6) {
            Toast.makeText(this, "Please enter complete 6-digit OTP", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- FRONT-END ONLY VERIFICATION LOGIC ---
        // Compare the user's input with the correct OTP we received from MainActivity
        if (enteredOtp.equals(correctOtp)) {
            // Success!
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_LONG).show();

            // Navigate to MainActivity or HomeActivity
            Intent intent = new Intent(VerifyOtpActivity.this, MainActivity.class);
            intent.putExtra("USER_EMAIL", userEmail);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish(); // Close the OTP screen
        } else {
            // Failure
            Toast.makeText(this, "Incorrect OTP. Please try again.", Toast.LENGTH_SHORT).show();
            clearOtpFields();
            otp1.requestFocus();
        }
    }

    private void handleResendCode() {
        // Simulate resending OTP
        Toast.makeText(this, "OTP has been resent to " + userEmail, Toast.LENGTH_LONG).show();

        // In a real app, you would trigger the backend to resend the OTP here
        // For now, just clear the fields and let user enter again
        clearOtpFields();
        otp1.requestFocus();
    }

    private void changeEmailAddress() {
        // Navigate back to login/register screen
        Toast.makeText(this, "Returning to login screen", Toast.LENGTH_SHORT).show();
        finish(); // Go back to previous activity
    }

    private void clearOtpFields() {
        otp1.setText("");
        otp2.setText("");
        otp3.setText("");
        otp4.setText("");
        otp5.setText("");
        otp6.setText("");
    }
}