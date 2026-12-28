# College Management System

A console application in Java for managing a college's lecturers,
committees and departments. University course project (OOP),
built in a team of two: Omer Raz and Yarin Zygler.

## Features
- Add lecturers, doctors and professors, committees and departments
- Assign lecturers to departments and committees, and set committee chairs
- Show salary averages and sorted reports
- Compare staff members or committees, and clone a committee
- View a log of the actions performed during the session
- Save and load data between runs

## Design patterns
| Pattern | Class | Why |
|---|---|---|
| Factory Method | `StaffFactory` | Keeps the choice of Lecturer / Doctor / Professor out of the UI |
| Facade | `ReportsFacade` | One simple interface for sorting and salary reports |
| Singleton | `SystemLogger` | A single shared action history |

## Run
Requires JDK 15 or later (Git Bash, Linux or macOS):

```
javac -encoding utf-8 -d out $(find src -name "*.java")
java -cp out OmerRazYarinZygler.Main
```

The included `college_data.ser` holds sample data: enter `Demo College` at the prompt.
