# Student Result Management System (Java)

A menu-driven Java console application to manage student records, enter subject marks, calculate results, assign grades and generate a merit list.

## Features
- Add, view and delete student records.
- Add or update marks for multiple subjects.
- Generate individual result reports.
- Calculate total marks and average percentage.
- Assign grades using configurable grade bands.
- Display a merit list sorted by average marks.
- Validate IDs, subject names and marks.

## Technology
- Java 17+
- Standard Java libraries; no external dependencies.

## Project structure
```text
Java-Student-Result-Management-System/
└── src/main/java/com/portfolio/student/
    ├── Main.java
    ├── Student.java
    └── StudentService.java
```

## Run the application
From the project root, compile:

```bash
javac -d out src/main/java/com/portfolio/student/*.java
```

Run:

```bash
java -cp out com.portfolio.student.Main
```

You can also open the folder in IntelliJ IDEA, Eclipse or VS Code with JDK 17+ and run `Main.java`.

## Sample data
Three sample students with marks are loaded at startup so you can immediately test result reports and ranking.

## Java concepts demonstrated
- Object-oriented programming
- Encapsulation and constructors
- Collections: `Map` and `LinkedHashMap`
- Java Streams and lambda expressions
- Sorting with `Comparator`
- Exception handling and input validation
- Separation of model, service and console UI layers

## Current limitation and future scope
Records are stored in memory and reset when the application exits. Future enhancements include JDBC/MySQL persistence, attendance tracking, CSV/PDF report export, and unit tests.

## GitHub description
A Java Student Result Management System demonstrating OOP, collections, streams, sorting, exception handling, grade calculation and merit-list generation.
