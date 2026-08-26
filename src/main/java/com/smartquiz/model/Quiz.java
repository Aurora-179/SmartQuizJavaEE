package com.smartquiz.model;
import java.util.List;
public class Quiz { private int id; private String title; private String category; private String year; private String major; private String subject; private String code; private int overallTime; private int questionTime; private String startTime; private String endTime; private String teacherName; private boolean isPublic; private List<Question> questions;
// 1. Default Constructor
public Quiz() {}


public Quiz(int id, String title, String category, String year, String major, String subject, String code, int overallTime, int questionTime, String startTime, String endTime, String teacherName, boolean isPublic) {
    this.id = id;
    this.title = title;
    this.category = category;
    this.year = year;
    this.major = major;
    this.subject = subject;
    this.code = code;
    this.overallTime = overallTime;
    this.questionTime = questionTime;
    this.startTime = startTime;
    this.endTime = endTime;
    this.teacherName = teacherName;
    this.isPublic = isPublic;
}

// Getters and Setters
public int getId() { return id; }
public void setId(int id) { this.id = id; }

public String getTitle() { return title; }
public void setTitle(String title) { this.title = title; }

public String getCategory() { return category; }
public void setCategory(String category) { this.category = category; }

public String getYear() { return year; }
public void setYear(String year) { this.year = year; }

public String getMajor() { return major; }
public void setMajor(String major) { this.major = major; }

public String getSubject() { return subject; }
public void setSubject(String subject) { this.subject = subject; }

public String getCode() { return code; }
public void setCode(String code) { this.code = code; }

public int getOverallTime() { return overallTime; }
public void setOverallTime(int overallTime) { this.overallTime = overallTime; }

public int getQuestionTime() { return questionTime; }
public void setQuestionTime(int questionTime) { this.questionTime = questionTime; }

public String getStartTime() { return startTime; }
public void setStartTime(String startTime) { this.startTime = startTime; }

public String getEndTime() { return endTime; }
public void setEndTime(String endTime) { this.endTime = endTime; }

public String getTeacherName() { return teacherName; }
public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

public boolean isPublic() { return isPublic; }
public void setPublic(boolean isPublic) { this.isPublic = isPublic; }

public List<Question> getQuestions() { return questions; }
public void setQuestions(List<Question> questions) { this.questions = questions; }
}