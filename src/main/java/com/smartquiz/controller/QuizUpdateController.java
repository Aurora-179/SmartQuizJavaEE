package com.smartquiz.controller;
import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/QuizUpdateController")
public class QuizUpdateController extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
int quizId = Integer.parseInt(request.getParameter("quizId"));
String title = request.getParameter("title");
String category = request.getParameter("category");
boolean isPublic = "public".equalsIgnoreCase(category);
String year = isPublic ? "All" : request.getParameter("year");
String major = isPublic ? "Public Practice" : request.getParameter("major");
String subject = isPublic ? "General Practice" : request.getParameter("subject");
int overallTime = Integer.parseInt(request.getParameter("overallTime"));
int questionTime = Integer.parseInt(request.getParameter("questionTime"));
Quiz quiz = new Quiz(quizId, title, category, year, major, subject, null, overallTime, questionTime, null, null, "Faculty Instructor", isPublic);
try {
QuizDaoAccess dao = new QuizDaoAccess();
boolean success = dao.updateQuiz(quiz);
if (success) {
request.setAttribute("message", "Quiz အချက်အလက်များ အောင်မြင်စွာ ပြင်ဆင်ပြီးပါပြီ။");
}
} catch (Exception e) {
e.printStackTrace();
request.setAttribute("message", "Error updating quiz: " + e.getMessage());
}
request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}