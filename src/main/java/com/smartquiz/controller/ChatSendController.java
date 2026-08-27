package com.smartquiz.controller;

import com.smartquiz.model.ChatMessage; 
import com.smartquiz.model.ChatDaoAccess;
import com.smartquiz.util.JsonUtil;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/ChatSendController") 
public class ChatSendController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String senderName = request.getParameter("senderName");
    String senderRole = request.getParameter("senderRole");
    String messageText = request.getParameter("message");
    boolean isAnnouncement = Boolean.parseBoolean(request.getParameter("isAnnouncement"));

    ChatMessage msg = new ChatMessage(0, senderName, senderRole, messageText, isAnnouncement, false, null);
    boolean success = false;
    String errorMessage = null;

    try {
        ChatDaoAccess dao = new ChatDaoAccess();
        success = dao.addMessage(msg);
    } catch (Exception e) {
        e.printStackTrace();
        errorMessage = e.getMessage();
    }

    String accept = request.getHeader("Accept");
    String format = request.getParameter("format");
    boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

    if (isJson) {
        response.setContentType("application/json;charset=UTF-8");
        if (success) {
            response.getWriter().write("{\"success\":true,\"chatMessage\":" + JsonUtil.toJson(msg) + "}");
        } else {
            response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
        }
        return;
    }

    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}