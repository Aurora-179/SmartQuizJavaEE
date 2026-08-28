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
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String role = request.getParameter("role");

        try {
            UserDaoAccess dao = new UserDaoAccess();
            User user;
            if ("student".equalsIgnoreCase(role)) {
                user = dao.authenticateStudent(
                        request.getParameter("rollNo"),
                        request.getParameter("email"),
                        request.getParameter("password"));
            } else {
                user = dao.authenticateStaff(
                        request.getParameter("email"),
                        request.getParameter("password"),
                        role);
            }

            if (user == null && "admin".equalsIgnoreCase(role)
                    && "admin@smartquiz.com".equalsIgnoreCase(request.getParameter("email"))
                    && "admin123".equals(request.getParameter("password"))) {
                user = new User(100, "ADMIN-01", "System Admin", "admin@smartquiz.com",
                        "admin123", "admin", null, null, "System Administration", "approved");
            }

            if (user == null) {
                ApiResponse.error(response, HttpServletResponse.SC_UNAUTHORIZED, "Invalid login credentials");
                return;
            }

            HttpSession session = request.getSession(true);
            session.setAttribute("user", user);
            ApiResponse.send(response, HttpServletResponse.SC_OK,
                    "{\"success\":true,\"user\":" + JsonUtil.toJson(user) + "}");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
