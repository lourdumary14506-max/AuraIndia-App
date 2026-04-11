package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.GalleryItemModel;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.List;

/**
 * Compact image-only tiles for home strips and profile mood row.
 */
public final class CatalogImageTileAdapter extends RecyclerView.Adapter<CatalogImageTileAdapter.Holder> {

    private final List<GalleryItemModel> items;
    private final int layoutResId;

    public CatalogImageTileAdapter(List<GalleryItemModel> items, int layoutResId) {
        this.items = items;
        this.layoutResId = layoutResId;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(layoutResId, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        GalleryItemModel g = items.get(position);
        ImageLoader.load(holder.image, g.imageUrl, g.fallbackDrawableRes);
        holder.image.setContentDescription(g.title);
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final ImageView image;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
        }
    }
}
