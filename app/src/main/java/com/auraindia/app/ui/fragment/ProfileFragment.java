package com.auraindia.app.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.auraindia.app.R;
import com.auraindia.app.data.CatalogRepository;
import com.auraindia.app.data.db.entity.UserProfileEntity;
import com.auraindia.app.data.repo.JournalRepository;
import com.auraindia.app.data.repo.ProfileRepository;
import com.auraindia.app.data.repo.AuthRepository;
import com.auraindia.app.ui.AuthActivity;
import com.auraindia.app.ui.adapter.CatalogImageTileAdapter;
import com.auraindia.app.ui.adapter.JournalEntryAdapter;
import com.auraindia.app.ui.profile.EditProfileActivity;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        TextView name = view.findViewById(R.id.profileName);
        TextView handle = view.findViewById(R.id.profileHandle);
        TextView bio = view.findViewById(R.id.profileBio);

        ProfileRepository profileRepo = ProfileRepository.getInstance(requireContext());
        JournalRepository journalRepo = JournalRepository.getInstance(requireContext());

        profileRepo.observeProfile().observe(getViewLifecycleOwner(), p -> bindProfile(name, handle, bio, p));

        RecyclerView moodRecycler = view.findViewById(R.id.profileMoodRecycler);
        moodRecycler.setLayoutManager(new LinearLayoutManager(requireContext(), RecyclerView.HORIZONTAL, false));
        moodRecycler.setNestedScrollingEnabled(false);
        moodRecycler.setAdapter(new CatalogImageTileAdapter(
                CatalogRepository.profileMoodStrip(),
                R.layout.item_profile_mood_tile));

        view.findViewById(R.id.btnEditProfile).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), EditProfileActivity.class)));

        view.findViewById(R.id.btnSignOut).setOnClickListener(v -> {
            AuthRepository.getInstance(requireContext()).logout();
            Toast.makeText(requireContext(), R.string.sign_out_toast, Toast.LENGTH_SHORT).show();
            Intent i = new Intent(requireActivity(), AuthActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(i);
            requireActivity().finish();
        });

        TextInputEditText dream = view.findViewById(R.id.inputDream);
        TextInputEditText note = view.findViewById(R.id.inputNote);
        MaterialButton addJournal = view.findViewById(R.id.btnAddJournal);

        RecyclerView journalRecycler = view.findViewById(R.id.journalRecycler);
        journalRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        journalRecycler.setNestedScrollingEnabled(false);
        JournalEntryAdapter journalAdapter = new JournalEntryAdapter();
        journalRecycler.setAdapter(journalAdapter);

        journalRepo.observeJournal().observe(getViewLifecycleOwner(), journalAdapter::submit);

        addJournal.setOnClickListener(v -> {
            String d = dream.getText() != null ? dream.getText().toString().trim() : "";
            if (d.isEmpty()) {
                dream.setError(getString(R.string.dream_required));
                return;
            }
            String n = note.getText() != null ? note.getText().toString().trim() : "";
            journalRepo.addEntry(d, n);
            dream.setText("");
            note.setText("");
            Toast.makeText(requireContext(), R.string.journal_saved_toast, Toast.LENGTH_SHORT).show();
        });
    }

    private void bindProfile(TextView name, TextView handle, TextView bio, UserProfileEntity p) {
        if (p == null) {
            return;
        }
        name.setText(p.displayName);
        handle.setText(p.handle);
        bio.setText(p.bio.isEmpty() ? getString(R.string.default_bio_hint) : p.bio);
    }
}
