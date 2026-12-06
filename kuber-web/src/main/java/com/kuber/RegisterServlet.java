
package com.kuber;

import dao.userDAO;
import model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect(
                request.getContextPath() + "/register.jsp"
        );
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword =
                request.getParameter("confirmPassword");

        // Check empty fields
        if (name == null || email == null ||
                password == null || confirmPassword == null ||
                name.trim().isEmpty() || email.trim().isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty()) {

            showMessage(request, response,
                    "Please fill in all fields.");
            return;
        }

        name = name.trim();
        email = email.trim();

        // Check password confirmation
        if (!password.equals(confirmPassword)) {
            showMessage(request, response,
                    "Passwords do not match.");
            return;
        }

        // Check password length
        if (password.length() < 8 || password.length() > 72) {
            showMessage(request, response,
                    "Password must contain 8 to 72 characters.");
            return;
        }

        // Create User object
        User user = new User(name, email, password);

        // Register user in database
        boolean result = userDAO.createUser(user);

        if (result) {
            showMessage(request, response,
                    "Account created successfully! You can now login.");
        } else {
            showMessage(request, response,
                    "Registration failed. This email may already be registered.");
        }
    }

    private void showMessage(HttpServletRequest request,
                             HttpServletResponse response,
                             String message)
            throws ServletException, IOException {

        request.setAttribute("message", message);

        request.getRequestDispatcher("/register.jsp")
                .forward(request, response);
    }
}
