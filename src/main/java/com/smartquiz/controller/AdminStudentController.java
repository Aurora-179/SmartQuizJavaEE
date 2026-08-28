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

@WebServlet("/AdminStudentController")
public class AdminStudentController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        User student = new User(
                0,
                request.getParameter("rollNo"),
                request.getParameter("name"),
                request.getParameter("email"),
                request.getParameter("password"),
                "student",
                request.getParameter("year"),
                request.getParameter("major"),
                null,
                "approved");

        try {
            boolean success = new UserDaoAccess().addStudent(student);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_CREATED,
                        "{\"success\":true,\"student\":" + JsonUtil.toJson(student) + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Student could not be created");
            }
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error adding student: " + e.getMessage());
        }
    }
}
