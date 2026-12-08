package com.example.dailytasktracker;

// This class represents one task from the database.
public class Task {
    private final long id;
    private final String title;
    private final String description;
    private final String dueDate;
    private final boolean completed;

    public Task(long id, String title, String description, String dueDate, boolean completed) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getDueDate() { return dueDate; }
    public boolean isCompleted() { return completed; }
}
