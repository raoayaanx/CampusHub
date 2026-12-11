package com.example.campushub;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

/** Custom RecyclerView adapter. Each row supports a context menu (long press) and a popup menu (⋮ button). */
public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.VH> {

    public interface Listener {
        void onClick(Course course);
        void onEdit(Course course);
        void onDelete(Course course);
        void onPopupAction(Course course, int menuItemId);
    }

    private final List<Course> items;
    private final Listener listener;

    public CourseAdapter(List<Course> items, Listener listener) {
        this.items = items;
        this.listener = listener;
    }

    public void setItems(List<Course> newItems) {
        items.clear();
        items.addAll(newItems);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        final Course c = items.get(position);
        Context ctx = h.itemView.getContext();
        h.tvTitle.setText(c.getTitle());
        h.tvInstructor.setText(ctx.getString(R.string.by_instructor, c.getInstructor()));
        h.tvCredits.setText(ctx.getString(R.string.credits_format, c.getCredits()));

        h.itemView.setOnClickListener(v -> listener.onClick(c));

        // Context menu (long press on the row)
        h.itemView.setOnCreateContextMenuListener((menu, v, info) -> {
            menu.setHeaderTitle(c.getTitle());
            new MenuInflater(v.getContext()).inflate(R.menu.menu_context_course, menu);
            menu.findItem(R.id.ctx_edit).setOnMenuItemClickListener(item -> {
                listener.onEdit(c);
                return true;
            });
            menu.findItem(R.id.ctx_delete).setOnMenuItemClickListener(item -> {
                listener.onDelete(c);
                return true;
            });
        });

        // Popup menu (⋮ button)
        h.btnMore.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(v.getContext(), v);
            popup.getMenuInflater().inflate(R.menu.menu_popup_course, popup.getMenu());
            popup.setOnMenuItemClickListener(item -> {
                listener.onPopupAction(c, item.getItemId());
                return true;
            });
            popup.show();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class VH extends RecyclerView.ViewHolder {
        final TextView tvTitle, tvInstructor, tvCredits;
        final ImageButton btnMore;

        VH(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tv_course_title);
            tvInstructor = itemView.findViewById(R.id.tv_course_instructor);
            tvCredits = itemView.findViewById(R.id.tv_course_credits);
            btnMore = itemView.findViewById(R.id.btn_more);
        }
    }
}
