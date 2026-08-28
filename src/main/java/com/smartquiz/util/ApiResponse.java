package com.smartquiz.util;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/** Shared JSON response helpers for the API-only servlet layer. */
public final class ApiResponse {
    private ApiResponse() {
    }

    public static void send(HttpServletResponse response, int status, String json) throws IOException {
        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.setHeader("Cache-Control", "no-store");
        response.getWriter().write(json);
    }

    public static void success(HttpServletResponse response) throws IOException {
        send(response, HttpServletResponse.SC_OK, "{\"success\":true}");
    }

    public static void error(HttpServletResponse response, int status, String message) throws IOException {
        send(response, status,
                "{\"success\":false,\"message\":\"" + JsonUtil.escapeJson(message) + "\"}");
    }
}
