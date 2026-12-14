package com.portfolio.student;

import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private final String studentId;
    private final String name;
    private final String course;
    private final Map<String, Integer> marks = new LinkedHashMap<>();

    public Student(String studentId, String name, String course) {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student ID is required.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Student name is required.");
        if (course == null || course.isBlank()) throw new IllegalArgumentException("Course is required.");
        this.studentId = studentId;
        this.name = name;
        this.course = course;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public Map<String, Integer> getMarks() { return Map.copyOf(marks); }

    public void addOrUpdateMark(String subject, int mark) {
        if (subject == null || subject.isBlank()) throw new IllegalArgumentException("Subject is required.");
        if (mark < 0 || mark > 100) throw new IllegalArgumentException("Marks must be between 0 and 100.");
        marks.put(subject, mark);
    }

    public double getAverage() {
        return marks.values().stream().mapToInt(Integer::intValue).average().orElse(0.0);
    }

    public int getTotal() {
        return marks.values().stream().mapToInt(Integer::intValue).sum();
    }

    public String getGrade() {
        if (marks.isEmpty()) return "NOT GRADED";
        double average = getAverage();
        if (average >= 90) return "A+";
        if (average >= 80) return "A";
        if (average >= 70) return "B";
        if (average >= 60) return "C";
        if (average >= 50) return "D";
        return "F";
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Course: %s | Subjects: %d | Total: %d | Average: %.2f | Grade: %s",
                studentId, name, course, marks.size(), getTotal(), getAverage(), getGrade());
    }
}
