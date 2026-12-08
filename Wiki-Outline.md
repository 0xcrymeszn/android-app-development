# Daily Task Tracker – Android Application

## Project Overview

My term project is a Daily Task Tracker app for Android. I wanted to make something useful but simple enough to develop while learning Android programming. The app helps people keep a list of tasks, set due dates, and mark things as finished.

## GitHub Links

- **Repository:** https://github.com/0xcrymeszn/android-app-development
- **README:** https://github.com/0xcrymeszn/android-app-development/blob/main/README.md
- **Java source code:** https://github.com/0xcrymeszn/android-app-development/tree/main/app/src/main/java/com/example/dailytasktracker
- **Project files:** https://github.com/0xcrymeszn/android-app-development/tree/main/app

The source code and Gradle files are available in the repository. To open the project, download or clone the repository and open it in Android Studio.

## Purpose and Target Users

The application is designed for students, people who work, and anyone who wants an easy way to keep track of daily responsibilities. It gives users one place to see tasks instead of relying on different notes, calendars, or reminders.

## Application Features

- Add a new task with a title, an optional description, and a due date.
- Edit an existing task or delete it when it is no longer needed.
- Mark tasks completed or incomplete.
- View tasks under Overdue, Today's Tasks, Upcoming Tasks, and Completed.
- See a simple completed-task count.
- Keep saved tasks on the device so the app can work without an internet connection.
- Use the phone's light or dark display theme.

## Screens and Wireframes

I started by planning the layout with wireframes. The final app follows the same basic idea and has three main screens:

1. **Home:** Lists tasks in groups and has an Add Task button.
2. **Add Task:** Lets the user enter the task title, description, and due date. The same screen is used to edit tasks.
3. **Task Details:** Shows an individual task and provides edit, completion, and delete options.

I have captured screenshots of the running Home, Add Task, and Task Details screens for my class PowerPoint presentation.

## Development Tools

| Tool | How I used it |
| --- | --- |
| Android Studio | Open and run the project |
| Java | Write the app logic and Activities |
| XML | Create the screen layouts |
| SQLite | Store tasks on the Android device |
| SQLiteOpenHelper | Create the database and manage task records |
| GitHub | Save the code, README, Wiki, and project versions |
| Android Emulator | Run and test the Android app |

## Database Design

The application stores tasks in a local SQLite table named `tasks`.

| Column | Type | Purpose |
| --- | --- | --- |
| id | INTEGER | Unique ID for each task |
| title | TEXT | Task title |
| description | TEXT | Optional details |
| due_date | TEXT | Due date in YYYY-MM-DD format |
| completed | INTEGER | 0 means not completed; 1 means completed |

The `DatabaseHelper.java` file handles the CRUD operations: Create, Read, Update, and Delete. I used `ContentValues` when saving information and a `Cursor` when reading tasks from the database.

## Development Progress and Changes

My first plan was to use Kotlin, Jetpack Compose, and Room. After reviewing the course material, I decided to use Java with XML layouts and `SQLiteOpenHelper` so I could practice the database and Android concepts we learned in class. This change did not affect the main purpose of the app or its wireframes.

### Version Changelog

| Version | Stage | Changes |
| --- | --- | --- |
| 0.1 | Planning | Selected the Daily Task Tracker idea, target users, and main features. |
| 0.2 | Design | Created wireframes and planned the task database structure. |
| 0.3 | Java development | Switched to Java and XML; added the three screens and SQLite task operations. |
| 0.4 | App demonstration | Ran the app and captured screenshots of the Home, Add Task, and Task Details screens. |
| 1.0 | Final submission goal | Finish documenting test results and submit the application and project materials. |

## Testing and Final Steps

The project has reached the point where the app can be shown running in screenshots. My final review focuses on confirming that tasks can be added, edited, completed, and deleted, that tasks remain saved after restarting the app, and that the app works offline. I still need to document the full results of the testing checklist; I am not counting tests as passed until they are verified.

The source code, XML layouts, SQLite helper, Gradle setup, and README are uploaded to GitHub. The PowerPoint presentation uses screenshots of the actual application.

## Security and Future Improvements

Task information is stored locally rather than sent to an online account. I am using sample information while testing. Future versions could add reminders, priority levels, or categories, but I kept those outside the main project scope so I could concentrate on the basic functions.

## Conclusion

This project helped me work through the process of planning an Android app, making wireframes, designing a database, and writing Java code. I wanted to make an app that was easy to understand and demonstrated the skills we practiced in class, instead of adding too many features that were not necessary.
