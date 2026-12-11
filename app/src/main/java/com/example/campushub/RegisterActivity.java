package com.example.campushub;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class RegisterActivity extends AppCompatActivity {
    private TextInputLayout tilName, tilEmail, tilPass, tilConfirm;
    private TextInputEditText etName, etEmail, etPass, etConfirm;
    private UserStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        store = new UserStore(this);

        tilName = findViewById(R.id.til_name);
        tilEmail = findViewById(R.id.til_email);
        tilPass = findViewById(R.id.til_password);
        tilConfirm = findViewById(R.id.til_confirm);
        etName = findViewById(R.id.et_name);
        etEmail = findViewById(R.id.et_email);
        etPass = findViewById(R.id.et_password);
        etConfirm = findViewById(R.id.et_confirm);

        findViewById(R.id.btn_create_account).setOnClickListener(v -> register());
        findViewById(R.id.btn_back_login).setOnClickListener(v -> finish());
    }

    private void register() {
        String name = Validator.text(etName);
        String email = Validator.text(etEmail);
        String pass = Validator.raw(etPass);
        String confirm = Validator.raw(etConfirm);

        boolean ok = Validator.checkRequired(tilName, name);
        ok &= Validator.checkEmail(tilEmail, email);
        ok &= Validator.checkPassword(tilPass, pass);
        ok &= Validator.checkConfirm(tilConfirm, pass, confirm);
        if (!ok) return;

        if (store.register(name, email, pass)) {
            Toast.makeText(this, R.string.msg_registered, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            tilEmail.setError(getString(R.string.msg_email_exists));
        }
    }
}
