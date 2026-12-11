package com.example.campushub;

import android.app.Application;

public class CampusApp extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        ThemeHelper.applySaved(this);
    }
}
