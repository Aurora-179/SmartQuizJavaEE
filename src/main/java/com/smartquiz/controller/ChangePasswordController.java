package com.smartquiz.controller;
import com.smartquiz.model.User; 
import com.smartquiz.model.UserDaoAccess;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse; 
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/ChangePasswordController") public class ChangePasswordController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    User currentUser = (session != null) ? (User) session.getAttribute("user") : null;

    if (currentUser != null) {
        String newPassword = request.getParameter("newPassword");
        try {
            UserDaoAccess dao = new UserDaoAccess();
            boolean success = dao.updatePassword(currentUser.getId(), newPassword);
            if (success) {
                currentUser.setPassword(newPassword);
                request.setAttribute("message", "စကားဝှက် ပြောင်းလဲခြင်း အောင်မြင်ပါသည်။");
            }
        } catch (Exception e) {
            request.setAttribute("message", "Error updating password: " + e.getMessage());
        }
    }
    request.getRequestDispatcher("index.jsp").forward(request, response);
}
}