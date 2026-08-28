package com.smartquiz.util;

import com.smartquiz.model.ChatMessage;
import com.smartquiz.model.Question;
import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizAttempt;
import com.smartquiz.model.User;

import java.util.List;

public class JsonUtil {

    public static String escapeJson(String input) {
        if (input == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            switch (ch) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\b': sb.append("\\b"); break;
                case '\f': sb.append("\\f"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (ch <= 0x1F) {
                        sb.append(String.format("\\u%04x", (int) ch));
                    } else {
                        sb.append(ch);
                    }
            }
        }
        return sb.toString();
    }

    public static String toJson(User user) {
        if (user == null) return "null";
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"id\":").append(user.getId()).append(",");
        sb.append("\"rollNo\":").append(user.getRollNo() != null ? "\"" + escapeJson(user.getRollNo()) + "\"" : "null").append(",");
        sb.append("\"name\":\"").append(escapeJson(user.getName())).append("\",");
        sb.append("\"email\":\"").append(escapeJson(user.getEmail())).append("\",");
        sb.append("\"role\":\"").append(escapeJson(user.getRole())).append("\",");
        sb.append("\"year\":").append(user.getYear() != null ? "\"" + escapeJson(user.getYear()) + "\"" : "null").append(",");
        sb.append("\"major\":").append(user.getMajor() != null ? "\"" + escapeJson(user.getMajor()) + "\"" : "null").append(",");
        sb.append("\"department\":").append(user.getDepartment() != null ? "\"" + escapeJson(user.getDepartment()) + "\"" : "null").append(",");
        sb.append("\"status\":").append(user.getStatus() != null ? "\"" + escapeJson(user.getStatus()) + "\"" : "null");
        sb.append("}");
        return sb.toString();
    }

    public static String userListToJson(List<User> users) {
        if (users == null) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < users.size(); i++) {
            sb.append(toJson(users.get(i)));
            if (i < users.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String toJson(Quiz quiz) {
        if (quiz == null) return "null";
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"id\":").append(quiz.getId()).append(",");
        sb.append("\"title\":\"").append(escapeJson(quiz.getTitle())).append("\",");
        sb.append("\"category\":\"").append(escapeJson(quiz.getCategory())).append("\",");
        sb.append("\"year\":\"").append(escapeJson(quiz.getYear())).append("\",");
        sb.append("\"major\":\"").append(escapeJson(quiz.getMajor())).append("\",");
        sb.append("\"subject\":\"").append(escapeJson(quiz.getSubject())).append("\",");
        sb.append("\"code\":").append(quiz.getCode() != null ? "\"" + escapeJson(quiz.getCode()) + "\"" : "null").append(",");
        sb.append("\"overallTime\":").append(quiz.getOverallTime()).append(",");
        sb.append("\"questionTime\":").append(quiz.getQuestionTime()).append(",");
        sb.append("\"startTime\":").append(quiz.getStartTime() != null ? "\"" + escapeJson(quiz.getStartTime()) + "\"" : "null").append(",");
        sb.append("\"endTime\":").append(quiz.getEndTime() != null ? "\"" + escapeJson(quiz.getEndTime()) + "\"" : "null").append(",");
        sb.append("\"teacherName\":\"").append(escapeJson(quiz.getTeacherName())).append("\",");
        sb.append("\"isPublic\":").append(quiz.isPublic()).append(",");
        sb.append("\"questions\":").append(questionListToJson(quiz.getQuestions()));
        sb.append("}");
        return sb.toString();
    }

    public static String quizListToJson(List<Quiz> quizzes) {
        if (quizzes == null) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < quizzes.size(); i++) {
            sb.append(toJson(quizzes.get(i)));
            if (i < quizzes.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String toJson(QuizAttempt attempt) {
        if (attempt == null) return "null";
        return "{\"id\":" + attempt.getId()
                + ",\"quizId\":" + attempt.getQuizId()
                + ",\"studentRoll\":\"" + escapeJson(attempt.getStudentRoll()) + "\""
                + ",\"studentName\":\"" + escapeJson(attempt.getStudentName()) + "\""
                + ",\"score\":" + attempt.getScore()
                + ",\"total\":" + attempt.getTotal()
                + ",\"status\":\"" + escapeJson(attempt.getStatus()) + "\""
                + ",\"submittedAt\":" + (attempt.getSubmittedAt() == null ? "null" : "\"" + escapeJson(attempt.getSubmittedAt()) + "\"")
                + "}";
    }

    public static String attemptListToJson(List<QuizAttempt> attempts) {
        if (attempts == null) return "[]";
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < attempts.size(); i++) {
            json.append(toJson(attempts.get(i)));
            if (i < attempts.size() - 1) json.append(",");
        }
        return json.append("]").toString();
    }

    public static String toJson(Question q) {
        if (q == null) return "null";
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"id\":").append(q.getId()).append(",");
        sb.append("\"quizId\":").append(q.getQuizId()).append(",");
        sb.append("\"type\":\"").append(escapeJson(q.getType())).append("\",");
        sb.append("\"text\":\"").append(escapeJson(q.getText())).append("\",");
        sb.append("\"choicesJson\":").append(q.getChoicesJson() != null ? q.getChoicesJson() : "[]").append(",");
        sb.append("\"answer\":\"").append(escapeJson(q.getAnswer())).append("\"");
        sb.append("}");
        return sb.toString();
    }

    public static String questionListToJson(List<Question> questions) {
        if (questions == null) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < questions.size(); i++) {
            sb.append(toJson(questions.get(i)));
            if (i < questions.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }

    public static String toJson(ChatMessage msg) {
        if (msg == null) return "null";
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("\"id\":").append(msg.getId()).append(",");
        sb.append("\"senderName\":\"").append(escapeJson(msg.getSenderName())).append("\",");
        sb.append("\"senderRole\":\"").append(escapeJson(msg.getSenderRole())).append("\",");
        sb.append("\"message\":\"").append(escapeJson(msg.getMessage())).append("\",");
        sb.append("\"isAnnouncement\":").append(msg.isAnnouncement()).append(",");
        sb.append("\"isPinned\":").append(msg.isPinned()).append(",");
        sb.append("\"timestamp\":").append(msg.getTimestamp() != null ? "\"" + escapeJson(msg.getTimestamp()) + "\"" : "null");
        sb.append("}");
        return sb.toString();
    }

    public static String chatMessageListToJson(List<ChatMessage> messages) {
        if (messages == null) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < messages.size(); i++) {
            sb.append(toJson(messages.get(i)));
            if (i < messages.size() - 1) sb.append(",");
        }
        sb.append("]");
        return sb.toString();
    }
}
