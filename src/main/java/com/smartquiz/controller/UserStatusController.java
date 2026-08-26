package com.smartquiz.controller;
import com.smartquiz.model.UserDaoAccess;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
@WebServlet("/UserStatusController")
public class UserStatusController extends HttpServlet {
@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {
int studentId = Integer.parseInt(request.getParameter("stdId"));
String status = request.getParameter("status"); // 'approved' သိုမဟုတ် 'pending'
try {
UserDaoAccess dao = new UserDaoAccess();
// Database တွင် Student Status ကို အဆင့်မြှင့်ခြင်း
boolean success = dao.updateStudentStatus(studentId, status);
if (success) {
request.setAttribute("message", "ကျောင်းသား အကောင့် အခြေအနေ ပြင်ဆင်ပြီးပါပြီ။");
}
} catch (Exception e) {
e.printStackTrace();
request.setAttribute("message", "Error updating student status: " + e.getMessage());
}
request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}