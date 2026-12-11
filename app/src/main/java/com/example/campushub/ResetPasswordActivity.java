package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class ResetPasswordActivity extends AppCompatActivity {
    public static final String EXTRA_EMAIL = "email";

    private TextInputLayout tilNew, tilConfirm;
    private TextInputEditText etNew, etConfirm;
    private UserStore store;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reset_password);
        store = new UserStore(this);
        email = getIntent().getStringExtra(EXTRA_EMAIL);

        tilNew = findViewById(R.id.til_new_password);
        tilConfirm = findViewById(R.id.til_confirm_password);
        etNew = findViewById(R.id.et_new_password);
        etConfirm = findViewById(R.id.et_confirm_password);

        findViewById(R.id.btn_reset).setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {
        String p = Validator.raw(etNew);
        String c = Validator.raw(etConfirm);

        boolean ok = Validator.checkPassword(tilNew, p);
        ok &= Validator.checkConfirm(tilConfirm, p, c);
        if (!ok || email == null) return;

        store.resetPassword(email, p);
        Toast.makeText(this, R.string.msg_password_changed, Toast.LENGTH_SHORT).show();
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }
}
