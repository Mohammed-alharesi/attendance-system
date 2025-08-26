package com.yousef.attendance.models;

public class SavedReportsModel {
    int lvl;
    String day;
    String section;
    String subject;
    String date;

    public SavedReportsModel() {
    }

    public SavedReportsModel(int lvl, String day, String section, String subject, String date) {
        this.lvl = lvl;
        this.day = day;
        this.section = section;
        this.subject = subject;
        this.date = date;
    }

    public int getLvl() {
        return lvl;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
