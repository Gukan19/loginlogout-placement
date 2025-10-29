package com.loginlogout;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Handles POST request from login form
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1️⃣ Get form data
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 2️⃣ Validate credentials (you can replace this with DB logic)
        if ("admin".equals(username) && "12345".equals(password)) {
            // 3️⃣ Create a session for the user
            HttpSession session = request.getSession();
            session.setAttribute("username", username);

            // 4️⃣ Redirect to welcome page
            response.sendRedirect("welcome.html");
        } else {
            // 5️⃣ Invalid credentials → show error page
            response.sendRedirect("error.html");
        }
    }
}
