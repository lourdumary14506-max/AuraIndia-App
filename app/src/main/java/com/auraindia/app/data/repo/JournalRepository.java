package com.auraindia.app.data.repo;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.auraindia.app.data.db.AppDatabase;
import com.auraindia.app.data.db.entity.JournalEntryEntity;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class JournalRepository {

    private static volatile JournalRepository INSTANCE;
    private final Executor io = Executors.newSingleThreadExecutor();
    private final AppDatabase db;

    private JournalRepository(Context context) {
        db = AppDatabase.getInstance(context);
    }

    public static JournalRepository getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (JournalRepository.class) {
                if (INSTANCE == null) {
                    INSTANCE = new JournalRepository(context.getApplicationContext());
                }
            }
        }
        return INSTANCE;
    }

    public LiveData<List<JournalEntryEntity>> observeJournal() {
        return db.journalDao().observeAll();
    }

    public void addEntry(String dreamPlace, String note) {
        io.execute(() -> {
            JournalEntryEntity e = new JournalEntryEntity();
            e.dreamPlace = dreamPlace != null ? dreamPlace : "";
            e.note = note != null ? note : "";
            e.createdAt = System.currentTimeMillis();
            db.journalDao().insert(e);
        });
    }

    public void deleteEntry(long id) {
        io.execute(() -> db.journalDao().deleteById(id));
    }
}
