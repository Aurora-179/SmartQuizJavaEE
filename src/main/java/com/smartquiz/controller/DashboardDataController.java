package com.smartquiz.controller;

import com.smartquiz.model.User;
import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.model.ChatMessage;
import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.util.JsonUtil;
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
        List<User> students = null;
        List<User> teachers = null;
        List<Quiz> quizzes = null;
        List<ChatMessage> chatMessages = null;
        String dbError = null;

        try {
            UserDaoAccess userDao = new UserDaoAccess();
            QuizDaoAccess quizDao = new QuizDaoAccess();
            ChatDaoAccess chatDao = new ChatDaoAccess();

            students = userDao.getAllStudents();
            teachers = userDao.getAllTeachers();
            quizzes = quizDao.getAllQuizzes();
            chatMessages = chatDao.getAllMessages();

            request.setAttribute("studentList", students);
            request.setAttribute("teacherList", teachers);
            request.setAttribute("quizList", quizzes);
            request.setAttribute("chatMessages", chatMessages);
        } catch (Exception e) {
            e.printStackTrace();
            dbError = e.getMessage();
            request.setAttribute("dbError", dbError);
        }

        String accept = request.getHeader("Accept");
        String format = request.getParameter("format");
        boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

        if (isJson) {
            response.setContentType("application/json;charset=UTF-8");
            if (dbError != null && students == null) {
                response.getWriter().write("{\"success\":false,\"error\":\"" + JsonUtil.escapeJson(dbError) + "\"}");
            } else {
                StringBuilder json = new StringBuilder();
                json.append("{\"success\":true,");
                json.append("\"students\":").append(JsonUtil.userListToJson(students)).append(",");
                json.append("\"teachers\":").append(JsonUtil.userListToJson(teachers)).append(",");
                json.append("\"quizzes\":").append(JsonUtil.quizListToJson(quizzes)).append(",");
                json.append("\"chatMessages\":").append(JsonUtil.chatMessageListToJson(chatMessages));
                json.append("}");
                response.getWriter().write(json.toString());
            }
            return;
        }

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }
}
