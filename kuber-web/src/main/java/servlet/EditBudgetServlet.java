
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

@WebServlet("/edit-budget")
public class EditBudgetServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int userId = (Integer) session.getAttribute("userId");

            int id = Integer.parseInt(request.getParameter("id"));
            String category = request.getParameter("category");
            double amount = Double.parseDouble(request.getParameter("amount"));
            String duration = request.getParameter("duration");

            if (category == null || category.trim().isEmpty()
                    || !Double.isFinite(amount) || amount <= 0
                    || duration == null
                    || !(duration.equals("Weekly")
                    || duration.equals("Monthly")
                    || duration.equals("Yearly"))) {

                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            Budget budget = new Budget();
            budget.setId(id);
            budget.setUserId(userId);
            budget.setCategory(category.trim());
            budget.setAmount(amount);
            budget.setDuration(duration);

            if (BudgetDAO.updateBudget(budget)) {
                response.sendRedirect("budget");
            } else {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Budget could not be updated."
                );
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
