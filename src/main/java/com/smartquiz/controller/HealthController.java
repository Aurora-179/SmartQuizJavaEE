package com.smartquiz.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** A small landing page for the API server; it does not expose application data. */
@WebServlet("/HealthController")
public class HealthController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String contextPath = request.getContextPath();
        response.setContentType("text/html");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");
        response.getWriter().write("""
                <!doctype html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>SmartQuiz Backend Server</title>
                    <style>
                        :root { color-scheme: dark; }
                        * { box-sizing: border-box; }
                        body { margin: 0; min-height: 100vh; display: grid; place-items: center; background: #0f172a; color: #e2e8f0; font-family: Arial, sans-serif; }
                        main { width: min(760px, calc(100%% - 32px)); padding: 40px; border: 1px solid #334155; border-radius: 18px; background: #172033; box-shadow: 0 24px 64px rgba(0, 0, 0, .3); }
                        .badge { display: inline-block; padding: 7px 11px; border-radius: 999px; background: #14532d; color: #bbf7d0; font-size: 14px; font-weight: 700; }
                        h1 { margin: 20px 0 10px; font-size: 32px; }
                        p { color: #cbd5e1; line-height: 1.6; }
                        code { display: block; margin-top: 18px; padding: 13px; overflow-wrap: anywhere; border-radius: 8px; background: #0f172a; color: #93c5fd; }
                        h2 { margin: 32px 0 12px; font-size: 18px; }
                        ul { display: grid; gap: 9px; margin: 0; padding: 0; list-style: none; }
                        li { display: flex; gap: 10px; align-items: center; padding: 10px 12px; border-radius: 8px; background: #0f172a; font-family: monospace; }
                        b { min-width: 55px; color: #86efac; }
                        .post { color: #93c5fd; } .put { color: #fcd34d; } .delete { color: #fca5a5; }
                    </style>
                </head>
                <body>
                    <main>
                        <span class="badge">● Server running</span>
                        <h1>SmartQuiz Backend Server</h1>
                        <p>This server provides the SmartQuiz API for a separate frontend application.</p>
                        <code>API base: %s</code>
                        <h2>Available API routes</h2>
                        <ul>
                            <li><b>GET</b> /api/auth/me</li>
                            <li><b>GET</b> /api/quizzes and /api/quizzes/{id}</li>
                            <li><b>GET</b> /api/chat/messages</li>
                            <li><b>GET</b> /api/admin/students</li>
                            <li><b>GET</b> /api/admin/teachers</li>
                            <li><b>GET</b> /api/admin/attempts</li>
                            <li><b class="post">POST</b> /LoginController</li>
                            <li><b class="post">POST</b> /LogoutController</li>
                            <li><b class="post">POST</b> /ChangePasswordController</li>
                            <li><b class="post">POST</b> /AdminStudentController</li>
                            <li><b class="post">POST</b> /AdminTeacherController</li>
                            <li><b class="post">POST</b> /QuizCreateController</li>
                            <li><b class="put">PUT</b> /QuizUpdateController</li>
                            <li><b class="delete">DELETE</b> /QuizDeleteController</li>
                            <li><b class="post">POST</b> /QuizSubmitController</li>
                            <li><b class="put">PUT</b> /UserStatusController</li>
                            <li><b class="post">POST</b> /ChatSendController</li>
                            <li><b class="post">POST</b> /ChatPinController</li>
                            <li><b class="delete">DELETE</b> /ChatDeleteController</li>
                        </ul>
                    </main>
                </body>
                </html>
                """.formatted(contextPath));
    }
}
