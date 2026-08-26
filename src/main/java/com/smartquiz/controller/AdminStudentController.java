package com.smartquiz.controller;
import com.smartquiz.model.User; 
import com.smartquiz.model.UserDaoAccess;
import jakarta.servlet.ServletException; 
import jakarta.servlet.annotation.WebServlet; 
import jakarta.servlet.http.HttpServlet; 
import jakarta.servlet.http.HttpServletRequest; 
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/AdminStudentController") 
public class AdminStudentController extends HttpServlet {
protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    String rollNo = request.getParameter("rollNo");
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String year = request.getParameter("year");
    String major = request.getParameter("major");
    String password = request.getParameter("password");

    User student = new User(0, rollNo, name, email, password, "student", year, major, null, "approved");

    try {
        UserDaoAccess dao = new UserDaoAccess();
        boolean success = dao.addStudent(student);
        if (success) {
            request.setAttribute("message", "ကျောင်းသားအကောင့် အသစ်ဖန်တီးခြင်း အောင်မြင်ပါသည်။");
        }
    } catch (Exception e) {
        request.setAttribute("message", "Error adding student: " + e.getMessage());
    }
    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}