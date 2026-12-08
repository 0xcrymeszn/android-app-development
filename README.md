# Daily Task Tracker (Java)

This is a small Android class project for managing daily tasks. It uses Java, XML layouts, Android Activities and SQLiteOpenHelper. No Kotlin, Compose, Room, account or cloud service is needed. The app has no internet permission and works with local data.

## Open the project in Android Studio

1. Extract the ZIP file into a normal folder on your computer.
2. In the extracted DailyTaskTrackerJava folder, double-click `setup-gradle.bat` on Windows (or run `sh setup-gradle.sh` on macOS/Linux). This downloads and checks the official Gradle wrapper JAR, which is not included in the ZIP. An internet connection is needed for initial setup only.
3. In Android Studio, select **Open** and choose the `DailyTaskTrackerJava` folder containing `settings.gradle`.
4. Allow Gradle sync. Install Android SDK Platform 35 if prompted. Under Settings > Build, Execution, Deployment > Build Tools > Gradle, use JDK 17 (or a compatible embedded JDK, such as JDK 21). AGP 8.7.3 uses Gradle 8.9.
5. In Device Manager, create an emulator (API 26 or newer). Select the emulator and run the `app` configuration using the green Run button.
6. To produce a debug APK, use Build > Generate App Bundles or APKs > Generate APKs (menu wording can vary), or run `gradlew.bat assembleDebug` in a Windows terminal opened in the project folder. The output is `app/build/outputs/apk/debug/app-debug.apk`.

The project compiles against API 35 and targets API 34 for this local coursework prototype. It is not configured for Play Store submission. The Java edition has its own application ID so it can coexist with the Kotlin edition. Existing Kotlin app data is not migrated.

## What the app does

- Home: groups tasks into Overdue, Today's Tasks, Upcoming Tasks and Completed; shows completion progress.
- Add Task: enter a required title, optional description, and a deadline (defaults to today).
- Task Details: tap a title to review it, edit it, change its completion status or delete it with confirmation.
- Local SQLite storage keeps tasks available between app launches.
- Light and dark themes follow system settings.

## Where to look in the code

The Java files are under `app/src/main/java/com/example/dailytasktracker/`.

| File | Purpose |
| --- | --- |
| MainActivity.java | Home screen; loads and groups tasks |
| AddTaskActivity.java | Form for creating or editing tasks |
| TaskDetailsActivity.java | Review, complete or delete a task |
| DatabaseHelper.java | Creates the SQLite table and performs CRUD |
| Task.java | Holds the information about one task |
| TaskDates.java | Date formatting and task grouping |

XML layouts are in `app/src/main/res/layout/`. Colors, text and themes are in `res/values/` and `res/values-night/`.

### How saving a task works

1. AddTaskActivity reads the title, description and due date from the form.
2. DatabaseHelper creates ContentValues and uses SQLite insert() or update().
3. The form closes, returning to the previous screen.
4. onResume() reloads saved data from SQLite.

The `tasks` table includes `id` (integer primary key), `title` (text), `description` (text), `due_date` (ISO date text) and `completed` (integer 0 or 1). Queries use selection arguments rather than inserting user input into SQL strings.

## Test checklist

- [ ] Launch with no tasks and see the empty message.
- [ ] Try saving a blank title: it should show an error.
- [ ] Create a task for yesterday, today and tomorrow. Verify the groups.
- [ ] Add a task with an apostrophe in its title.
- [ ] Close and reopen the app; tasks should remain.
- [ ] Mark a task completed and unmark it from either screen.
- [ ] Open a task and edit its title, description and date; completion status should stay unchanged.
- [ ] Rotate the device while editing a task; check that draft inputs and the due date remain.
- [ ] Delete a task; test both Cancel and Delete in the confirmation dialog.
- [ ] Enable airplane mode and verify the app works normally.
- [ ] Switch between light and dark system themes.

Included tests: `TaskDatesTest` (local JUnit test) and `DatabaseHelperTest` (Android instrumentation test using a separate test database). In Android Studio, right-click a test to run it, or use `gradlew.bat testDebugUnitTest` and `gradlew.bat connectedDebugAndroidTest` with an emulator connected.

## Scope and limitations

This starter app uses a simple scrollable list and synchronous SQLite calls for a small number of tasks. A larger production app should use a recycled list and background database operations. There is no cloud sync, notification scheduling, login, reminders, or automatic backup. The initial schema is version 1; future schema changes require explicit migrations. Do not store sensitive data in this learning project.

The source was prepared for Android Studio. The Android build and emulator tests have not been run in the generation environment because Gradle and the Android SDK were unavailable. Complete the checklist before submitting or demonstrating the project.

## References for learning

- Android Developers: https://developer.android.com/training/data-storage/sqlite
- Android Developers: https://developer.android.com/develop/ui/views/layout/declaring-layout
