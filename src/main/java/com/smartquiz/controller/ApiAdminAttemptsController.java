package com.smartquiz.controller;

import com.smartquiz.model.QuizDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.ApiSecurity;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/admin/attempts")
public class ApiAdminAttemptsController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (ApiSecurity.requireAdmin(request, response) == null) return;
        try {
            ApiResponse.send(response, HttpServletResponse.SC_OK,
                    "{\"success\":true,\"attempts\":"
                            + JsonUtil.attemptListToJson(new QuizDaoAccess().getAllAttempts()) + "}");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
