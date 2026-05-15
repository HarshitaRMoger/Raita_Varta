package com.example.raithavarta.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {CropTip.class}, version = 1, exportSchema = false)
public abstract class RaithaDatabase extends RoomDatabase {
    private static volatile RaithaDatabase instance;

    public abstract CropTipDao cropTipDao();

    public static RaithaDatabase getInstance(Context context) {
        if (instance == null) {
            synchronized (RaithaDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    RaithaDatabase.class,
                                    "raitha_varta.db")
                            .allowMainThreadQueries()
                            .build();
                }
            }
        }
        return instance;
    }
}
