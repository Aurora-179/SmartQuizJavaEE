package com.smartquiz.controller;

import com.smartquiz.model.User; 
import com.smartquiz.model.UserDaoAccess;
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
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = request.getParameter("role");
        User user = null;
        String errorMessage = null;

        try {
            UserDaoAccess dao = new UserDaoAccess();
            if ("student".equalsIgnoreCase(role)) {
                user = dao.authenticateStudent(request.getParameter("rollNo"), request.getParameter("email"), request.getParameter("password"));
            } else {
                user = dao.authenticateStaff(request.getParameter("email"), request.getParameter("password"), role);
            }

            // Fallback check for default admin if DB record not created yet
            if (user == null && "admin".equalsIgnoreCase(role)) {
                String email = request.getParameter("email");
                String pass = request.getParameter("password");
                if ("admin@smartquiz.com".equalsIgnoreCase(email) && "admin123".equals(pass)) {
                    user = new User(100, "ADMIN-01", "System Admin", "admin@smartquiz.com", "admin123", "admin", null, null, "System Administration", "approved");
                }
            }

            if (user != null) {
                HttpSession session = request.getSession();
                session.setAttribute("user", user);
                request.setAttribute("user", user);
            } else {
                errorMessage = "အကောင့်ဝင်ရောက်မှု မအောင်မြင်ပါ (Invalid Login Credentials)";
                request.setAttribute("message", errorMessage);
            }
        } catch (Exception e) {
            errorMessage = "Database Error: " + e.getMessage();
            request.setAttribute("message", errorMessage);
        }

        String accept = request.getHeader("Accept");
        String format = request.getParameter("format");
        boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

        if (isJson) {
            response.setContentType("application/json;charset=UTF-8");
            if (user != null) {
                response.getWriter().write("{\"success\":true,\"user\":" + JsonUtil.toJson(user) + "}");
            } else {
                response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
            }
            return;
        }

        request.getRequestDispatcher("DashboardDataController").forward(request, response);
    }
}
