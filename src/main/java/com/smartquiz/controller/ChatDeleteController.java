package com.smartquiz.controller;
import com.smartquiz.model.ChatDaoAccess;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/ChatDeleteController") 
public class ChatDeleteController extends HttpServlet {
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    int msgId = Integer.parseInt(request.getParameter("msgId"));

    try {
        ChatDaoAccess dao = new ChatDaoAccess();
        dao.deleteMessage(msgId);
    } catch (Exception e) {
        e.printStackTrace();
    }
    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}