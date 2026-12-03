package com.example.myapplication.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.myapplication.model.Bookmark;

import java.util.ArrayList;
import java.util.List;

public class BookmarkDatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "PinBook.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_BOOKMARKS = "bookmarks";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_TITLE = "title";
    public static final String COLUMN_TIME_DATE = "time_date";
    public static final String COLUMN_LOCATION = "location";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_IS_HIGHLIGHTED = "is_highlighted";

    public BookmarkDatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableQuery = "CREATE TABLE " + TABLE_BOOKMARKS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TITLE + " TEXT NOT NULL, " +
                COLUMN_TIME_DATE + " TEXT NOT NULL, " +
                COLUMN_LOCATION + " TEXT NOT NULL, " +
                COLUMN_TYPE + " TEXT NOT NULL, " +
                COLUMN_DESCRIPTION + " TEXT NOT NULL, " +
                COLUMN_IS_HIGHLIGHTED + " INTEGER NOT NULL DEFAULT 0" +
                ")";
        db.execSQL(createTableQuery);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOKMARKS);
        onCreate(db);
    }

    public long insertBookmark(Bookmark bookmark) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, bookmark.getTitle());
        values.put(COLUMN_TIME_DATE, bookmark.getTimeDate());
        values.put(COLUMN_LOCATION, bookmark.getLocation());
        values.put(COLUMN_TYPE, bookmark.getType());
        values.put(COLUMN_DESCRIPTION, bookmark.getDescription());
        values.put(COLUMN_IS_HIGHLIGHTED, bookmark.isHighlighted() ? 1 : 0);

        return db.insert(TABLE_BOOKMARKS, null, values);
    }

    public int updateBookmark(Bookmark bookmark) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, bookmark.getTitle());
        values.put(COLUMN_TIME_DATE, bookmark.getTimeDate());
        values.put(COLUMN_LOCATION, bookmark.getLocation());
        values.put(COLUMN_TYPE, bookmark.getType());
        values.put(COLUMN_DESCRIPTION, bookmark.getDescription());
        values.put(COLUMN_IS_HIGHLIGHTED, bookmark.isHighlighted() ? 1 : 0);

        return db.update(TABLE_BOOKMARKS, values, COLUMN_ID + " = ?", new String[]{String.valueOf(bookmark.getId())});
    }

    public int deleteBookmark(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        return db.delete(TABLE_BOOKMARKS, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    public Bookmark getBookmarkById(long id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_BOOKMARKS,
                null,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)},
                null,
                null,
                null
        );

        if (cursor != null && cursor.moveToFirst()) {
            String title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE));
            String timeDate = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TIME_DATE));
            String location = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_LOCATION));
            String type = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TYPE));
            String description = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION));
            boolean isHighlighted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_HIGHLIGHTED)) == 1;

            cursor.close();
            return new Bookmark(id, title, timeDate, location, type, description, isHighlighted);
        }

        if (cursor != null) {
            cursor.close();
        }
        return null;
    }

    public List<Bookmark> getAllBookmarks() {
        List<Bookmark> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(
                TABLE_BOOKMARKS,
                null,
                null,
                null,
                null,
                null,
                COLUMN_ID + " DESC"
        );

        if (cursor != null) {
            int idIndex = cursor.getColumnIndexOrThrow(COLUMN_ID);
            int titleIndex = cursor.getColumnIndexOrThrow(COLUMN_TITLE);
            int timeDateIndex = cursor.getColumnIndexOrThrow(COLUMN_TIME_DATE);
            int locationIndex = cursor.getColumnIndexOrThrow(COLUMN_LOCATION);
            int typeIndex = cursor.getColumnIndexOrThrow(COLUMN_TYPE);
            int descIndex = cursor.getColumnIndexOrThrow(COLUMN_DESCRIPTION);
            int highlightIndex = cursor.getColumnIndexOrThrow(COLUMN_IS_HIGHLIGHTED);

            while (cursor.moveToNext()) {
                long id = cursor.getLong(idIndex);
                String title = cursor.getString(titleIndex);
                String timeDate = cursor.getString(timeDateIndex);
                String location = cursor.getString(locationIndex);
                String type = cursor.getString(typeIndex);
                String description = cursor.getString(descIndex);
                boolean isHighlighted = cursor.getInt(highlightIndex) == 1;

                list.add(new Bookmark(id, title, timeDate, location, type, description, isHighlighted));
            }
            cursor.close();
        }
        return list;
    }

    public void seedInitialDataIfEmpty() {
        if (getAllBookmarks().isEmpty()) {
            insertBookmark(new Bookmark(
                    "Paris Getaway",
                    "10:30 AM - Oct 24",
                    "Paris, France",
                    "Travel",
                    "Visited the Eiffel Tower and Louvre Museum",
                    true
            ));
            insertBookmark(new Bookmark(
                    "Tech Conference 2025",
                    "09:00 AM - Nov 12",
                    "San Francisco, CA",
                    "Work",
                    "Keynote presentation on Android development and AI",
                    false
            ));
            insertBookmark(new Bookmark(
                    "Sushi Dinner Spot",
                    "07:30 PM - Nov 15",
                    "Tokyo, Japan",
                    "Food",
                    "Best omakase sushi experience downtown",
                    false
            ));
            insertBookmark(new Bookmark(
                    "Hiking Adventure",
                    "08:00 AM - Dec 01",
                    "Swiss Alps",
                    "Outdoor",
                    "Mountain trail walk and scenic photography views",
                    false
            ));
        }
    }
}