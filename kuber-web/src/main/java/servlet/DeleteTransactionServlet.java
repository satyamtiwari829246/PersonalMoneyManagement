
package servlet;

import dao.TransactionDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/delete-transaction")
public class DeleteTransactionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {
            int transactionId = Integer.parseInt(
                    request.getParameter("id"));

            boolean deleted = TransactionDAO.deleteTransaction(
                    transactionId, userId);

            if (deleted) {
                response.sendRedirect("transaction-history");
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Transaction could not be deleted.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid transaction ID.");
        }
    }
}
