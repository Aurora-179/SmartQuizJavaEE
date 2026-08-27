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

@WebServlet("/ChangePasswordController") 
public class ChangePasswordController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    User currentUser = (session != null) ? (User) session.getAttribute("user") : null;
    boolean success = false;
    String errorMessage = null;

    String userIdStr = request.getParameter("userId");
    int userId = (currentUser != null) ? currentUser.getId() : (userIdStr != null ? Integer.parseInt(userIdStr) : 0);
    String newPassword = request.getParameter("newPassword");

    if (userId > 0 && newPassword != null && !newPassword.trim().isEmpty()) {
        try {
            UserDaoAccess dao = new UserDaoAccess();
            success = dao.updatePassword(userId, newPassword);
            if (success) {
                if (currentUser != null) currentUser.setPassword(newPassword);
                request.setAttribute("message", "စကားဝှက် ပြောင်းလဲခြင်း အောင်မြင်ပါသည်။");
            }
        } catch (Exception e) {
            errorMessage = e.getMessage();
            request.setAttribute("message", "Error updating password: " + errorMessage);
        }
    } else {
        errorMessage = "Invalid user session or password parameter";
    }

    String accept = request.getHeader("Accept");
    String format = request.getParameter("format");
    boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

    if (isJson) {
        response.setContentType("application/json;charset=UTF-8");
        if (success) {
            response.getWriter().write("{\"success\":true}");
        } else {
            response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
        }
        return;
    }

    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}