package com.smartquiz.util;

import com.smartquiz.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/** Small session and role checks shared by protected API resources. */
public final class ApiSecurity {
    private ApiSecurity() {
    }

    public static User requireAdmin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        User user = session == null ? null : (User) session.getAttribute("user");
        if (user == null) {
            ApiResponse.error(response, HttpServletResponse.SC_UNAUTHORIZED, "Authentication required");
            return null;
        }
        if (!"admin".equalsIgnoreCase(user.getRole())) {
            ApiResponse.error(response, HttpServletResponse.SC_FORBIDDEN, "Administrator access required");
            return null;
        }
        return user;
    }
}
