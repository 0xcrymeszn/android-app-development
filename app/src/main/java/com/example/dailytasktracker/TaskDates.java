package com.example.dailytasktracker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;

public class TaskDates {
    // ISO dates (YYYY-MM-DD) are stored in SQLite so sorting works correctly.
    public static String group(Task task, LocalDate today) {
        if (task.isCompleted()) return "Completed";
        LocalDate due = LocalDate.parse(task.getDueDate());
        if (due.isBefore(today)) return "Overdue";
        if (due.equals(today)) return "Today's Tasks";
        return "Upcoming Tasks";
    }

    public static String display(String date) {
        return LocalDate.parse(date).format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
    }
}
