package com.timetable.model;

public class Teacher {
    private int id;
    private int userId;
    private String fullName;
    private String department;

    public Teacher() {}

    public Teacher(int id, int userId, String fullName, String department) {
        this.id = id;
        this.userId = userId;
        this.fullName = fullName;
        this.department = department;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}