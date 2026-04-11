package com.auraindia.app.data.db.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.auraindia.app.data.db.entity.CartLineEntity;

import java.util.List;

@Dao
public interface CartDao {

    @Query("SELECT * FROM cart_lines ORDER BY id DESC")
    LiveData<List<CartLineEntity>> observeAll();

    @Query("SELECT * FROM cart_lines WHERE product_id = :productId AND destination_id = :destinationId LIMIT 1")
    CartLineEntity findLine(String productId, String destinationId);

    @Query("SELECT * FROM cart_lines WHERE id = :id LIMIT 1")
    CartLineEntity getById(long id);

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insert(CartLineEntity entity);

    @Update
    void update(CartLineEntity entity);

    @Delete
    void delete(CartLineEntity entity);

    @Query("DELETE FROM cart_lines")
    void clearAll();
}
