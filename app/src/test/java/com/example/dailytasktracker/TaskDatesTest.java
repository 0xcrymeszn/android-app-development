package com.example.dailytasktracker;

import org.junit.Test;
import java.time.LocalDate;
import static org.junit.Assert.assertEquals;

public class TaskDatesTest {
    @Test
    public void groupsTasksByDueDateAndCompletion() {
        LocalDate today = LocalDate.of(2026, 11, 20);
        assertEquals("Overdue", TaskDates.group(new Task(1, "A", "", "2026-11-19", false), today));
        assertEquals("Today's Tasks", TaskDates.group(new Task(2, "B", "", "2026-11-20", false), today));
        assertEquals("Upcoming Tasks", TaskDates.group(new Task(3, "C", "", "2026-11-21", false), today));
        assertEquals("Completed", TaskDates.group(new Task(4, "D", "", "2026-11-19", true), today));
    }
}
