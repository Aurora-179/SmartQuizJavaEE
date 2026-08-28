package com.smartquiz.controller;

import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.model.ChatMessage;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ChatSendController")
public class ChatSendController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        ChatMessage message = new ChatMessage(
                0,
                request.getParameter("senderName"),
                request.getParameter("senderRole"),
                request.getParameter("message"),
                Boolean.parseBoolean(request.getParameter("isAnnouncement")),
                false,
                null);

        try {
            boolean success = new ChatDaoAccess().addMessage(message);
            if (success) {
                ApiResponse.send(response, HttpServletResponse.SC_CREATED,
                        "{\"success\":true,\"chatMessage\":" + JsonUtil.toJson(message) + "}");
            } else {
                ApiResponse.error(response, HttpServletResponse.SC_BAD_REQUEST, "Message could not be created");
            }
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Error sending message: " + e.getMessage());
        }
    }
}
