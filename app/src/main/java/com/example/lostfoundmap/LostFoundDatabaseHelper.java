package com.example.lostfoundmap;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class LostFoundDatabaseHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "lost_found_map.db";
    private static final int DB_VERSION = 1;

    public LostFoundDatabaseHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE items (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "postType TEXT, " +
                "name TEXT, " +
                "phone TEXT, " +
                "description TEXT, " +
                "date TEXT, " +
                "locationName TEXT, " +
                "latitude REAL, " +
                "longitude REAL, " +
                "category TEXT, " +
                "timestamp TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS items");
        onCreate(db);
    }

    public void insertItem(String postType, String name, String phone, String description,
                           String date, String locationName, double latitude, double longitude,
                           String category) {
        String timestamp = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                .format(new Date());

        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("INSERT INTO items (postType, name, phone, description, date, locationName, latitude, longitude, category, timestamp) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
                new Object[]{postType, name, phone, description, date, locationName, latitude, longitude, category, timestamp});
    }

    public ArrayList<LostFoundItem> getAllItems() {
        ArrayList<LostFoundItem> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items ORDER BY id DESC", null);

        while (cursor.moveToNext()) {
            list.add(new LostFoundItem(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getDouble(7),
                    cursor.getDouble(8),
                    cursor.getString(9),
                    cursor.getString(10)
            ));
        }

        cursor.close();
        return list;
    }

    public LostFoundItem getItemById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM items WHERE id = ?", new String[]{String.valueOf(id)});

        if (cursor.moveToFirst()) {
            LostFoundItem item = new LostFoundItem(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getString(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getDouble(7),
                    cursor.getDouble(8),
                    cursor.getString(9),
                    cursor.getString(10)
            );
            cursor.close();
            return item;
        }

        cursor.close();
        return null;
    }

    public void deleteItem(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.execSQL("DELETE FROM items WHERE id = ?", new Object[]{id});
    }
}