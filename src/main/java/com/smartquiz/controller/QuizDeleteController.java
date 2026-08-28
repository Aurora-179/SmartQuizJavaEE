package com.smartquiz.controller;

import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/QuizDeleteController")
public class QuizDeleteController extends HttpServlet {
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int quizId = Integer.parseInt(request.getParameter("quizId"));
            boolean success = new QuizDaoAccess().deleteQuiz(quizId);
            if (success) {
                ApiResponse.success(response);
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_NOT_FOUND, "Quiz not found");
            }
        } catch (NumberFormatException e) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Valid quizId is required");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error deleting quiz: " + e.getMessage());
        }
    }
}
