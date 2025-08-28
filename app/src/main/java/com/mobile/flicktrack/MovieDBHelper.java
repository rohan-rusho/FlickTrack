package com.mobile.flicktrack;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public class MovieDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "movies.db";
    private static final int DATABASE_VERSION = 1;

    private static final String TABLE_MOVIES = "movies";
    private static final String COLUMN_ID = "id";
    private static final String COLUMN_TITLE = "title";
    private static final String COLUMN_NOTE = "note";
    private static final String COLUMN_WATCHED = "watched";
    private static final String COLUMN_FAVORITE = "favorite";
    private static final String COLUMN_USER_ADDED = "user_added"; // 1 = user added, 0 = preloaded

    public MovieDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_MOVIES + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                COLUMN_TITLE + " TEXT," +
                COLUMN_NOTE + " TEXT," +
                COLUMN_WATCHED + " INTEGER DEFAULT 0," +
                COLUMN_FAVORITE + " INTEGER DEFAULT 0," +
                COLUMN_USER_ADDED + " INTEGER DEFAULT 0" +
                ")";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MOVIES);
        onCreate(db);
    }

    // Add a new movie (user-added)
    public void addMovie(Movie movie) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, movie.getTitle());
        values.put(COLUMN_NOTE, movie.getNote());
        values.put(COLUMN_WATCHED, movie.isWatched() ? 1 : 0);
        values.put(COLUMN_FAVORITE, movie.isFavorite() ? 1 : 0);
        values.put(COLUMN_USER_ADDED, 1); // mark as user-added
        db.insert(TABLE_MOVIES, null, values);
        db.close();
    }

    // Update existing movie
    public void updateMovie(Movie movie) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, movie.getTitle());
        values.put(COLUMN_NOTE, movie.getNote());
        values.put(COLUMN_WATCHED, movie.isWatched() ? 1 : 0);
        values.put(COLUMN_FAVORITE, movie.isFavorite() ? 1 : 0);
        db.update(TABLE_MOVIES, values, COLUMN_ID + "=?", new String[]{String.valueOf(movie.getId())});
        db.close();
    }

    // Delete movie
    public void deleteMovie(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_MOVIES, COLUMN_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Get all movies (preloaded + user added)
    public List<Movie> getAllMovies() {
        List<Movie> movies = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MOVIES, null);

        if (cursor.moveToFirst()) {
            do {
                movies.add(cursorToMovie(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return movies;
    }

    // Get only user-added movies
    public List<Movie> getUserMovies() {
        List<Movie> movies = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_MOVIES + " WHERE " + COLUMN_USER_ADDED + "=1", null);

        if (cursor.moveToFirst()) {
            do {
                movies.add(cursorToMovie(cursor));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return movies;
    }

    // Add all preloaded movies from resources
    public void addSampleMovies(Context context) {
        if (getAllMovies().isEmpty()) {
            addMoviesFromArray(context, R.array.hollywood_movies, "Hollywood");
            addMoviesFromArray(context, R.array.bollywood_movies, "Bollywood");
            addMoviesFromArray(context, R.array.bangla_movies, "Bangla");
        }
    }

    // Helper: add movies from string-array
    private void addMoviesFromArray(Context context, int arrayResId, String category) {
        String[] movies = context.getResources().getStringArray(arrayResId);
        for (String title : movies) {
            addPreloadedMovie(title, category + " movie", 0);
        }
    }

    // Insert a preloaded movie into DB
    private void addPreloadedMovie(String title, String note, int userAdded) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_TITLE, title);
        values.put(COLUMN_NOTE, note);
        values.put(COLUMN_WATCHED, 0);
        values.put(COLUMN_FAVORITE, 0);
        values.put(COLUMN_USER_ADDED, userAdded); // 0 for preloaded
        db.insert(TABLE_MOVIES, null, values);
        db.close();
    }

    // Convert cursor to Movie object
    private Movie cursorToMovie(Cursor cursor) {
        Movie movie = new Movie();
        movie.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)));
        movie.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE)));
        movie.setNote(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_NOTE)));
        movie.setWatched(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_WATCHED)) == 1);
        movie.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_FAVORITE)) == 1);
        return movie;
    }
}
