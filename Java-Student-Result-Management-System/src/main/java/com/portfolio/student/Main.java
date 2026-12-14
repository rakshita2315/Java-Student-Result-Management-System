package com.portfolio.student;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final StudentService service = new StudentService();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Main().run();
    }

    private void run() {
        loadSampleData();
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> addStudent();
                    case "2" -> viewStudents();
                    case "3" -> addMarks();
                    case "4" -> viewReport();
                    case "5" -> showRankList();
                    case "6" -> deleteStudent();
                    case "0" -> running = false;
                    default -> System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
            System.out.println();
        }
        System.out.println("Student Result Management System closed.");
    }

    private void printMenu() {
        System.out.println("===== STUDENT RESULT MANAGEMENT =====");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Add or update subject marks");
        System.out.println("4. View student result report");
        System.out.println("5. Display merit/rank list");
        System.out.println("6. Delete student");
        System.out.println("0. Exit");
    }

    private void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Student name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Course: ");
        String course = scanner.nextLine().trim();
        service.addStudent(new Student(id, name, course));
        System.out.println("Student added successfully.");
    }

    private void viewStudents() {
        List<Student> students = service.getAllStudents();
        if (students.isEmpty()) System.out.println("No student records found.");
        else students.forEach(System.out::println);
    }

    private void addMarks() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Subject: ");
        String subject = scanner.nextLine().trim();
        int marks = readInteger("Marks (0-100): ");
        service.addMarks(id, subject, marks);
        System.out.println("Marks saved successfully.");
    }

    private void viewReport() {
        System.out.print("Student ID: ");
        Student student = service.findStudent(scanner.nextLine().trim());
        System.out.println(student);
        if (student.getMarks().isEmpty()) {
            System.out.println("No marks have been entered yet.");
        } else {
            student.getMarks().forEach((subject, marks) ->
                    System.out.println(subject + ": " + marks + "/100"));
        }
    }

    private void showRankList() {
        List<Student> rankList = service.getRankList();
        if (rankList.isEmpty()) {
            System.out.println("No evaluated students yet.");
            return;
        }
        int rank = 1;
        for (Student student : rankList) {
            System.out.println(rank++ + ". " + student);
        }
    }

    private void deleteStudent() {
        System.out.print("Student ID: ");
        service.removeStudent(scanner.nextLine().trim());
        System.out.println("Student deleted successfully.");
    }

    private int readInteger(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid whole number.");
        }
    }

    private void loadSampleData() {
        Student s1 = new Student("S101", "Aarav Sharma", "B.Tech CSE");
        s1.addOrUpdateMark("Java", 92);
        s1.addOrUpdateMark("DBMS", 85);
        s1.addOrUpdateMark("Data Structures", 88);
        service.addStudent(s1);

        Student s2 = new Student("S102", "Diya Verma", "BCA");
        s2.addOrUpdateMark("Java", 78);
        s2.addOrUpdateMark("DBMS", 82);
        s2.addOrUpdateMark("Data Structures", 74);
        service.addStudent(s2);

        Student s3 = new Student("S103", "Kabir Mehta", "B.Tech IT");
        s3.addOrUpdateMark("Java", 65);
        s3.addOrUpdateMark("DBMS", 71);
        s3.addOrUpdateMark("Data Structures", 69);
        service.addStudent(s3);
    }
}
