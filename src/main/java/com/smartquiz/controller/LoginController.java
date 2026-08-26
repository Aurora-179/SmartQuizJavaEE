package com.smartquiz.controller;
import com.smartquiz.model.User; 
import com.smartquiz.model.UserDaoAccess;
import jakarta.servlet.ServletException; import jakarta.servlet.annotation.WebServlet; import jakarta.servlet.http.HttpServlet; import jakarta.servlet.http.HttpServletRequest; import jakarta.servlet.http.HttpServletResponse; import jakarta.servlet.http.HttpSession;
import java.io.IOException;
@WebServlet("/LoginController") 
public class LoginController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String role = request.getParameter("role");
    User user = null;

    try {
        UserDaoAccess dao = new UserDaoAccess();
        if ("student".equalsIgnoreCase(role)) {
            user = dao.authenticateStudent(request.getParameter("rollNo"), request.getParameter("email"), request.getParameter("password"));
        } else {
            user = dao.authenticateStaff(request.getParameter("email"), request.getParameter("password"), role);
        }

        if (user != null) {
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            request.setAttribute("user", user);
        } else {
            request.setAttribute("message", "အကောင့်ဝင်ရောက်မှု မအောင်မြင်ပါ (Invalid Login Credentials)");
        }
    } catch (Exception e) {
        request.setAttribute("message", "Database Error: " + e.getMessage());
    }
    request.getRequestDispatcher("index.jsp").forward(request, response);
}
}