package com.auraindia.app.ui.adapter;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.catalog.DestinationModel;
import com.auraindia.app.data.catalog.TourismSectionModel;

import java.util.List;

public class TourismSectionAdapter extends RecyclerView.Adapter<TourismSectionAdapter.Holder> {

    public interface Listener {
        void onDestination(DestinationModel destination);
    }

    private final List<TourismSectionModel> sections;
    private final Listener listener;

    public TourismSectionAdapter(List<TourismSectionModel> sections, Listener listener) {
        this.sections = sections;
        this.listener = listener;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tourism_section, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        TourismSectionModel section = sections.get(position);
        holder.title.setText(holder.itemView.getContext().getString(section.titleRes));
        holder.icon.setImageResource(section.iconRes);
        int c = ContextCompat.getColor(holder.itemView.getContext(), section.accentColorRes);
        ImageViewCompat.setImageTintList(holder.icon, ColorStateList.valueOf(c));

        holder.recycler.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), RecyclerView.HORIZONTAL, false));
        holder.recycler.setAdapter(new MiniDestinationAdapter(section.destinations,
                destination -> listener.onDestination(destination)));
    }

    @Override
    public int getItemCount() {
        return sections.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        ImageView icon;
        TextView title;
        RecyclerView recycler;

        Holder(@NonNull View itemView) {
            super(itemView);
            icon = itemView.findViewById(R.id.sectionIcon);
            title = itemView.findViewById(R.id.sectionTitle);
            recycler = itemView.findViewById(R.id.sectionRecycler);
        }
    }
}
