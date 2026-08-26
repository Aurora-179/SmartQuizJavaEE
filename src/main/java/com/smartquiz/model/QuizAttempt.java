package com.smartquiz.model;

public class QuizAttempt {
    private int id;
    private int quizId;
    private String studentRoll;
    private String studentName;
    private int score;
    private int total;
    private String status;
    private String submittedAt;

    public QuizAttempt() {}

    public QuizAttempt(int id, int quizId, String studentRoll, String studentName, int score, int total, String status, String submittedAt) {
        this.id = id;
        this.quizId = quizId;
        this.studentRoll = studentRoll;
        this.studentName = studentName;
        this.score = score;
        this.total = total;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuizId() { return quizId; }
    public void setQuizId(int quizId) { this.quizId = quizId; }

    public String getStudentRoll() { return studentRoll; }
    public void setStudentRoll(String studentRoll) { this.studentRoll = studentRoll; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(String submittedAt) { this.submittedAt = submittedAt; }
}
