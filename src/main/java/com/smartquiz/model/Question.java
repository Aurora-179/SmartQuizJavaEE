package com.smartquiz.model;

public class Question {
    private int id;
    private int quizId;
    private String type;
    private String text;
    private String choicesJson;
    private String answer;

    // Default Constructor
    public Question() {}

    // Full Constructor
    public Question(int id, int quizId, String type, String text, String choicesJson, String answer) {
        this.id = id;
        this.quizId = quizId;
        this.type = type;
        this.text = text;
        this.choicesJson = choicesJson;
        this.answer = answer;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQuizId() { return quizId; }
    public void setQuizId(int quizId) { this.quizId = quizId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getChoicesJson() { return choicesJson; }
    public void setChoicesJson(String choicesJson) { this.choicesJson = choicesJson; }

    public String getAnswer() { return answer; }
    public void setAnswer(String answer) { this.answer = answer; }
}
