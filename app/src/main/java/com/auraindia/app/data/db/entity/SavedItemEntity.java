package com.auraindia.app.data.db.entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "saved_items",
        indices = {@Index(value = {"product_id", "destination_id"}, unique = true)}
)
public class SavedItemEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @ColumnInfo(name = "product_id")
    @NonNull
    public String productId = "";

    @ColumnInfo(name = "destination_id")
    @NonNull
    public String destinationId = "";

    @ColumnInfo(name = "destination_name")
    @NonNull
    public String destinationName = "";

    @NonNull
    public String title = "";

    @NonNull
    public String category = "";

    public double price;

    @NonNull
    public String imageUrl = "";

    @ColumnInfo(name = "fallback_res")
    public int fallbackDrawableRes;

    public long savedAt;
}
