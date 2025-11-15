package com.example.gpacalculator;
import javafx.util.Pair;
public class StudentData {
    private String cName;
    private String cCode;
    private Double cCredit;
    private String T1Name;
    private String T2Name;
    private Pair<String,Double> Grd;
    public StudentData(String cName, String cCode, Double cCredit, String T1Name, String T2Name, Pair<String,Double> Grd) {
        this.cName = cName;
        this.cCode = cCode;
        this.cCredit = cCredit;
        this.T1Name = T1Name;
        this.T2Name = T2Name;
        this.Grd = Grd;
    }
    public String getcName() {
        return cName;
    }
    public String getcCode() {
        return cCode;
    }
    public Double getcCredit() {
        return cCredit;
    }
    public String getT1Name() {
        return T1Name;
    }
    public String getT2Name() {
        return T2Name;
    }
    public Pair<String,Double> getGrade() {
        return Grd;
    }
}
