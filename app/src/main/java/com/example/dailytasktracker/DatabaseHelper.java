package com.example.dailytasktracker;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;

// SQLiteOpenHelper creates the database the first time the app needs it.
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "daily_tasks.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE = "tasks";

    public DatabaseHelper(Context context) {
        this(context, DATABASE_NAME);
    }

    // A separate database name can be used for testing.
    DatabaseHelper(Context context, String databaseName) {
        super(context, databaseName, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tasks (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "title TEXT NOT NULL, " +
                "description TEXT NOT NULL DEFAULT '', " +
                "due_date TEXT NOT NULL, " +
                "completed INTEGER NOT NULL DEFAULT 0 CHECK(completed IN (0, 1)))");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Version 1 has no migrations yet. Add ALTER TABLE statements for future versions.
        throw new IllegalStateException("Database upgrade not implemented");
    }

    // CREATE: add a new task and return its ID.
    public long addTask(String title, String description, String dueDate) {
        ContentValues values = taskValues(title, description, dueDate);
        values.put("completed", 0);
        return getWritableDatabase().insert(TABLE, null, values);
    }

    // READ: get all tasks in due date order.
    public ArrayList<Task> getAllTasks() {
        ArrayList<Task> tasks = new ArrayList<>();
        try (Cursor cursor = getReadableDatabase().query(TABLE, null, null, null,
                null, null, "due_date ASC, id ASC")) {
            while (cursor.moveToNext()) {
                tasks.add(readTask(cursor));
            }
        }
        return tasks;
    }

    public Task getTask(long id) {
        try (Cursor cursor = getReadableDatabase().query(TABLE, null, "id = ?",
                new String[]{String.valueOf(id)}, null, null, null)) {
            if (cursor.moveToFirst()) {
                return readTask(cursor);
            }
        }
        return null;
    }

    // UPDATE: change the task information without changing its completion status.
    public boolean updateTask(long id, String title, String description, String dueDate) {
        return getWritableDatabase().update(TABLE, taskValues(title, description, dueDate),
                "id = ?", new String[]{String.valueOf(id)}) == 1;
    }

    public boolean setCompleted(long id, boolean completed) {
        ContentValues values = new ContentValues();
        values.put("completed", completed ? 1 : 0);
        return getWritableDatabase().update(TABLE, values, "id = ?",
                new String[]{String.valueOf(id)}) == 1;
    }

    // DELETE: only remove the task with the selected ID.
    public boolean deleteTask(long id) {
        return getWritableDatabase().delete(TABLE, "id = ?",
                new String[]{String.valueOf(id)}) == 1;
    }

    private ContentValues taskValues(String title, String description, String dueDate) {
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("description", description);
        values.put("due_date", dueDate);
        return values;
    }

    private Task readTask(Cursor cursor) {
        return new Task(
                cursor.getLong(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("title")),
                cursor.getString(cursor.getColumnIndexOrThrow("description")),
                cursor.getString(cursor.getColumnIndexOrThrow("due_date")),
                cursor.getInt(cursor.getColumnIndexOrThrow("completed")) == 1);
    }
}
