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

@WebServlet("/QuizUpdateController")
public class QuizUpdateController extends HttpServlet {
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int quizId = Integer.parseInt(request.getParameter("quizId"));
            String category = request.getParameter("category");
            boolean isPublic = "public".equalsIgnoreCase(category);

            Quiz quiz = new Quiz(
                    quizId,
                    request.getParameter("title"),
                    category,
                    isPublic ? "All" : request.getParameter("year"),
                    isPublic ? "Public Practice" : request.getParameter("major"),
                    isPublic ? "General Practice" : request.getParameter("subject"),
                    null,
                    Integer.parseInt(request.getParameter("overallTime")),
                    Integer.parseInt(request.getParameter("questionTime")),
                    null,
                    null,
                    request.getParameter("teacherName") != null
                            ? request.getParameter("teacherName") : "Faculty Instructor",
                    isPublic);

            boolean success = new QuizDaoAccess().updateQuiz(quiz);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_OK,
                        "{\"success\":true,\"quiz\":" + JsonUtil.toJson(quiz) + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_NOT_FOUND, "Quiz not found");
            }
        } catch (NumberFormatException e) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST,
                    "Valid quizId, overallTime and questionTime are required");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error updating quiz: " + e.getMessage());
        }
    }
}
