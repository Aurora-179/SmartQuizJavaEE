package com.smartquiz.controller;

import com.smartquiz.model.Quiz; 
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/QuizCreateController") 
public class QuizCreateController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String title = request.getParameter("title");
    String category = request.getParameter("category");
    boolean isPublic = "public".equalsIgnoreCase(category);

    String year = isPublic ? "All" : request.getParameter("year");
    String major = isPublic ? "Public Practice" : request.getParameter("major");
    String subject = isPublic ? "General Practice" : request.getParameter("subject");
    String code = isPublic ? null : String.valueOf((int)(Math.random() * 900000 + 100000));

    int overallTime = 30;
    try { if (request.getParameter("overallTime") != null) overallTime = Integer.parseInt(request.getParameter("overallTime")); } catch (Exception e) {}
    
    int questionTime = 60;
    try { if (request.getParameter("questionTime") != null) questionTime = Integer.parseInt(request.getParameter("questionTime")); } catch (Exception e) {}

    String teacherName = request.getParameter("teacherName") != null ? request.getParameter("teacherName") : "Faculty Instructor";

    Quiz quiz = new Quiz(0, title, category, year, major, subject, code, overallTime, questionTime, null, null, teacherName, isPublic);
    boolean success = false;
    String errorMessage = null;

    try {
        QuizDaoAccess dao = new QuizDaoAccess();
        success = dao.createQuiz(quiz);
        if (success) {
            request.setAttribute("message", "Quiz Examination အသစ် ဖန်တီးပြီးပါပြီ။ Code: " + code);
        }
    } catch (Exception e) {
        errorMessage = e.getMessage();
        request.setAttribute("message", "Error creating quiz: " + errorMessage);
    }

    String accept = request.getHeader("Accept");
    String format = request.getParameter("format");
    boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

    if (isJson) {
        response.setContentType("application/json;charset=UTF-8");
        if (success) {
            response.getWriter().write("{\"success\":true,\"code\":\"" + (code != null ? code : "") + "\",\"quiz\":" + JsonUtil.toJson(quiz) + "}");
        } else {
            response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
        }
        return;
    }

    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}