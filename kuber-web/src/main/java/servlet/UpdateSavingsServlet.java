
package servlet;

import dao.FinancialGoalDAO;
import model.FinancialGoal;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/update-savings")
public class UpdateSavingsServlet extends HttpServlet {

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

            double savedAmount = Double.parseDouble(
                    request.getParameter("savedAmount"));

            if (goalId <= 0 || !Double.isFinite(savedAmount)
                    || savedAmount < 0) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=invalid");
                return;
            }

            List<FinancialGoal> goals =
                    FinancialGoalDAO.getGoalsByUserId(userId);

            FinancialGoal selectedGoal = null;

            for (FinancialGoal goal : goals) {
                if (goal.getId() == goalId) {
                    selectedGoal = goal;
                    break;
                }
            }

            if (selectedGoal == null
                    || savedAmount > selectedGoal.getTargetAmount()) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=invalid");
                return;
            }

            boolean success = FinancialGoalDAO.updateSavedAmount(
                    goalId, userId, savedAmount);

            if (success) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?success=saved");
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=failed");
            }

        } catch (NumberFormatException e) {
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals?error=failed");
        }
    }
}
