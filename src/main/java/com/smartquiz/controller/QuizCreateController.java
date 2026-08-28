package com.smartquiz.controller;

import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.model.Question;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/QuizCreateController")
public class QuizCreateController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String category = request.getParameter("category");
            boolean isPublic = "public".equalsIgnoreCase(category);
            String requestedCode = request.getParameter("code");
            String code = isPublic ? null : isValidAccessCode(requestedCode)
                    ? requestedCode.trim()
                    : String.valueOf((int) (Math.random() * 900000 + 100000));
            int overallTime = parseIntOrDefault(request.getParameter("overallTime"), 30);
            int questionTime = parseIntOrDefault(request.getParameter("questionTime"), 60);

            String startTime = request.getParameter("startTime");
            String endTime = request.getParameter("endTime");

            Quiz quiz = new Quiz(
                    0,
                    request.getParameter("title"),
                    category,
                    isPublic ? "All" : request.getParameter("year"),
                    isPublic ? "Public Practice" : request.getParameter("major"),
                    isPublic ? "General Practice" : request.getParameter("subject"),
                    code,
                    overallTime,
                    questionTime,
                    startTime != null && !startTime.isBlank() ? startTime.trim() : null,
                    endTime != null && !endTime.isBlank() ? endTime.trim() : null,
                    request.getParameter("teacherName") != null
                            ? request.getParameter("teacherName") : "Faculty Instructor",
                    isPublic);
            quiz.setQuestions(readQuestions(request));

            boolean success = new QuizDaoAccess().createQuiz(quiz);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_CREATED,
                        "{\"success\":true,\"code\":"
                                + (code == null ? "null" : "\"" + JsonUtil.escapeJson(code) + "\"")
                                + ",\"quiz\":" + JsonUtil.toJson(quiz) + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Quiz could not be created");
            }
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error creating quiz: " + e.getMessage());
        }
    }

    private int parseIntOrDefault(String value, int defaultValue) {
        try {
            return value == null ? defaultValue : Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    private boolean isValidAccessCode(String code) {
        return code != null && code.matches("\\d{6}");
    }

    private List<Question> readQuestions(HttpServletRequest request) {
        int count = parseIntOrDefault(request.getParameter("questionCount"), 0);
        List<Question> questions = new ArrayList<>();
        for (int index = 0; index < count; index++) {
            String text = request.getParameter("question_" + index + "_text");
            String answer = request.getParameter("question_" + index + "_answer");
            if (text == null || text.isBlank() || answer == null || answer.isBlank()) continue;

            String choices = request.getParameter("question_" + index + "_choices");
            questions.add(new Question(
                    0,
                    0,
                    request.getParameter("question_" + index + "_type"),
                    text,
                    choices == null || choices.isBlank() ? "[]" : choices,
                    answer));
        }
        return questions;
    }
}
