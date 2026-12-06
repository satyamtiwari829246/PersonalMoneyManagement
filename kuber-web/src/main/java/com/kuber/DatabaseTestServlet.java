
package com.kuber;

import database.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;

@WebServlet("/database-test")
public class DatabaseTestServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        try (Connection connection = DBConnection.con()) {

            if (connection != null && !connection.isClosed()) {
                response.getWriter().println(
                        "<h1>Database Connected Successfully!</h1>"
                );
            } else {
                response.getWriter().println(
                        "<h1>Database Connection Failed!</h1>"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();

            response.getWriter().println(
                    "<h1>Database Connection Error!</h1>"
            );
        }
    }
}
