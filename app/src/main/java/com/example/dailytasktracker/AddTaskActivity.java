package com.example.dailytasktracker;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import java.time.LocalDate;

// The same screen is used to add a new task or edit an existing one.
public class AddTaskActivity extends Activity {
    private DatabaseHelper database;
    private EditText titleInput;
    private EditText descriptionInput;
    private Button dateButton;
    private LocalDate dueDate;
    private long taskId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);
        database = new DatabaseHelper(this);
        titleInput = findViewById(R.id.titleInput);
        descriptionInput = findViewById(R.id.descriptionInput);
        dateButton = findViewById(R.id.dateButton);
        TextView heading = findViewById(R.id.formHeading);
        taskId = getIntent().getLongExtra("task_id", -1);
        dueDate = LocalDate.now();

        if (taskId != -1) {
            heading.setText(R.string.edit_task);
            Task task = database.getTask(taskId);
            if (task == null) {
                Toast.makeText(this, R.string.task_missing, Toast.LENGTH_SHORT).show();
                finish();
                return;
            }
            titleInput.setText(task.getTitle());
            descriptionInput.setText(task.getDescription());
            dueDate = LocalDate.parse(task.getDueDate());
        }
        // Keep the selected date if the device is rotated.
        if (savedInstanceState != null) {
            dueDate = LocalDate.parse(savedInstanceState.getString("due_date", dueDate.toString()));
        }
        showDate();
        dateButton.setOnClickListener(v -> chooseDate());
        findViewById(R.id.saveButton).setOnClickListener(v -> saveTask());
        findViewById(R.id.cancelButton).setOnClickListener(v -> finish());
    }

    private void chooseDate() {
        DatePickerDialog picker = new DatePickerDialog(this, (view, year, month, day) -> {
            // DatePicker counts months from zero, but LocalDate starts at one.
            dueDate = LocalDate.of(year, month + 1, day);
            showDate();
        }, dueDate.getYear(), dueDate.getMonthValue() - 1, dueDate.getDayOfMonth());
        picker.show();
    }

    private void showDate() {
        dateButton.setText(getString(R.string.choose_date, TaskDates.display(dueDate.toString())));
    }

    private void saveTask() {
        String title = titleInput.getText().toString().trim();
        String description = descriptionInput.getText().toString().trim();
        if (title.isEmpty()) {
            titleInput.setError(getString(R.string.title_required));
            titleInput.requestFocus();
            return;
        }
        boolean saved;
        if (taskId == -1) {
            saved = database.addTask(title, description, dueDate.toString()) != -1;
        } else {
            saved = database.updateTask(taskId, title, description, dueDate.toString());
        }
        if (saved) {
            Toast.makeText(this, R.string.task_saved, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, R.string.save_failed, Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString("due_date", dueDate.toString());
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        database.close();
        super.onDestroy();
    }
}
