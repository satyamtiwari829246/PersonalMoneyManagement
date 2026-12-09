
package servlet;

import dao.FinancialGoalDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/delete-financial-goal")
public class DeleteFinancialGoalServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        try {
            int goalId = Integer.parseInt(
                    request.getParameter("goalId"));

            if (goalId <= 0) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=invalid");
                return;
            }

            boolean success =
                    FinancialGoalDAO.deleteGoal(goalId, userId);

            if (success) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?success=deleted");
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals?error=failed");
        }
    }
}
