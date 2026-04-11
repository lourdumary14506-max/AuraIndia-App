package com.auraindia.app.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.auraindia.app.data.db.entity.SavedItemEntity;

import java.util.List;

@Dao
public interface SavedDao {

    @Query("SELECT * FROM saved_items ORDER BY savedAt DESC")
    LiveData<List<SavedItemEntity>> observeAll();

    @Query("SELECT * FROM saved_items WHERE product_id = :productId AND destination_id = :destinationId LIMIT 1")
    SavedItemEntity find(String productId, String destinationId);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(SavedItemEntity entity);

    @Query("DELETE FROM saved_items WHERE id = :id")
    void deleteById(long id);
}
