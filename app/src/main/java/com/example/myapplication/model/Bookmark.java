package com.example.myapplication.model;

public class Bookmark {
    private long id;
    private String title;
    private String timeDate;
    private String location;
    private String type;
    private String description;
    private boolean isHighlighted;

    public Bookmark() {
        this.id = 0;
        this.title = "";
        this.timeDate = "";
        this.location = "";
        this.type = "";
        this.description = "";
        this.isHighlighted = false;
    }

    public Bookmark(long id, String title, String timeDate, String location, String type, String description, boolean isHighlighted) {
        this.id = id;
        this.title = title;
        this.timeDate = timeDate;
        this.location = location;
        this.type = type;
        this.description = description;
        this.isHighlighted = isHighlighted;
    }

    public Bookmark(String title, String timeDate, String location, String type, String description, boolean isHighlighted) {
        this.id = 0;
        this.title = title;
        this.timeDate = timeDate;
        this.location = location;
        this.type = type;
        this.description = description;
        this.isHighlighted = isHighlighted;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getTimeDate() {
        return timeDate;
    }

    public void setTimeDate(String timeDate) {
        this.timeDate = timeDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isHighlighted() {
        return isHighlighted;
    }

    public void setHighlighted(boolean highlighted) {
        isHighlighted = highlighted;
    }
}