package com.example.myapplication33333311111;

import java.util.UUID;

public class Note {
    private String id;
    private String title;
    private String description;

    public Note(String title, String description) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
}