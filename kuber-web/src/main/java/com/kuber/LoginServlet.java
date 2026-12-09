
package com.kuber;

import dao.userDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
                request.getContextPath() + "/login.jsp"
        );
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Validate input
        if (email == null || password == null ||
                email.trim().isEmpty() || password.isEmpty()) {

            showMessage(request, response,
                    "Please enter email and password.");
            return;
        }

        email = email.trim();

        userDAO dao = new userDAO();

        // Verify login credentials
        boolean valid = dao.loginuser(email, password);

        if (valid) {

            int userId = dao.getUserId(email, password);
            String role = dao.getUserRole(email, password);

            // Create session
            HttpSession session = request.getSession(true);
            request.changeSessionId();

            session.setAttribute("userId", userId);
            session.setAttribute("email", email);
            session.setAttribute("role", role);

            // Role-based dashboard redirection
            if ("Admin".equalsIgnoreCase(
                    role == null ? "" : role.trim())) {

                response.sendRedirect(
                        request.getContextPath() + "/admin-dashboard"
                );

            } else {

                response.sendRedirect(
                        request.getContextPath() + "/dashboard"
                );
            }

        } else {

            showMessage(request, response,
                    "Invalid email or password.");
        }
    }

    private void showMessage(HttpServletRequest request,
                             HttpServletResponse response,
                             String message)
            throws ServletException, IOException {

        request.setAttribute("message", message);

        request.getRequestDispatcher("/login.jsp")
                .forward(request, response);
    }
}
