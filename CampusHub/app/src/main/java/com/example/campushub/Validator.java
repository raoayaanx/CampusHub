package com.example.campushub;

import android.util.Patterns;
import android.widget.TextView;

import com.google.android.material.textfield.TextInputLayout;

/** Small input-validation helpers used by all form screens. */
public final class Validator {
    private Validator() { }

    public static String text(TextView v) {
        return v.getText() == null ? "" : v.getText().toString().trim();
    }

    public static String raw(TextView v) {
        return v.getText() == null ? "" : v.getText().toString();
    }

    public static boolean checkRequired(TextInputLayout til, String value) {
        if (value.isEmpty()) {
            til.setError(til.getContext().getString(R.string.err_required));
            return false;
        }
        til.setError(null);
        return true;
    }

    public static boolean checkEmail(TextInputLayout til, String value) {
        if (!checkRequired(til, value)) return false;
        if (!Patterns.EMAIL_ADDRESS.matcher(value).matches()) {
            til.setError(til.getContext().getString(R.string.err_invalid_email));
            return false;
        }
        return true;
    }

    public static boolean checkPassword(TextInputLayout til, String value) {
        if (!checkRequired(til, value)) return false;
        if (value.length() < 6) {
            til.setError(til.getContext().getString(R.string.err_short_password));
            return false;
        }
        return true;
    }

    public static boolean checkConfirm(TextInputLayout til, String password, String confirm) {
        if (!checkRequired(til, confirm)) return false;
        if (!password.equals(confirm)) {
            til.setError(til.getContext().getString(R.string.err_password_mismatch));
            return false;
        }
        return true;
    }
}
