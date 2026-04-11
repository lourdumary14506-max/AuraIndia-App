package com.auraindia.app.data.db.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.auraindia.app.data.db.entity.UserCredentialEntity;

@Dao
public interface CredentialDao {

    @Query("SELECT * FROM user_credentials WHERE id = 1 LIMIT 1")
    UserCredentialEntity getSync();

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(UserCredentialEntity entity);
}
