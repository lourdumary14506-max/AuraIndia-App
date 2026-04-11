package com.auraindia.app.ui;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.auraindia.app.R;
import com.auraindia.app.data.repo.AuthRepository;
import com.auraindia.app.ui.fragment.CartFragment;
import com.auraindia.app.ui.fragment.GalleryFragment;
import com.auraindia.app.ui.fragment.HomeFragment;
import com.auraindia.app.ui.fragment.ProfileFragment;
import com.auraindia.app.ui.fragment.TypesFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (!AuthRepository.getInstance(this).isLoggedIn()) {
            startActivity(new Intent(this, AuthActivity.class));
            finish();
            return;
        }
        setContentView(R.layout.activity_main);

        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) {
                replace(new HomeFragment());
                return true;
            }
            if (id == R.id.nav_types) {
                replace(new TypesFragment());
                return true;
            }
            if (id == R.id.nav_gallery) {
                replace(new GalleryFragment());
                return true;
            }
            if (id == R.id.nav_cart) {
                replace(new CartFragment());
                return true;
            }
            if (id == R.id.nav_profile) {
                replace(new ProfileFragment());
                return true;
            }
            return false;
        });

        if (savedInstanceState == null) {
            bottomNavigation.setSelectedItemId(R.id.nav_home);
        }
    }

    public void selectNavigationTab(int menuItemId) {
        BottomNavigationView bottomNavigation = findViewById(R.id.bottomNavigation);
        bottomNavigation.setSelectedItemId(menuItemId);
    }

    private void replace(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
