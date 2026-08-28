package com.smartquiz.controller;

import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.ApiSecurity;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/admin/students")
public class ApiAdminStudentsController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (ApiSecurity.requireAdmin(request, response) == null) return;
        try {
            ApiResponse.send(response, HttpServletResponse.SC_OK,
                    "{\"success\":true,\"students\":"
                            + JsonUtil.userListToJson(new UserDaoAccess().getAllStudents()) + "}");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
