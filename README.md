# Student Grade Tracker (Java Swing GUI)

A desktop GUI project built with Java 17 and Swing.

## Features
- Add student ID, name and marks for Java, SQL and Aptitude
- Validate IDs, duplicate IDs, blank names and marks from 0 to 100
- Display records in a sortable table
- Calculate each student's total, average and grade
- Show the class average
- Identify students with the highest and lowest average
- Remove a selected student
- Clear the input fields

## Project structure
```text
StudentGradeTrackerGUI/
└── src/
    └── studentgradetracker/
        ├── Student.java
        └── StudentGradeTrackerGUI.java
```

## Run in Eclipse
1. Create a Java project.
2. Create package `studentgradetracker`.
3. Add both Java files to that package.
4. Run `StudentGradeTrackerGUI.java`.

## Run from terminal
From the project folder:

```bash
javac -d out src/studentgradetracker/Student.java src/studentgradetracker/StudentGradeTrackerGUI.java
java -cp out studentgradetracker.StudentGradeTrackerGUI
```

## Calculation rules
- Each student has three subject marks, each from 0 to 100.
- Total = Java + SQL + Aptitude.
- Average = Total / 3.
- Class average = average of all students' individual averages.
- Highest and lowest students are selected by individual average.
- Grade bands: A+ (90+), A (80-89.99), B (70-79.99), C (60-69.99), D (50-59.99), F (below 50).

## Data storage
This version stores records in an ArrayList in memory. Records are not saved after the application closes. File or database persistence can be added as a future enhancement.
