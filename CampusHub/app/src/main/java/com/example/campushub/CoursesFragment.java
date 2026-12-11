package com.example.campushub;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

/** Tab 1: courses from SQLite shown with a custom RecyclerView adapter. */
public class CoursesFragment extends Fragment implements CourseAdapter.Listener {
    private DBHelper db;
    private CourseAdapter adapter;
    private TextView tvEmpty;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_courses, container, false);
        db = new DBHelper(requireContext());
        tvEmpty = v.findViewById(R.id.tv_empty);

        RecyclerView rv = v.findViewById(R.id.rv_courses);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new CourseAdapter(new ArrayList<>(), this);
        rv.setAdapter(adapter);

        reload();
        return v;
    }

    public void reload() {
        if (db == null || adapter == null) return;
        List<Course> list = db.getAllCourses();
        adapter.setItems(list);
        tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
    }

    /** Shows the add (existing == null) or edit dialog. */
    public void showCourseDialog(@Nullable final Course existing) {
        View view = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_course, null);
        final EditText etTitle = view.findViewById(R.id.et_course_title);
        final EditText etInstructor = view.findViewById(R.id.et_course_instructor);
        final EditText etCredits = view.findViewById(R.id.et_course_credits);

        if (existing != null) {
            etTitle.setText(existing.getTitle());
            etInstructor.setText(existing.getInstructor());
            etCredits.setText(String.valueOf(existing.getCredits()));
        }

        final AlertDialog dialog = new AlertDialog.Builder(requireContext())
                .setTitle(existing == null ? R.string.dialog_add_course : R.string.dialog_edit_course)
                .setView(view)
                .setPositiveButton(R.string.btn_save, null)
                .setNegativeButton(R.string.btn_cancel, null)
                .create();
        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(b -> {
            String title = etTitle.getText().toString().trim();
            String instructor = etInstructor.getText().toString().trim();
            String creditsText = etCredits.getText().toString().trim();

            boolean ok = true;
            if (title.isEmpty()) { etTitle.setError(getString(R.string.err_required)); ok = false; }
            if (instructor.isEmpty()) { etInstructor.setError(getString(R.string.err_required)); ok = false; }
            int credits = 0;
            try {
                credits = Integer.parseInt(creditsText);
                if (credits < 1 || credits > 6) throw new NumberFormatException();
            } catch (NumberFormatException e) {
                etCredits.setError(getString(R.string.err_credits));
                ok = false;
            }
            if (!ok) return;

            if (existing == null) {
                db.insertCourse(title, instructor, credits);
            } else {
                existing.setTitle(title);
                existing.setInstructor(instructor);
                existing.setCredits(credits);
                db.updateCourse(existing);
            }
            Toast.makeText(requireContext(), R.string.msg_saved, Toast.LENGTH_SHORT).show();
            reload();
            dialog.dismiss();
        });
    }

    // ---- CourseAdapter.Listener ----

    @Override
    public void onClick(Course course) {
        showDetails(course);
    }

    @Override
    public void onEdit(Course course) {
        showCourseDialog(course);
    }

    @Override
    public void onDelete(final Course course) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.ctx_delete)
                .setMessage(getString(R.string.confirm_delete, course.getTitle()))
                .setPositiveButton(R.string.ctx_delete, (d, w) -> {
                    db.deleteCourse(course.getId());
                    reload();
                    Toast.makeText(requireContext(), R.string.msg_deleted, Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton(R.string.btn_cancel, null)
                .show();
    }

    @Override
    public void onPopupAction(Course course, int menuItemId) {
        if (menuItemId == R.id.popup_details) {
            showDetails(course);
        } else if (menuItemId == R.id.popup_share) {
            Intent send = new Intent(Intent.ACTION_SEND);
            send.setType("text/plain");
            send.putExtra(Intent.EXTRA_TEXT, course.getTitle() + " - "
                    + getString(R.string.by_instructor, course.getInstructor()));
            startActivity(Intent.createChooser(send, getString(R.string.popup_share)));
        } else if (menuItemId == R.id.popup_duplicate) {
            db.insertCourse(course.getTitle() + " (copy)", course.getInstructor(), course.getCredits());
            reload();
            Toast.makeText(requireContext(), R.string.msg_duplicated, Toast.LENGTH_SHORT).show();
        }
    }

    private void showDetails(Course c) {
        new AlertDialog.Builder(requireContext())
                .setTitle(c.getTitle())
                .setMessage(getString(R.string.by_instructor, c.getInstructor()) + "\n"
                        + getString(R.string.credits_format, c.getCredits()))
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
