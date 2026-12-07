
package servlet;

import dao.BudgetDAO;
import model.Budget;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/add-budget")
public class AddBudgetServlet extends HttpServlet {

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
            String category = request.getParameter("category");
            double amount = Double.parseDouble(
                    request.getParameter("amount"));
            String duration = request.getParameter("duration");

            if (category == null || category.trim().isEmpty()
                    || !Double.isFinite(amount) || amount <= 0
                    || duration == null || duration.trim().isEmpty()) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                        "Please enter valid budget details.");
                return;
            }

            Budget budget = new Budget();

            budget.setUserId(userId);
            budget.setCategory(category.trim());
            budget.setAmount(amount);
            budget.setDuration(duration);

            boolean saved = BudgetDAO.addBudget(budget);

            if (saved) {
                response.sendRedirect("budget");
            } else {
                response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                        "Unable to save budget.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid budget amount.");
        }
    }
}
