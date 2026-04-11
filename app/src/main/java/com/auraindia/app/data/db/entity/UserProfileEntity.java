package com.auraindia.app.data.db.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_profile")
public class UserProfileEntity {

    @PrimaryKey
    public int id = 1;

    @NonNull
    public String displayName = "";

    @NonNull
    public String handle = "@aura_india";

    @NonNull
    public String bio = "";

    @NonNull
    public String email = "";
}
