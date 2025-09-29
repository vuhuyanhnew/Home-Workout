package com.example.myapplication;

class Exercise {
    private String name;
    private String duration;
    private int thumbnailResId;

    public Exercise(String name, String duration, int thumbnailResId) {
        this.name = name;
        this.duration = duration;
        this.thumbnailResId = thumbnailResId;
    }

    public String getName() {
        return name;
    }

    public String getDuration() {
        return duration;
    }

    public int getThumbnailResId() {
        return thumbnailResId;
    }
}
