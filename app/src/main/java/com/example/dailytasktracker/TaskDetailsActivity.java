package com.example.dailytasktracker;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

public class TaskDetailsActivity extends Activity {
    private DatabaseHelper database;
    private long taskId;
    private CheckBox completedCheckBox;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_details);
        database = new DatabaseHelper(this);
        taskId = getIntent().getLongExtra("task_id", -1);
        completedCheckBox = findViewById(R.id.completedCheckBox);
        findViewById(R.id.backButton).setOnClickListener(v -> finish());
        findViewById(R.id.editButton).setOnClickListener(v -> {
            Intent intent = new Intent(this, AddTaskActivity.class);
            intent.putExtra("task_id", taskId);
            startActivity(intent);
        });
        findViewById(R.id.deleteButton).setOnClickListener(v -> confirmDelete());
    }

    @Override
    protected void onResume() {
        super.onResume();
        showTask();
    }

    private void showTask() {
        Task task = database.getTask(taskId);
        if (task == null) {
            Toast.makeText(this, R.string.task_missing, Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        TextView title = findViewById(R.id.detailTitle);
        TextView description = findViewById(R.id.detailDescription);
        TextView dueDate = findViewById(R.id.detailDueDate);
        title.setText(task.getTitle());
        description.setText(task.getDescription().isEmpty() ? getString(R.string.no_description) : task.getDescription());
        dueDate.setText(TaskDates.display(task.getDueDate()));
        // Remove the old listener before displaying the saved value.
        completedCheckBox.setOnCheckedChangeListener(null);
        completedCheckBox.setChecked(task.isCompleted());
        completedCheckBox.setOnCheckedChangeListener((button, checked) -> {
            if (!database.setCompleted(taskId, checked)) {
                Toast.makeText(this, R.string.save_failed, Toast.LENGTH_SHORT).show();
                showTask();
            }
        });
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.delete_task)
                .setMessage(R.string.delete_message)
                .setNegativeButton(R.string.cancel, null)
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    if (database.deleteTask(taskId)) {
                        Toast.makeText(this, R.string.task_deleted, Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, R.string.save_failed, Toast.LENGTH_SHORT).show();
                        showTask();
                    }
                })
                .show();
    }

    @Override
    protected void onDestroy() {
        database.close();
        super.onDestroy();
    }
}
