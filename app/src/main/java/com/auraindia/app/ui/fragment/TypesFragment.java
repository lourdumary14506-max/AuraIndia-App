package com.auraindia.app.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.ui.adapter.TourismSectionAdapter;
import com.auraindia.app.ui.destination.DestinationDetailActivity;

public class TypesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_types, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recycler = view.findViewById(R.id.typesRecycler);
        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        recycler.setAdapter(new TourismSectionAdapter(CatalogRepository.tourismSections(),
                destination -> {
                    Intent i = new Intent(requireContext(), DestinationDetailActivity.class);
                    i.putExtra(DestinationDetailActivity.EXTRA_DESTINATION_ID, destination.id);
                    startActivity(i);
                }));
    }
}
