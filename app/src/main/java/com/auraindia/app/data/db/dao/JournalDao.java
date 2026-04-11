package com.auraindia.app.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.auraindia.app.data.db.entity.JournalEntryEntity;

import java.util.List;

@Dao
public interface JournalDao {

    @Query("SELECT * FROM journal_entries ORDER BY createdAt DESC")
    LiveData<List<JournalEntryEntity>> observeAll();

    @Insert
    long insert(JournalEntryEntity entity);

    @Query("DELETE FROM journal_entries WHERE id = :id")
    void deleteById(long id);
}
