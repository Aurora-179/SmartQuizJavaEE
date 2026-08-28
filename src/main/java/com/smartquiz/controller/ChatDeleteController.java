package com.smartquiz.controller;

import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.util.ApiResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ChatDeleteController")
public class ChatDeleteController extends HttpServlet {
    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            int messageId = Integer.parseInt(request.getParameter("msgId"));
            boolean success = new ChatDaoAccess().deleteMessage(messageId);
            if (success) {
                ApiResponse.success(response);
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_NOT_FOUND, "Message not found");
            }
        } catch (NumberFormatException e) {
            ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Valid msgId is required");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error deleting message: " + e.getMessage());
        }
    }
}
