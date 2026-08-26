package com.smartquiz.controller;
import com.smartquiz.model.Quiz; 
import com.smartquiz.model.QuizDaoAccess;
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

    int overallTime = Integer.parseInt(request.getParameter("overallTime"));
    int questionTime = Integer.parseInt(request.getParameter("questionTime"));

    Quiz quiz = new Quiz(0, title, category, year, major, subject, code, overallTime, questionTime, null, null, "Faculty Instructor", isPublic);

    try {
        QuizDaoAccess dao = new QuizDaoAccess();
        boolean success = dao.createQuiz(quiz);
        if (success) {
            request.setAttribute("message", "Quiz Examination အသစ် ဖန်တီးပြီးပါပြီ။ Code: " + code);
        }
    } catch (Exception e) {
        request.setAttribute("message", "Error creating quiz: " + e.getMessage());
    }
    request.getRequestDispatcher("index.jsp").forward(request, response);
}
}