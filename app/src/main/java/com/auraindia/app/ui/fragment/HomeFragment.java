package com.auraindia.app.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.data.catalog.DestinationModel;
import com.auraindia.app.ui.MainActivity;
import com.auraindia.app.ui.adapter.CatalogImageTileAdapter;
import com.auraindia.app.ui.adapter.PopularDestinationAdapter;
import com.auraindia.app.ui.destination.DestinationDetailActivity;
import com.google.android.material.button.MaterialButton;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recycler = view.findViewById(R.id.popularRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false));
        recycler.setHasFixedSize(true);
        PopularDestinationAdapter adapter = new PopularDestinationAdapter(CatalogRepository.popularForHome(), destination -> {
            Intent i = new Intent(requireContext(), DestinationDetailActivity.class);
            i.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, destination.id);
            startActivity(i);
        });
        recycler.setAdapter(adapter);

        RecyclerView strip = view.findViewById(R.id.homeStripRecycler);
        strip.setLayoutManager(new LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false));
        strip.setNestedScrollingEnabled(false);
        strip.setAdapter(new CatalogImageTileAdapter(
                CatalogRepository.homeHorizontalStrip(),
                R.layout.item_catalog_image_strip));

        RecyclerView mosaic = view.findViewById(R.id.homeMosaicRecycler);
        mosaic.setLayoutManager(new GridLayoutManager(requireContext(), 3));
        mosaic.setNestedScrollingEnabled(false);
        mosaic.setAdapter(new CatalogImageTileAdapter(
                CatalogRepository.homeMosaicTiles(),
                R.layout.item_catalog_image_mosaic));

        MaterialButton typesBtn = view.findViewById(R.id.btnTypesOfTourism);
        typesBtn.setOnClickListener(v -> {
            if (requireActivity() instanceof MainActivity) {
                ((MainActivity) requireActivity()).selectNavigationTab(R.id.nav_types);
            }
        });
    }
}
