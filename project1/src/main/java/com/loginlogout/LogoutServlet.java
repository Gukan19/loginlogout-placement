package com.loginlogout;


import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles GET request when user clicks "Logout"
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️⃣ Get the current session (if exists)
        HttpSession session = request.getSession(false);

        // 2️⃣ If session exists, invalidate it
        if (session != null) {
            session.invalidate();
        }

        // 3️⃣ Redirect to login page with logout message
        response.sendRedirect("login.html?message=You+have+successfully+logged+out");
    }
}
