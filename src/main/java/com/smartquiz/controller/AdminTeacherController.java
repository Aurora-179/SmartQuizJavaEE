package com.smartquiz.controller;
import com.smartquiz.model.User; 
import com.smartquiz.model.UserDaoAccess;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/AdminTeacherController") 
public class AdminTeacherController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String department = request.getParameter("department");
    String password = request.getParameter("password");

    User teacher = new User(0, null, name, email, password, "teacher", null, null, department, "approved");

    try {
        UserDaoAccess dao = new UserDaoAccess();
        boolean success = dao.addTeacher(teacher);
        if (success) {
            request.setAttribute("message", "ဆရာ/ဆရာမ အကောင့် အသစ်ဖန်တီးခြင်း အောင်မြင်ပါသည်။");
        }
    } catch (Exception e) {
        request.setAttribute("message", "Error adding teacher: " + e.getMessage());
    }
    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}