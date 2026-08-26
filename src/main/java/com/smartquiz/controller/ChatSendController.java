package com.smartquiz.controller;
import com.smartquiz.model.ChatMessage; 
import com.smartquiz.model.ChatDaoAccess;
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

    try {
        ChatDaoAccess dao = new ChatDaoAccess();
        dao.addMessage(msg);
    } catch (Exception e) {
        e.printStackTrace();
    }
    request.getRequestDispatcher("index.jsp").forward(request, response);
}
}