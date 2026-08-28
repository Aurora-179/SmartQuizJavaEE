package com.smartquiz.controller;

import com.smartquiz.model.User;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet({"/CurrentUserController", "/api/auth/me"})
public class CurrentUserController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            ApiResponse.error(response, HttpServletResponse.SC_UNAUTHORIZED, "Authentication required");
            return;
        }
        ApiResponse.send(response, HttpServletResponse.SC_OK,
                "{\"success\":true,\"user\":" + JsonUtil.toJson(user) + "}");
    }
}
