package com.portfolio.student;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class StudentService {
    private final Map<String, Student> students = new LinkedHashMap<>();

    public void addStudent(Student student) {
        if (students.putIfAbsent(student.getStudentId(), student) != null) {
            throw new IllegalArgumentException("Student ID already exists.");
        }
    }

    public Student findStudent(String id) {
        Student student = students.get(id);
        if (student == null) throw new IllegalArgumentException("Student not found.");
        return student;
    }

    public void addMarks(String id, String subject, int marks) {
        findStudent(id).addOrUpdateMark(subject, marks);
    }

    public void removeStudent(String id) {
        if (students.remove(id) == null) throw new IllegalArgumentException("Student not found.");
    }

    public List<Student> getAllStudents() {
        return students.values().stream()
                .sorted(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Student> getRankList() {
        return students.values().stream()
                .filter(student -> !student.getMarks().isEmpty())
                .sorted(Comparator.comparingDouble(Student::getAverage).reversed()
                        .thenComparing(Student::getName))
                .toList();
    }
}
