package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.db.entity.JournalEntryEntity;

import java.util.ArrayList;
import java.util.List;

public class JournalEntryAdapter extends RecyclerView.Adapter<JournalEntryAdapter.Holder> {

    private final List<JournalEntryEntity> items = new ArrayList<>();

    public void submit(List<JournalEntryEntity> data) {
        items.clear();
        if (data != null) {
            items.addAll(data);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_journal_entry, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        JournalEntryEntity e = items.get(position);
        holder.place.setText(e.dreamPlace);
        holder.note.setText(e.note.isEmpty() ? "—" : e.note);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView place;
        TextView note;

        Holder(@NonNull View itemView) {
            super(itemView);
            place = itemView.findViewById(R.id.place);
            note = itemView.findViewById(R.id.note);
        }
    }
}
