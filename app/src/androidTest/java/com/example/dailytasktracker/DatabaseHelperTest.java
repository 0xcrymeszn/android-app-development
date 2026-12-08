package com.example.dailytasktracker;

import android.content.Context;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class DatabaseHelperTest {
    @Test
    public void taskCanBeCreatedEditedCompletedAndDeleted() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        String name = "task_test.db";
        context.deleteDatabase(name);
        DatabaseHelper db = new DatabaseHelper(context, name);
        try {
            long id = db.addTask("Study", "Read chapter 4", "2026-11-25");
            assertTrue(id > 0);
            assertEquals("Study", db.getTask(id).getTitle());
            assertTrue(db.setCompleted(id, true));
            assertTrue(db.updateTask(id, "Study for exam", "Read chapter 5", "2026-12-01"));
            db.close();
            // Reopen the same database to verify the task was saved on disk.
            db = new DatabaseHelper(context, name);
            assertEquals("Study for exam", db.getTask(id).getTitle());
            assertEquals("2026-12-01", db.getTask(id).getDueDate());
            assertTrue(db.getTask(id).isCompleted());
            assertEquals(1, db.getAllTasks().size());
            assertTrue(db.deleteTask(id));
            assertNull(db.getTask(id));
        } finally {
            db.close();
            context.deleteDatabase(name);
        }
    }
}
