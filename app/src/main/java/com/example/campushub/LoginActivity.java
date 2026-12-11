package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {
    private TextInputLayout tilId, tilPass;
    private TextInputEditText etId, etPass;
    private UserStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        store = new UserStore(this);

        tilId = findViewById(R.id.til_identifier);
        tilPass = findViewById(R.id.til_password);
        etId = findViewById(R.id.et_identifier);
        etPass = findViewById(R.id.et_password);
        MaterialButton btnLogin = findViewById(R.id.btn_login);
        MaterialButton btnRegister = findViewById(R.id.btn_register);
        MaterialButton btnForgot = findViewById(R.id.btn_forgot);

        btnLogin.setOnClickListener(v -> attemptLogin());
        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        btnForgot.setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void attemptLogin() {
        String id = Validator.text(etId);
        String pass = Validator.raw(etPass);

        boolean ok = Validator.checkRequired(tilId, id);
        ok &= Validator.checkRequired(tilPass, pass);
        if (!ok) return;

        String email = store.checkLogin(id, pass);
        if (email == null) {
            Toast.makeText(this, R.string.msg_login_failed, Toast.LENGTH_SHORT).show();
            return;
        }
        store.setSession(email);
        startActivity(new Intent(this, DashboardActivity.class));
        finish();
    }
}
