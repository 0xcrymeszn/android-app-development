# Daily Task Tracker (Java)

This is a small Android class project for managing daily tasks. It uses Java, XML layouts, Android Activities and SQLiteOpenHelper. No Kotlin, Compose, Room, account or cloud service is needed. The app has no internet permission and works with local data.

## Project Activity 3 – Development Update

**Current project version: 0.3 (Java prototype)**

Since my previous submission, I changed the planned implementation from Kotlin and Jetpack Compose to Java and XML layouts. I also replaced Room with SQLiteOpenHelper so I can practice the basic SQLite operations covered in class. The purpose of the app, the three-screen wireframe, and the original task database design have stayed the same.

The Java source code now includes the home screen, a form for adding and editing tasks, and a task details screen. The database code supports adding, reading, updating, and deleting tasks. The home screen also groups tasks by their due dates and completion status. I kept the app offline to avoid adding unnecessary complexity for this project.

The next step is to build the project in Android Studio and test the features on an emulator. The full Android build and emulator tests are still pending verification.

## Version Changelog

These version numbers identify project milestones rather than Android release builds.

| Version | Stage | Changes |
| --- | --- | --- |
| 0.1 | Previous – planning | Selected the Daily Task Tracker idea, defined its purpose and features, and updated the project outline. |
| 0.2 | Previous – design and database planning | Planned the Home, Add Task, and Task Details screens, created a wireframe design, and documented the SQLite table and CRUD operations. Kotlin, Compose, and Room were the original implementation choices. |
| 0.3 | Current – Project Activity 3 | Switched to Java, XML, and SQLiteOpenHelper; prepared the three activity classes, local database, task grouping, editing, completion, and deletion; added test files and updated documentation. Android build and emulator tests remain pending. |
| 0.4 | Planned – testing and improvements | Build the app, test task creation and editing, verify saved data after reopening, test offline use, and correct any issues. |
| 1.0 | Planned – final submission | Finalize and publish the tested source code and README by the end of Week 7; prepare the final program for Module 8. |

## Open the project in Android Studio

1. Extract the ZIP file into a normal folder on your computer, or clone this repository.
2. Double-click `setup-gradle.bat` on Windows (or run `sh setup-gradle.sh` on macOS/Linux). This downloads and checks the official Gradle wrapper JAR, which is not included in the source. An internet connection is needed for initial setup only.
3. In Android Studio, select **Open** and choose the folder containing `settings.gradle`.
4. Allow Gradle sync. Install Android SDK Platform 35 if prompted. Under Settings > Build, Execution, Deployment > Build Tools > Gradle, use JDK 17 (or a compatible embedded JDK, such as JDK 21). AGP 8.7.3 uses Gradle 8.9.
5. In Device Manager, create an emulator (API 26 or newer). Select the emulator and run the `app` configuration using the green Run button.
6. To produce a debug APK, use Build > Generate App Bundles or APKs > Generate APKs (menu wording can vary), or run `gradlew.bat assembleDebug` in a Windows terminal opened in the project folder. The output is `app/build/outputs/apk/debug/app-debug.apk`.

The project is configured to compile against API 35 and targets API 34 for this local coursework prototype. It is not configured for Play Store submission. The Java edition has its own application ID so it can coexist with the Kotlin edition. Existing Kotlin app data is not migrated.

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
