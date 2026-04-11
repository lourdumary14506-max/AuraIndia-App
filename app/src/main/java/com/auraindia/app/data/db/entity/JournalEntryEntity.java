package com.auraindia.app.data.db.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "journal_entries")
public class JournalEntryEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String dreamPlace = "";

    @NonNull
    public String note = "";

    public long createdAt;
}
