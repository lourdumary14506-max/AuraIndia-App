package com.auraindia.app;

import android.app.Application;

import com.auraindia.app.data.db.AppDatabase;
import com.auraindia.app.data.repo.ProfileRepository;

public class AuraApplication extends Application {

    @Override
    public void onCreate() {
        super.onCreate();
        AppDatabase.getInstance(this);
        ProfileRepository.getInstance(this).ensureDefaultProfile();
    }
}
