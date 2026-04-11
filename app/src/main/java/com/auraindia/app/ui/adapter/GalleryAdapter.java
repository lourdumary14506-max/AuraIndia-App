package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.GalleryItemModel;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.List;

public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.Holder> {

    private final List<GalleryItemModel> items;

    public GalleryAdapter(List<GalleryItemModel> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_gallery_tile, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        GalleryItemModel g = items.get(position);
        holder.title.setText(g.title);
        holder.subtitle.setText(g.subtitle);
        ImageLoader.load(holder.image, g.imageUrl, g.fallbackDrawableRes);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView subtitle;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            subtitle = itemView.findViewById(R.id.subtitle);
        }
    }
}
