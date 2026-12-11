package com.example.campushub;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

/** Feeds the two tabs (Courses, Students) to the ViewPager2. */
public class HomePagerAdapter extends FragmentStateAdapter {
    private CoursesFragment coursesFragment;

    public HomePagerAdapter(@NonNull FragmentActivity activity) {
        super(activity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        if (position == 0) {
            coursesFragment = new CoursesFragment();
            return coursesFragment;
        }
        return new StudentsFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }

    public CoursesFragment getCoursesFragment() {
        return coursesFragment;
    }
}
