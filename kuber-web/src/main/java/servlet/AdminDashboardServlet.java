package com.kuber;

import dao.userDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.UUID;

@WebServlet("/admin-dashboard")
public class AdminDashboardServlet extends HttpServlet {

    private boolean isAdmin(HttpSession session) {

        return session != null
                && session.getAttribute("userId") != null
                && "Admin".equalsIgnoreCase(
                String.valueOf(session.getAttribute("role"))
        );
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        if (!isAdmin(session)) {

            response.sendRedirect(
                    request.getContextPath() + "/dashboard"
            );
            return;
        }

        // CSRF token for status update forms
        String csrfToken = (String) session.getAttribute("adminCsrfToken");

        if (csrfToken == null) {
            csrfToken = UUID.randomUUID().toString();
            session.setAttribute("adminCsrfToken", csrfToken);
        }

        userDAO dao = new userDAO();

        request.setAttribute("users", dao.getAllUsers());

        request.setAttribute(
                "adminMessage",
                session.getAttribute("adminMessage")
        );

        session.removeAttribute("adminMessage");

        request.getRequestDispatcher("/admin-dashboard.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (!isAdmin(session)) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );
            return;
        }

        // Verify CSRF token
        String sessionToken =
                (String) session.getAttribute("adminCsrfToken");

        String requestToken =
                request.getParameter("csrfToken");

        if (sessionToken == null ||
                requestToken == null ||
                !sessionToken.equals(requestToken)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Invalid security token."
            );
            return;
        }

        String userIdText = request.getParameter("userId");
        String newStatus = request.getParameter("status");

        try {

            int userId = Integer.parseInt(userIdText);

            userDAO dao = new userDAO();

            boolean updated =
                    dao.updateUserStatus(userId, newStatus);

            if (updated) {

                session.setAttribute(
                        "adminMessage",
                        "User status updated successfully."
                );

            } else {

                session.setAttribute(
                        "adminMessage",
                        "Status update failed. Only normal User accounts can be updated."
                );
            }

        } catch (NumberFormatException | NullPointerException e) {

            session.setAttribute(
                    "adminMessage",
                    "Invalid user ID."
            );
        }

        response.sendRedirect(
                request.getContextPath() + "/admin-dashboard"
        );
    }
}