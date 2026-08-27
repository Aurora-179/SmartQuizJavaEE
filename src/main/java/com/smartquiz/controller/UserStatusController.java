package com.smartquiz.controller;

import com.smartquiz.model.UserDaoAccess;
import com.smartquiz.util.JsonUtil;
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
    String status = request.getParameter("status"); // 'approved' သို့မဟုတ် 'suspended'
    boolean success = false;
    String errorMessage = null;

    try {
        UserDaoAccess dao = new UserDaoAccess();
        success = dao.updateStudentStatus(studentId, status);
        if (success) {
            request.setAttribute("message", "ကျောင်းသား အကောင့် အခြေအနေ ပြင်ဆင်ပြီးပါပြီ။");
        }
    } catch (Exception e) {
        e.printStackTrace();
        errorMessage = e.getMessage();
        request.setAttribute("message", "Error updating student status: " + errorMessage);
    }

    String accept = request.getHeader("Accept");
    String format = request.getParameter("format");
    boolean isJson = "json".equalsIgnoreCase(format) || (accept != null && accept.contains("application/json"));

    if (isJson) {
        response.setContentType("application/json;charset=UTF-8");
        if (success) {
            response.getWriter().write("{\"success\":true,\"studentId\":" + studentId + ",\"status\":\"" + JsonUtil.escapeJson(status) + "\"}");
        } else {
            response.getWriter().write("{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(errorMessage) + "\"}");
        }
        return;
    }

    request.getRequestDispatcher("DashboardDataController").forward(request, response);
}
}