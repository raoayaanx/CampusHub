package com.example.campushub;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.appcompat.app.AppCompatDelegate;

/** Saves and applies the light / dark (night) mode choice. */
public final class ThemeHelper {
    private static final String PREF = "settings";
    private static final String KEY_NIGHT = "night";

    private ThemeHelper() { }

    public static void applySaved(Context c) {
        boolean night = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getBoolean(KEY_NIGHT, false);
        AppCompatDelegate.setDefaultNightMode(
                night ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO);
    }

    public static void toggle(Context c) {
        SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_NIGHT, !sp.getBoolean(KEY_NIGHT, false)).apply();
        applySaved(c);
    }
}
