package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/**
 * Assignment 3 hub: Navigation Drawer + Tabs + Options menu.
 * Tabs show Courses (SQLite + custom adapter) and Students (array + default adapter).
 */
public class HomeActivity extends AppCompatActivity {
    public static final String EXTRA_TAB = "tab";

    private DrawerLayout drawer;
    private ViewPager2 pager;
    private NavigationView navView;
    private HomePagerAdapter pagerAdapter;
    private UserStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        store = new UserStore(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawer = findViewById(R.id.drawer_layout);
        navView = findViewById(R.id.nav_view);
        pager = findViewById(R.id.pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);

        // Drawer toggle (hamburger icon)
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.drawer_open, R.string.drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        // Drawer header shows the logged-in user
        View header = navView.getHeaderView(0);
        String email = store.getSessionEmail();
        if (email != null) {
            ((TextView) header.findViewById(R.id.tv_header_name)).setText(store.getName(email));
            ((TextView) header.findViewById(R.id.tv_header_email)).setText(email);
        }

        // Tabs
        pagerAdapter = new HomePagerAdapter(this);
        pager.setAdapter(pagerAdapter);
        pager.setOffscreenPageLimit(1);
        new TabLayoutMediator(tabLayout, pager, (tab, position) ->
                tab.setText(position == 0 ? R.string.tab_courses : R.string.tab_students)).attach();
        pager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                navView.setCheckedItem(position == 0 ? R.id.nav_courses : R.id.nav_students);
            }
        });
        int tab = getIntent().getIntExtra(EXTRA_TAB, 0);
        pager.setCurrentItem(tab, false);
        navView.setCheckedItem(tab == 0 ? R.id.nav_courses : R.id.nav_students);

        // Drawer item clicks
        navView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_courses) {
                pager.setCurrentItem(0);
            } else if (id == R.id.nav_students) {
                pager.setCurrentItem(1);
            } else if (id == R.id.nav_dashboard) {
                startActivity(new Intent(this, DashboardActivity.class));
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
            } else if (id == R.id.nav_about) {
                showAbout();
            } else if (id == R.id.nav_logout) {
                logout();
            }
            drawer.closeDrawer(GravityCompat.START);
            return true;
        });

        // Back button closes the drawer first
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawer.isDrawerOpen(GravityCompat.START)) {
                    drawer.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    // ---- Options menu ----

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_home, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_add_course) {
            if (pager.getCurrentItem() != 0) pager.setCurrentItem(0);
            CoursesFragment f = pagerAdapter.getCoursesFragment();
            if (f != null) f.showCourseDialog(null);
            return true;
        } else if (id == R.id.action_refresh) {
            CoursesFragment f = pagerAdapter.getCoursesFragment();
            if (f != null) f.reload();
            return true;
        } else if (id == R.id.action_toggle_theme) {
            ThemeHelper.toggle(this);
            return true;
        } else if (id == R.id.action_about) {
            showAbout();
            return true;
        } else if (id == R.id.action_logout) {
            logout();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showAbout() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.action_about)
                .setMessage(R.string.about_message)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }

    private void logout() {
        store.clearSession();
        Intent i = new Intent(this, LoginActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }
}
