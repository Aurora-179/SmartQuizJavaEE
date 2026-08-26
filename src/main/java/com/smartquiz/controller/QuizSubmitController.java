package com.smartquiz.controller;
import com.smartquiz.model.QuizAttempt; 
import com.smartquiz.model.QuizDaoAccess;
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

    try {
        QuizDaoAccess dao = new QuizDaoAccess();
        dao.submitAttempt(attempt);
        request.setAttribute("message", "Quiz ဖြေဆိုမှု အမှတ်စာရင်း သိမ်းဆည်းပြီးပါပြီ။ Score: " + score + "/" + total);
    } catch (Exception e) {
        request.setAttribute("message", "Error submitting quiz: " + e.getMessage());
    }
    request.getRequestDispatcher("index.jsp").forward(request, response);
}
}