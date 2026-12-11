package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ForgotPasswordActivity extends AppCompatActivity {
    private TextInputLayout tilEmail;
    private TextInputEditText etEmail;
    private UserStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        store = new UserStore(this);

        tilEmail = findViewById(R.id.til_email);
        etEmail = findViewById(R.id.et_email);

        findViewById(R.id.btn_send_recovery).setOnClickListener(v -> sendRecovery());
        findViewById(R.id.btn_back_login).setOnClickListener(v -> finish());
    }

    private void sendRecovery() {
        String email = Validator.text(etEmail);
        if (!Validator.checkEmail(tilEmail, email)) return;

        String found = store.findEmail(email);
        if (found == null) {
            tilEmail.setError(getString(R.string.msg_email_not_found));
            return;
        }
        // Simulated recovery: pretend an email was sent, then open the reset screen.
        Toast.makeText(this, R.string.msg_recovery_sent, Toast.LENGTH_LONG).show();
        Intent i = new Intent(this, ResetPasswordActivity.class);
        i.putExtra(ResetPasswordActivity.EXTRA_EMAIL, found);
        startActivity(i);
        finish();
    }
}
