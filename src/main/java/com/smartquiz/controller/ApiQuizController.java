package com.smartquiz.controller;

import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet({"/api/quizzes", "/api/quizzes/*"})
public class ApiQuizController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Quiz> quizzes = new QuizDaoAccess().getAllQuizzes();
            String pathInfo = request.getPathInfo();
            if (pathInfo == null || "/".equals(pathInfo)) {
                ApiResponse.send(response, HttpServletResponse.SC_OK,
                        "{\"success\":true,\"quizzes\":" + JsonUtil.quizListToJson(quizzes) + "}");
                return;
            }

            int quizId;
            try {
                quizId = Integer.parseInt(pathInfo.substring(1));
            } catch (NumberFormatException e) {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Quiz id must be a number");
                return;
            }

            for (Quiz quiz : quizzes) {
                if (quiz.getId() == quizId) {
                    ApiResponse.send(response, HttpServletResponse.SC_OK,
                            "{\"success\":true,\"quiz\":" + JsonUtil.toJson(quiz) + "}");
                    return;
                }
            }
            ApiResponse.error(response, HttpServletResponse.SC_NOT_FOUND, "Quiz not found");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
