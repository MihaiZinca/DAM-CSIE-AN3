package com.example.seminar11;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Angajat.class},version = 1)
public abstract class AppDB extends RoomDatabase {

    abstract UserDAO userDAO();
}
