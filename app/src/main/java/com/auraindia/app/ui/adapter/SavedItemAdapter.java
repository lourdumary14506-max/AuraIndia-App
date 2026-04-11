package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.db.entity.SavedItemEntity;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.ArrayList;
import java.util.List;

public class SavedItemAdapter extends RecyclerView.Adapter<SavedItemAdapter.Holder> {

    private final List<SavedItemEntity> items = new ArrayList<>();

    public void submit(List<SavedItemEntity> data) {
        items.clear();
        if (data != null) {
            items.addAll(data);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_saved_row, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        SavedItemEntity s = items.get(position);
        holder.title.setText(s.title);
        holder.destination.setText(holder.itemView.getContext().getString(R.string.destination_chip, s.destinationName));
        ImageLoader.load(holder.image, s.imageUrl, s.fallbackDrawableRes);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView destination;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            destination = itemView.findViewById(R.id.destination);
        }
    }
}
