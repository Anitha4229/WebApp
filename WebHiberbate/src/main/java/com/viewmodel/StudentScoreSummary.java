package com.viewmodel;

public class StudentScoreSummary {
    private int studentId;
    private String studentName;
    private String className;
    private double totalScore;

    public StudentScoreSummary(int studentId, String studentName, String className, double totalScore) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.className = className;
        this.totalScore = totalScore;
    }

    // Getters
    public int getStudentId() { return studentId; }
    public String getStudentName() { return studentName; }
    public String getClassName() { return className; }
    public double getTotalScore() { return totalScore; }
}