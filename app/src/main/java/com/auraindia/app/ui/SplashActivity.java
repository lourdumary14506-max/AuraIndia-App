package com.auraindia.app.ui;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.appcompat.app.AppCompatActivity;

import com.auraindia.app.R;
import com.auraindia.app.data.repo.AuthRepository;

public class SplashActivity extends AppCompatActivity {

    private static final long DELAY_MS = 2200L;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        View logo = findViewById(R.id.splashLogo);
        ObjectAnimator anim = ObjectAnimator.ofFloat(logo, View.TRANSLATION_Y, -28f, 28f);
        anim.setDuration(900);
        anim.setRepeatCount(4);
        anim.setRepeatMode(ObjectAnimator.REVERSE);
        anim.setInterpolator(new AccelerateDecelerateInterpolator());
        anim.start();

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Class<?> next = AuthRepository.getInstance(SplashActivity.this).isLoggedIn()
                    ? MainActivity.class
                    : AuthActivity.class;
            startActivity(new Intent(SplashActivity.this, next));
            finish();
        }, DELAY_MS);
    }
}
