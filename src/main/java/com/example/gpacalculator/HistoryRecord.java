package com.example.gpacalculator;

public class HistoryRecord {
    private int id;
    private int userId;
    private String calculationDate;
    private double totalCredits;
    private double gpa;
    private String coursesData;

    public HistoryRecord(int id, int userId, String calculationDate, double totalCredits,
                         double gpa, String coursesData) {
        this.id = id;
        this.userId = userId;
        this.calculationDate = calculationDate;
        this.totalCredits = totalCredits;
        this.gpa = gpa;
        this.coursesData = coursesData;
    }

    public int getId() {
        return id;
    }

    public int getUserId() {
        return userId;
    }

    public String getCalculationDate() {
        return calculationDate;
    }

    public double getTotalCredits() {
        return totalCredits;
    }

    public double getGpa() {
        return gpa;
    }

    public String getCoursesData() {
        return coursesData;
    }
}
