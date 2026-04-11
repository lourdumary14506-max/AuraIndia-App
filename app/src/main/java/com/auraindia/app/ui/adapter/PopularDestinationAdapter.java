package com.auraindia.app.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.DestinationModel;
import com.auraindia.app.ui.util.ImageLoader;

import java.util.List;

public class PopularDestinationAdapter extends RecyclerView.Adapter<PopularDestinationAdapter.Holder> {

    public interface Listener {
        void onOpen(DestinationModel destination);
    }

    private final List<DestinationModel> items;
    private final Listener listener;

    public PopularDestinationAdapter(List<DestinationModel> items, Listener listener) {
        this.items = items;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_destination_popular, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        DestinationModel d = items.get(position);
        holder.name.setText(d.name);
        ImageLoader.load(holder.image, d.imageUrl, d.localDrawableRes);
        holder.itemView.setOnClickListener(v -> listener.onOpen(d));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView name;

        Holder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            name = itemView.findViewById(R.id.name);
        }
    }
}
