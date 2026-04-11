package com.auraindia.app.data.db;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.auraindia.app.data.db.dao.CartDao;
import com.auraindia.app.data.db.dao.CredentialDao;
import com.auraindia.app.data.db.dao.JournalDao;
import com.auraindia.app.data.db.dao.ProfileDao;
import com.auraindia.app.data.db.dao.SavedDao;
import com.auraindia.app.data.db.entity.CartLineEntity;
import com.auraindia.app.data.db.entity.JournalEntryEntity;
import com.auraindia.app.data.db.entity.SavedItemEntity;
import com.auraindia.app.data.db.entity.UserCredentialEntity;
import com.auraindia.app.data.db.entity.UserProfileEntity;

@Database(
        entities = {
                CartLineEntity.class,
                SavedItemEntity.class,
                JournalEntryEntity.class,
                UserProfileEntity.class,
                UserCredentialEntity.class
        },
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(@NonNull SupportSQLiteDatabase db) {
            db.execSQL("CREATE TABLE IF NOT EXISTS `user_credentials` "
                    + "(`id` INTEGER NOT NULL, `email` TEXT NOT NULL, `passwordHash` TEXT NOT NULL, "
                    + "`registerName` TEXT NOT NULL, PRIMARY KEY(`id`))");
        }
    };

    private static volatile AppDatabase INSTANCE;

    public abstract CartDao cartDao();

    public abstract SavedDao savedDao();

    public abstract JournalDao journalDao();

    public abstract ProfileDao profileDao();

    public abstract CredentialDao credentialDao();

    public static AppDatabase getInstance(@NonNull Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "aura_india.db"
                            )
                            .addMigrations(MIGRATION_1_2)
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
