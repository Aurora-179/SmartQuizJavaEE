package com.smartquiz.controller;

import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.model.ChatMessage;
import com.smartquiz.model.Quiz;
import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.model.User;
import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.model.QuizAttempt;
import com.smartquiz.util.ApiResponse;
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
        try {
            UserDaoAccess userDao = new UserDaoAccess();
            QuizDaoAccess quizDao = new QuizDaoAccess();
            ChatDaoAccess chatDao = new ChatDaoAccess();

            List<User> students = userDao.getAllStudents();
            List<User> teachers = userDao.getAllTeachers();
            List<Quiz> quizzes = quizDao.getAllQuizzes();
            List<QuizAttempt> attempts = quizDao.getAllAttempts();
            List<ChatMessage> chatMessages = chatDao.getAllMessages();

            String json = "{\"success\":true,"
                    + "\"students\":" + JsonUtil.userListToJson(students) + ","
                    + "\"teachers\":" + JsonUtil.userListToJson(teachers) + ","
                    + "\"quizzes\":" + JsonUtil.quizListToJson(quizzes) + ","
                    + "\"attempts\":" + JsonUtil.attemptListToJson(attempts) + ","
                    + "\"chatMessages\":" + JsonUtil.chatMessageListToJson(chatMessages)
                    + "}";
            ApiResponse.send(response, HttpServletResponse.SC_OK, json);
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
