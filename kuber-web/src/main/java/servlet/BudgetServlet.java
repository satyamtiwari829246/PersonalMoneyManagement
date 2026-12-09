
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
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@WebServlet("/budget")
public class BudgetServlet extends HttpServlet {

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

        List<Budget> budgets =
                BudgetDAO.getBudgetsByUserId(userId);

        request.setAttribute("budgets", budgets);
        Map<Integer, Double> spendingMap = new HashMap<>();

        for (Budget budget : budgets) {

            double spent = BudgetDAO.getTotalSpent(
                    userId,
                    budget.getCategory(),
                    budget.getDuration()
            );

            spendingMap.put(budget.getId(), spent);
        }

        request.setAttribute("spendingMap", spendingMap);

        request.getRequestDispatcher("budget.jsp")
                .forward(request, response);
    }
}
