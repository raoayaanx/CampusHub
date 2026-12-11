package com.example.campushub;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Tab 2: students from a string-array resource shown with a default ArrayAdapter in a ListView. */
public class StudentsFragment extends Fragment {
    private final List<String> students = new ArrayList<>();
    private ArrayAdapter<String> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_students, container, false);

        students.clear();
        students.addAll(Arrays.asList(getResources().getStringArray(R.array.students)));

        ListView listView = v.findViewById(R.id.list_students);
        adapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_list_item_1, students);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) ->
                Toast.makeText(requireContext(), students.get(position), Toast.LENGTH_SHORT).show());

        // Context menu on long press
        listView.setOnCreateContextMenuListener((menu, view, info) -> {
            final int pos = ((AdapterView.AdapterContextMenuInfo) info).position;
            menu.setHeaderTitle(students.get(pos));
            new MenuInflater(view.getContext()).inflate(R.menu.menu_context_student, menu);
            menu.findItem(R.id.ctx_student_view).setOnMenuItemClickListener(item -> {
                Toast.makeText(requireContext(), students.get(pos), Toast.LENGTH_SHORT).show();
                return true;
            });
            menu.findItem(R.id.ctx_student_remove).setOnMenuItemClickListener(item -> {
                students.remove(pos);
                adapter.notifyDataSetChanged();
                return true;
            });
        });
        return v;
    }
}
