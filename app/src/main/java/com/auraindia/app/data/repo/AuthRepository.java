package com.auraindia.app.data.repo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import androidx.annotation.NonNull;

import com.auraindia.app.R;
import com.auraindia.app.data.db.AppDatabase;
import com.auraindia.app.data.db.entity.UserCredentialEntity;
import com.auraindia.app.data.db.entity.UserProfileEntity;
import com.auraindia.app.data.util.PasswordHasher;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class AuthRepository {

    public interface AuthCallback {
        void onSuccess();

        void onError(@NonNull String message);
    }

    private static final String PREF_SESSION = "aura_session";
    private static final String KEY_LOGGED_IN = "logged_in";

    private static volatile AuthRepository INSTANCE;
    private final AppDatabase db;
    private final Context appContext;
    private final Executor io = Executors.newSingleThreadExecutor();
    private final Handler main = new Handler(Looper.getMainLooper());

    private AuthRepository(Context context) {
        appContext = context.getApplicationContext();
        db = AppDatabase.getInstance(context);
    }

    public static AuthRepository getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AuthRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new AuthRepository(context.getApplicationContext());
                }
            }
        }
        return INSTANCE;
    }

    public boolean isLoggedIn() {
        return appContext.getSharedPreferences(PREF_SESSION, Context.MODE_PRIVATE)
                .getBoolean(KEY_LOGGED_IN, false);
    }

    public void setLoggedIn(boolean loggedIn) {
        appContext.getSharedPreferences(PREF_SESSION, Context.MODE_PRIVATE)
                .edit()
                .putBoolean(KEY_LOGGED_IN, loggedIn)
                .apply();
    }

    public void logout() {
        setLoggedIn(false);
    }

    public void login(@NonNull String email, @NonNull String password, @NonNull AuthCallback callback) {
        io.execute(() -> {
            UserCredentialEntity stored = db.credentialDao().getSync();
            if (stored == null) {
                postError(callback, R.string.auth_no_account);
                return;
            }
            String normalized = normalizeEmail(email);
            if (!normalized.equals(stored.email)) {
                postError(callback, R.string.auth_invalid_login);
                return;
            }
            String hash = PasswordHasher.hash(normalized, password);
            if (!hash.equals(stored.passwordHash)) {
                postError(callback, R.string.auth_invalid_login);
                return;
            }
            setLoggedIn(true);
            main.post(callback::onSuccess);
        });
    }

    public void register(@NonNull String displayName, @NonNull String email, @NonNull String password,
                         @NonNull AuthCallback callback) {
        io.execute(() -> {
            if (db.credentialDao().getSync() != null) {
                postError(callback, R.string.auth_account_exists);
                return;
            }
            String normalized = normalizeEmail(email);
            UserCredentialEntity c = new UserCredentialEntity();
            c.id = 1;
            c.email = normalized;
            c.passwordHash = PasswordHasher.hash(normalized, password);
            c.registerName = displayName.trim();
            db.credentialDao().insert(c);

            UserProfileEntity p = db.profileDao().getProfileSync();
            if (p == null) {
                p = new UserProfileEntity();
                p.id = 1;
            }
            p.displayName = displayName.trim();
            p.email = normalized;
            String local = localPartFromEmail(normalized);
            p.handle = "@" + local;
            db.profileDao().insert(p);

            setLoggedIn(true);
            main.post(callback::onSuccess);
        });
    }

    private void postError(AuthCallback callback, int stringRes) {
        main.post(() -> callback.onError(appContext.getString(stringRes)));
    }

    @NonNull
    public static String normalizeEmail(String email) {
        return email.trim().toLowerCase(java.util.Locale.US);
    }

    @NonNull
    private static String localPartFromEmail(String normalizedEmail) {
        int at = normalizedEmail.indexOf('@');
        String local = at > 0 ? normalizedEmail.substring(0, at) : normalizedEmail;
        local = local.replaceAll("[^a-zA-Z0-9_]", "");
        if (local.length() < 2) {
            local = "traveller";
        }
        return local;
    }
}
