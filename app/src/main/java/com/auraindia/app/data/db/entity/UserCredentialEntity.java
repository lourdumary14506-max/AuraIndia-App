package com.auraindia.app.data.db.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "user_credentials")
public class UserCredentialEntity {

    @PrimaryKey
    public int id = 1;

    @NonNull
    public String email = "";

    @NonNull
    public String passwordHash = "";

    @NonNull
    public String registerName = "";
}
