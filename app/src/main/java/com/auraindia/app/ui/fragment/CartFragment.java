package com.auraindia.app.ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.repo.CartRepository;
import com.auraindia.app.ui.adapter.CartLineAdapter;
import com.auraindia.app.ui.adapter.SavedItemAdapter;

public class CartFragment extends Fragment {

    private CartLineAdapter cartAdapter;
    private SavedItemAdapter savedAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_cart, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        CartRepository repo = CartRepository.getInstance(requireContext());

        RecyclerView cartRecycler = view.findViewById(R.id.cartRecycler);
        TextView cartEmpty = view.findViewById(R.id.cartEmpty);
        cartRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        cartRecycler.setNestedScrollingEnabled(false);
        cartAdapter = new CartLineAdapter(repo);
        cartRecycler.setAdapter(cartAdapter);

        RecyclerView savedRecycler = view.findViewById(R.id.savedRecycler);
        TextView savedEmpty = view.findViewById(R.id.savedEmpty);
        savedRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        savedRecycler.setNestedScrollingEnabled(false);
        savedAdapter = new SavedItemAdapter();
        savedRecycler.setAdapter(savedAdapter);

        repo.observeCart().observe(getViewLifecycleOwner(), lines -> {
            boolean empty = lines == null || lines.isEmpty();
            cartEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            cartRecycler.setVisibility(empty ? View.GONE : View.VISIBLE);
            cartAdapter.submit(lines);
        });

        repo.observeSaved().observe(getViewLifecycleOwner(), saved -> {
            boolean empty = saved == null || saved.isEmpty();
            savedEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            savedRecycler.setVisibility(empty ? View.GONE : View.VISIBLE);
            savedAdapter.submit(saved);
        });
    }
}
