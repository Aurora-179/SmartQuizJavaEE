package com.smartquiz.controller;

import com.smartquiz.model.User;
import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/AdminTeacherController")
public class AdminTeacherController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User teacher = new User(
                0,
                null,
                request.getParameter("name"),
                request.getParameter("email"),
                request.getParameter("password"),
                "teacher",
                null,
                null,
                request.getParameter("department"),
                "approved");

        try {
            boolean success = new UserDaoAccess().addTeacher(teacher);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_CREATED,
                        "{\"success\":true,\"teacher\":" + JsonUtil.toJson(teacher) + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Teacher could not be created");
            }
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error adding teacher: " + e.getMessage());
        }
    }
}
