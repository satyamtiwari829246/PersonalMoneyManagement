
package com.kuber;

import dao.userDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin-register")
public class AdminRegisterServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/admin-register.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String verificationCode = request.getParameter("verificationCode");

        if (name == null || email == null || password == null ||
                confirmPassword == null || verificationCode == null ||
                name.trim().isEmpty() || email.trim().isEmpty() ||
                password.isEmpty() || confirmPassword.isEmpty() ||
                verificationCode.trim().isEmpty()) {

            showMessage(request, response, "Please fill in all fields.");
            return;
        }

        name = name.trim();
        email = email.trim();
        verificationCode = verificationCode.trim();

        if (password.length() < 8 || password.length() > 72) {
            showMessage(request, response, "Password must contain 8 to 72 characters.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showMessage(request, response, "Passwords do not match.");
            return;
        }

        userDAO dao = new userDAO();

        boolean result = dao.registerAdmin(
                name, email, password, verificationCode
        );

        if (result) {
            request.setAttribute(
                    "message",
                    "Admin account created successfully. Please login."
            );
            request.setAttribute("success", true);
        } else {
            request.setAttribute(
                    "message",
                    "Admin registration failed. Check the verification code or email."
            );
            request.setAttribute("success", false);
        }

        request.getRequestDispatcher("/admin-register.jsp").forward(request, response);
    }

    private void showMessage(HttpServletRequest request,
                             HttpServletResponse response,
                             String message)
            throws ServletException, IOException {

        request.setAttribute("message", message);
        request.setAttribute("success", false);
        request.getRequestDispatcher("/admin-register.jsp").forward(request, response);
    }
}
