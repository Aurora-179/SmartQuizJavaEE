package com.smartquiz.model;
public class User { private int id; private String rollNo; private String name; private String email; private String password; private String role; private String year; private String major; private String department; private String status;
public User() {}

public User(int id, String rollNo, String name, String email, String password, String role, String year, String major, String department, String status) {
    this.id = id;
    this.rollNo = rollNo;
    this.name = name;
    this.email = email;
    this.password = password;
    this.role = role;
    this.year = year;
    this.major = major;
    this.department = department;
    this.status = status;
}

public int getId() { return id; }
public void setId(int id) { this.id = id; }
public String getRollNo() { return rollNo; }
public void setRollNo(String rollNo) { this.rollNo = rollNo; }
public String getName() { return name; }
public void setName(String name) { this.name = name; }
public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }
public String getPassword() { return password; }
public void setPassword(String password) { this.password = password; }
public String getRole() { return role; }
public void setRole(String role) { this.role = role; }
public String getYear() { return year; }
public void setYear(String year) { this.year = year; }
public String getMajor() { return major; }
public void setMajor(String major) { this.major = major; }
public String getDepartment() { return department; }
public void setDepartment(String department) { this.department = department; }
public String getStatus() { return status; }
public void setStatus(String status) { this.status = status; }
}