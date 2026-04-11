package com.auraindia.app.data.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.auraindia.app.R;
import com.auraindia.app.data.db.AppDatabase;
import com.auraindia.app.data.db.entity.UserProfileEntity;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ProfileRepository {

    private static volatile ProfileRepository INSTANCE;
    private final Executor io = Executors.newSingleThreadExecutor();
    private final AppDatabase db;
    private final Context appContext;

    private ProfileRepository(Context context) {
        appContext = context.getApplicationContext();
        db = AppDatabase.getInstance(context);
    }

    public static ProfileRepository getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (ProfileRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new ProfileRepository(context.getApplicationContext());
                }
            }
        }
        return INSTANCE;
    }

    public LiveData<UserProfileEntity> observeProfile() {
        return db.profileDao().observeProfile();
    }

    public void ensureDefaultProfile() {
        io.execute(() -> {
            UserProfileEntity existing = db.profileDao().getProfileSync();
            String defaultName = appContext.getString(R.string.default_display_name);
            if (existing == null) {
                UserProfileEntity p = new UserProfileEntity();
                p.id = 1;
                p.displayName = defaultName;
                p.handle = "@aura_india";
                p.bio = "Exploring India, one journey at a time.";
                p.email = "";
                db.profileDao().insert(p);
            } else if ("Anushka".equals(existing.displayName)) {
                existing.displayName = defaultName;
                db.profileDao().update(existing);
            }
        });
    }

    public void updateProfile(String name, String handle, String bio, String email) {
        io.execute(() -> {
            UserProfileEntity p = db.profileDao().getProfileSync();
            if (p == null) {
                p = new UserProfileEntity();
                p.id = 1;
            }
            p.displayName = name != null ? name : "";
            p.handle = handle != null ? handle : "";
            p.bio = bio != null ? bio : "";
            p.email = email != null ? email : "";
            db.profileDao().insert(p);
        });
    }
}
