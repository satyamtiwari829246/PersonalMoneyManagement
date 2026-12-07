
package servlet;

import dao.TransactionDAO;
import model.Transaction;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/edit-transaction")
public class EditTransactionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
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

            Transaction transaction =
                    TransactionDAO.getTransactionByIdAndUserId(
                            transactionId, userId);

            if (transaction == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND,
                        "Transaction not found.");
                return;
            }

            request.setAttribute("transaction", transaction);

            request.getRequestDispatcher(
                    "/edit-transaction.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid transaction ID.");
        }
    }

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
            int id = Integer.parseInt(request.getParameter("id"));

            Transaction transaction = new Transaction();

            transaction.setId(id);
            transaction.setUserId(userId);
            transaction.setType(request.getParameter("type"));
            transaction.setAmount(
                    new java.math.BigDecimal(request.getParameter("amount")));
            transaction.setCategory(request.getParameter("category"));
            transaction.setDescription(
                    request.getParameter("description"));
            transaction.setTransactionDate(
                    java.time.LocalDate.parse(
                            request.getParameter("transactionDate")));

            boolean updated =
                    TransactionDAO.updateTransaction(transaction);

            if (updated) {
                response.sendRedirect("transaction-history");
            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Transaction could not be updated.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid transaction details.");
        }
    }
}
