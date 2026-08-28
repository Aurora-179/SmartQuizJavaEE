package com.smartquiz.controller;

import com.smartquiz.model.QuizAttempt;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/QuizSubmitController")
public class QuizSubmitController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int quizId = Integer.parseInt(request.getParameter("quizId"));
            int score = Integer.parseInt(request.getParameter("score"));
            int total = Integer.parseInt(request.getParameter("total"));
            QuizAttempt attempt = new QuizAttempt(
                    0,
                    quizId,
                    request.getParameter("studentRoll"),
                    request.getParameter("studentName"),
                    score,
                    total,
                    "submitted",
                    null);

            boolean success = new QuizDaoAccess().submitAttempt(attempt);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_CREATED,
                        "{\"success\":true,\"score\":" + score + ",\"total\":" + total + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Attempt could not be submitted");
            }
        } catch (NumberFormatException e) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST,
                    "Valid quizId, score and total are required");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error submitting quiz: " + e.getMessage());
        }
    }
}
