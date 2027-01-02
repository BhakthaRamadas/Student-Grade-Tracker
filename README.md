# Student Grade Tracker (Java Swing GUI)

A desktop-based Student Grade Tracker application developed using **Java 17 and Java Swing**. It allows users to manage student details, enter subject marks, calculate grades and view class performance through a simple graphical interface.

## Features

- Add student ID, name and marks for Java, SQL and Aptitude.
- Validate student IDs, duplicate IDs, blank names and marks (0–100).
- Display student records in a sortable table.
- Calculate each student's total, average and grade.
- Display the overall class average.
- Identify students with the highest and lowest averages.
- Remove a selected student.
- Clear input fields.

## Technologies Used

- Java 17
- Java Swing (GUI)
- ArrayList (Data Storage)
- Object-Oriented Programming
- Eclipse IDE

## Project Structure

```text
Student-Grade-Tracker/
├── README.md
├── .gitignore
└── src/
    └── studentgradetracker/
        ├── Student.java
        └── StudentGradeTrackerGUI.java
```

## How to Run

### Using Eclipse IDE

1. Create a Java project.
2. Create the package `studentgradetracker`.
3. Add both Java files to the package.
4. Run `StudentGradeTrackerGUI.java`.

### Using Command Prompt / Terminal

From the project folder, execute:

```bash
javac -d out src/studentgradetracker/Student.java src/studentgradetracker/StudentGradeTrackerGUI.java
java -cp out studentgradetracker.StudentGradeTrackerGUI
```

## Calculation Rules

- Each student has three subject marks, each from 0 to 100.
- Total = Java + SQL + Aptitude.
- Average = Total / 3.
- Class average = Average of all students' individual averages.
- Highest and lowest students are identified based on individual averages.

### Grade Criteria

| Average | Grade |
|---|---|
| 90 and above | A+ |
| 80–89.99 | A |
| 70–79.99 | B |
| 60–69.99 | C |
| 50–59.99 | D |
| Below 50 | F |

## Data Storage

Student records are stored in an `ArrayList` in memory. The records are not permanently saved and will be lost when the application closes.

Database or file-based storage can be added in future versions.

## Future Enhancements

- Save student records permanently.
- Add database connectivity.
- Export student reports.
- Improve the graphical interface.

## Application Preview

![Student Grade Tracker](screenshots/student-grade-tracker.png)
