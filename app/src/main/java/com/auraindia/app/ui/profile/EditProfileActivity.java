package com.auraindia.app.ui.profile;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LiveData;

import com.auraindia.app.R;
import com.auraindia.app.data.db.entity.UserProfileEntity;
import com.auraindia.app.data.repo.ProfileRepository;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class EditProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> getOnBackPressedDispatcher().onBackPressed());

        TextInputEditText inputName = findViewById(R.id.inputName);
        TextInputEditText inputHandle = findViewById(R.id.inputHandle);
        TextInputEditText inputBio = findViewById(R.id.inputBio);
        TextInputEditText inputEmail = findViewById(R.id.inputEmail);
        MaterialButton save = findViewById(R.id.btnSave);

        ProfileRepository repo = ProfileRepository.getInstance(this);
        LiveData<UserProfileEntity> live = repo.observeProfile();
        live.observe(this, p -> {
            if (p == null) {
                return;
            }
            inputName.setText(p.displayName);
            inputHandle.setText(p.handle);
            inputBio.setText(p.bio);
            inputEmail.setText(p.email);
        });

        save.setOnClickListener(v -> {
            String name = textOf(inputName);
            String handle = textOf(inputHandle);
            String bio = textOf(inputBio);
            String email = textOf(inputEmail);
            repo.updateProfile(name, handle, bio, email);
            Toast.makeText(this, R.string.profile_updated_toast, Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private static String textOf(TextInputEditText e) {
        return e.getText() != null ? e.getText().toString().trim() : "";
    }
}
