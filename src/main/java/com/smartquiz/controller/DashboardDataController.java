package com.smartquiz.controller;
import com.smartquiz.model.User;
import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.model.ChatMessage;
import com.smartquiz.model.ChatDaoAccess;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
@WebServlet("/DashboardDataController")
public class DashboardDataController extends HttpServlet {
@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
processRequest(request, response);
}
@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
processRequest(request, response);
}
private void processRequest(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {
try {
// DAO Access Class များမှတစ်ဆင့် Database အချက်အလက်များ ခေါ်ယူခြင်း
UserDaoAccess userDao = new UserDaoAccess();
QuizDaoAccess quizDao = new QuizDaoAccess();
ChatDaoAccess chatDao = new ChatDaoAccess();
List<User> students = userDao.getAllStudents();
List<User> teachers = userDao.getAllTeachers();
List<Quiz> quizzes = quizDao.getAllQuizzes();
List<ChatMessage> chatMessages = chatDao.getAllMessages();
// Request Attributes အဖြစ် သတ်မှတ်ခြင်း
request.setAttribute("studentList", students);
request.setAttribute("teacherList", teachers);
request.setAttribute("quizList", quizzes);
request.setAttribute("chatMessages", chatMessages);
} catch (Exception e) {
e.printStackTrace();
request.setAttribute("dbError", e.getMessage());
}
// View (index.jsp) သို Forward လုပ်ပေးခြင်း
request.getRequestDispatcher("index.jsp").forward(request, response);
}
}