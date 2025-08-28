package com.mobile.flicktrack;

public class Movie {
    private int id;
    private String title;
    private String note;
    private boolean favorite;
    private boolean watched;

    public Movie(int id, String title, String note, boolean favorite, boolean watched) {
        this.id = id;
        this.title = title;
        this.note = note;
        this.favorite = favorite;
        this.watched = watched;
    }
    public Movie() {}
    public Movie(String title, String note) {
        this.title = title;
        this.note = note;
        this.favorite = false;
        this.watched = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getNote() { return note; }
    public boolean isFavorite() { return favorite; }
    public boolean isWatched() { return watched; }

    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setNote(String note) { this.note = note; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
    public void setWatched(boolean watched) { this.watched = watched; }
}
