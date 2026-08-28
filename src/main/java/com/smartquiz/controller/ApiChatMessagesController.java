package com.smartquiz.controller;

import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.util.ApiResponse;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/api/chat/messages")
public class ApiChatMessagesController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            ApiResponse.send(response, HttpServletResponse.SC_OK,
                    "{\"success\":true,\"messages\":"
                            + JsonUtil.chatMessageListToJson(new ChatDaoAccess().getAllMessages()) + "}");
        } catch (Exception e) {
            ApiResponse.error(response, HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Database error: " + e.getMessage());
        }
    }
}
