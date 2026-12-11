package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        UserStore store = new UserStore(this);
        String email = store.getSessionEmail();
        if (email == null) {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }
        TextView welcome = findViewById(R.id.tv_welcome);
        welcome.setText(getString(R.string.welcome_user, store.getName(email)));

        findViewById(R.id.card_courses).setOnClickListener(v -> openHome(0));
        findViewById(R.id.card_students).setOnClickListener(v -> openHome(1));
        findViewById(R.id.card_profile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
        findViewById(R.id.card_theme).setOnClickListener(v -> ThemeHelper.toggle(this));
    }

    private void openHome(int tab) {
        Intent i = new Intent(this, HomeActivity.class);
        i.putExtra(HomeActivity.EXTRA_TAB, tab);
        startActivity(i);
    }
}
