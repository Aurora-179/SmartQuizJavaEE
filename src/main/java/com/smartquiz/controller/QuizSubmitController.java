package com.smartquiz.controller;

import com.smartquiz.model.QuizAttempt; 
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/QuizSubmitController") 
public class QuizSubmitController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int quizId = Integer.parseInt(request.getParameter("quizId"));
    String studentRoll = request.getParameter("studentRoll");
    String studentName = request.getParameter("studentName");
    int score = Integer.parseInt(request.getParameter("score"));
    int total = Integer.parseInt(request.getParameter("total"));

    QuizAttempt attempt = new QuizAttempt(0, quizId, studentRoll, studentName, score, total, "submitted", null);
    boolean success = false;
    String errorMessage = null;

    try {
        QuizDaoAccess dao = new QuizDaoAccess();
        success = dao.submitAttempt(attempt);
        request.setAttribute("message", "Quiz ဖြေဆိုမှု အမှတ်စာရင်း သိမ်းဆည်းပြီးပါပြီ။ Score: " + score + "/" + total);
    } catch (Exception e) {
        errorMessage = e.getMessage();
        request.setAttribute("message", "Error submitting quiz: " + errorMessage);
    }

    String accept = request.getHeader("Accept");
    String format = request.getParameter("format");
    boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

    if (isJson) {
        response.setContentType("application/json;charset=UTF-8");
        if (success) {
            response.getWriter().write("{\"success\":true,\"score\":" + score + ",\"total\":" + total + "}");
        } else {
            response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
        }
        return;
    }

    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}