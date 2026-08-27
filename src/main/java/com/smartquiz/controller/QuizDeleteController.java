package com.smartquiz.controller;
import com.smartquiz.model.QuizDaoAccess;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/QuizDeleteController") 
public class QuizDeleteController extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int quizId = Integer.parseInt(request.getParameter("quizId"));

    try {
        QuizDaoAccess dao = new QuizDaoAccess();
        dao.deleteQuiz(quizId);
        request.setAttribute("message", "Quiz ဖျက်ပြီးပါပြီ။");
    } catch (Exception e) {
        request.setAttribute("message", "Error deleting quiz: " + e.getMessage());
    }
    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}