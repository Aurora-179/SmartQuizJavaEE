package com.smartquiz.controller;

import com.smartquiz.model.User;
import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/ChangePasswordController")
public class ChangePasswordController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User currentUser = (session != null) ? (User) session.getAttribute("user") : null;
        String newPassword = request.getParameter("newPassword");

        if (currentUser == null) {
            ApiResponse.error(response, HttpServletResponse.SC_UNAUTHORIZED, "Authentication required");
            return;
        }
        if (newPassword == null || newPassword.isBlank()) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "newPassword is required");
            return;
        }

        try {
            boolean success = new UserDaoAccess().updatePassword(currentUser.getId(), newPassword);
            if (success) {
                currentUser.setPassword(newPassword);
                ApiResponse.success(response);
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Password could not be updated");
            }
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error updating password: " + e.getMessage());
        }
    }
}
