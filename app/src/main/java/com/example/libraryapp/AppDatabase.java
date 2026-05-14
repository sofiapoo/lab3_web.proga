package com.example.libraryapp;

import androidx.room.*;
import androidx.room.RoomDatabase;

@Database(entities = {Book.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract BookDAO bookDao();
}