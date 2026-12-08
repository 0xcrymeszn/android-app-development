# Changes to the GitHub Wiki

Keep the Daily Task Tracker project purpose, features, wireframes, and database schema the same. Update the following technology descriptions on the Home page and SQLite Instructional Guide to match the Java edition.

## Development Tools and Technologies

| Technology | Purpose |
| --- | --- |
| Android Studio | Primary development environment |
| Java | Programming language for Android development |
| XML layouts | Design the application's user interface |
| SQLiteOpenHelper | Create and manage the local SQLite database |
| GitHub | Source control and project documentation |
| Android Emulator | Test application functionality |

## Application Design and Local Storage

The application uses three Android Activities: MainActivity, AddTaskActivity, and TaskDetailsActivity. The interface is designed with XML layouts, and Java handles button actions, navigation, and database operations. The Add Task screen is also used when editing an existing task.

SQLiteOpenHelper creates the tasks table and provides access to the local database. Each task includes a unique ID, title, description, due date, and completion status. The application uses ContentValues to insert and update records, Cursor to read results, and selection arguments to locate specific tasks. No internet connection or cloud service is needed for the initial version.

## SQLite Implementation (replace the Room section in the instructional guide)

Create a DatabaseHelper class that extends SQLiteOpenHelper. Use onCreate() to create the tasks table and onUpgrade() to define future schema migrations. The database starts at version 1.

- Create: call insert() with ContentValues to save a new task.
- Read: call query() and use a Cursor to read saved information.
- Update: call update() with ContentValues and the selected task ID.
- Delete: call delete() with the selected task ID.

Use Android Studio's Database Inspector and the app itself to verify that records are created, updated, retrieved, and deleted correctly.

## Project Status

The Java source code and XML layouts have been prepared. The next step is to compile the project and test the app using an Android emulator. Cloud integration remains an optional future learning exercise, not a requirement for the initial app.

## Reference

Android Developers. (n.d.). *Save data using SQLite.* https://developer.android.com/training/data-storage/sqlite
