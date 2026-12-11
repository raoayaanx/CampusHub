package com.example.campushub;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * Simulated local authentication (no backend).
 * Demo account: demo@campus.com / 123456
 */
public class UserStore {
    private static final String PREF = "campus_users";
    private final SharedPreferences sp;

    public UserStore(Context context) {
        sp = context.getApplicationContext().getSharedPreferences(PREF, Context.MODE_PRIVATE);
        if (!sp.contains("emails")) {
            register("Demo User", "demo@campus.com", "123456");
        }
    }

    public boolean register(String name, String email, String password) {
        email = email.toLowerCase(Locale.ROOT).trim();
        Set<String> emails = new HashSet<>(sp.getStringSet("emails", new HashSet<String>()));
        if (emails.contains(email)) return false;
        emails.add(email);
        sp.edit().putStringSet("emails", emails)
                .putString("name_" + email, name)
                .putString("pass_" + email, password)
                .apply();
        return true;
    }

    /** Finds an account by email OR by full name (username). Returns the email or null. */
    public String findEmail(String identifier) {
        String id = identifier.toLowerCase(Locale.ROOT).trim();
        Set<String> emails = sp.getStringSet("emails", new HashSet<String>());
        for (String e : emails) {
            if (e.equals(id)) return e;
            String n = sp.getString("name_" + e, "");
            if (n.toLowerCase(Locale.ROOT).equals(id)) return e;
        }
        return null;
    }

    /** Returns the account email if credentials are right, otherwise null. */
    public String checkLogin(String identifier, String password) {
        String email = findEmail(identifier);
        if (email == null) return null;
        return password.equals(sp.getString("pass_" + email, null)) ? email : null;
    }

    public void resetPassword(String email, String newPassword) {
        sp.edit().putString("pass_" + email.toLowerCase(Locale.ROOT).trim(), newPassword).apply();
    }

    public String getName(String email) {
        return sp.getString("name_" + email, "");
    }

    public void setSession(String email) { sp.edit().putString("session", email).apply(); }
    public String getSessionEmail() { return sp.getString("session", null); }
    public void clearSession() { sp.edit().remove("session").apply(); }
}
