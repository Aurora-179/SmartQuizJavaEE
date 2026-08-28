package com.smartquiz.controller;

import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/UserStatusController")
public class UserStatusController extends HttpServlet {
    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int studentId = Integer.parseInt(request.getParameter("stdId"));
            String status = request.getParameter("status");
            if (!"approved".equalsIgnoreCase(status) && !"suspended".equalsIgnoreCase(status)) {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST,
                        "status must be approved or suspended");
                return;
            }

            boolean success = new UserDaoAccess().updateStudentStatus(studentId, status);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_OK,
                        "{\"success\":true,\"studentId\":" + studentId
                                + ",\"status\":\"" + JsonUtil.escapeJson(status) + "\"}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_NOT_FOUND, "Student not found");
            }
        } catch (NumberFormatException e) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Valid stdId is required");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error updating student status: " + e.getMessage());
        }
    }
}
