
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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@WebServlet("/add-transaction")
public class AddTransactionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String contextPath = request.getContextPath();

        // Check login session
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {

            String type = request.getParameter("type");
            String amountText = request.getParameter("amount");
            String category = request.getParameter("category");
            String description = request.getParameter("description");
            String dateText = request.getParameter("transactionDate");

            // Validate input
            if (type == null ||
                    amountText == null ||
                    category == null ||
                    dateText == null) {

                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?error=invalid");
                return;
            }

            type = type.trim();
            category = category.trim();

            if (!type.equals("Income") && !type.equals("Expense")) {
                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?error=invalid");
                return;
            }

            BigDecimal amount = new BigDecimal(amountText.trim());

            if (amount.compareTo(BigDecimal.ZERO) <= 0 ||
                    category.isEmpty() ||
                    category.length() > 50) {

                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?error=invalid");
                return;
            }

            LocalDate transactionDate =
                    LocalDate.parse(dateText.trim());

            if (transactionDate.isAfter(LocalDate.now())) {
                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?error=date");
                return;
            }

            Transaction transaction = new Transaction(
                    userId,
                    type,
                    amount,
                    category,
                    description,
                    transactionDate
            );

            boolean success =
                    TransactionDAO.addTransaction(transaction);

            if (success) {
                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?success=true");
            } else {
                response.sendRedirect(
                        contextPath + "/add-transaction.jsp?error=failed");
            }

        } catch (NumberFormatException | DateTimeParseException e) {

            response.sendRedirect(
                    contextPath + "/add-transaction.jsp?error=invalid");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect(
                    contextPath + "/add-transaction.jsp?error=failed");
        }
    }
}
