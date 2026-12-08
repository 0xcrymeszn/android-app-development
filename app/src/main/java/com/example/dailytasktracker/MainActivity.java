package com.example.dailytasktracker;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.time.LocalDate;
import java.util.ArrayList;

public class MainActivity extends Activity {
    private DatabaseHelper database;
    private LinearLayout taskList;
    private TextView progressText;
    private boolean refreshing;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        database = new DatabaseHelper(this);
        taskList = findViewById(R.id.taskList);
        progressText = findViewById(R.id.progressText);
        findViewById(R.id.addTaskButton).setOnClickListener(v ->
                startActivity(new Intent(this, AddTaskActivity.class)));
    }

    // Reload when returning from the Add Task or Task Details screen.
    @Override
    protected void onResume() {
        super.onResume();
        showTasks();
    }

    private void showTasks() {
        refreshing = true;
        try {
            taskList.removeAllViews();
            ArrayList<Task> tasks = database.getAllTasks();
            int completed = 0;
            for (Task task : tasks) {
                if (task.isCompleted()) completed++;
            }
            progressText.setText(getString(R.string.task_progress, completed, tasks.size()));
            if (tasks.isEmpty()) {
                TextView message = (TextView) getLayoutInflater().inflate(R.layout.empty_message, taskList, false);
                taskList.addView(message);
                return;
            }
            LocalDate today = LocalDate.now();
            addGroup("Overdue", tasks, today);
            addGroup("Today's Tasks", tasks, today);
            addGroup("Upcoming Tasks", tasks, today);
            addGroup("Completed", tasks, today);
        } finally {
            refreshing = false;
        }
    }

    private void addGroup(String groupName, ArrayList<Task> tasks, LocalDate today) {
        boolean headingAdded = false;
        for (Task task : tasks) {
            if (!TaskDates.group(task, today).equals(groupName)) continue;
            if (!headingAdded) {
                TextView heading = (TextView) getLayoutInflater().inflate(R.layout.section_heading, taskList, false);
                heading.setText(groupName);
                taskList.addView(heading);
                headingAdded = true;
            }
            addTaskRow(task);
        }
    }

    private void addTaskRow(Task task) {
        View row = getLayoutInflater().inflate(R.layout.item_task, taskList, false);
        TextView title = row.findViewById(R.id.rowTitle);
        TextView dueDate = row.findViewById(R.id.rowDueDate);
        CheckBox checkBox = row.findViewById(R.id.rowCheckBox);
        title.setText(task.getTitle());
        dueDate.setText(getString(R.string.due_label, TaskDates.display(task.getDueDate())));
        checkBox.setChecked(task.isCompleted());
        checkBox.setContentDescription(getString(R.string.toggle_task, task.getTitle()));
        if (task.isCompleted()) {
            title.setPaintFlags(title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        }
        checkBox.setOnCheckedChangeListener((button, checked) -> {
            if (refreshing) return;
            if (!database.setCompleted(task.getId(), checked)) {
                Toast.makeText(this, R.string.save_failed, Toast.LENGTH_SHORT).show();
            }
            showTasks();
        });
        row.findViewById(R.id.rowDetails).setOnClickListener(v -> {
            Intent intent = new Intent(this, TaskDetailsActivity.class);
            intent.putExtra("task_id", task.getId());
            startActivity(intent);
        });
        taskList.addView(row);
    }

    @Override
    protected void onDestroy() {
        database.close();
        super.onDestroy();
    }
}
