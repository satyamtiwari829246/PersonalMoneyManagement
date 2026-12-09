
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
import java.sql.Date;
import java.util.List;

@WebServlet("/edit-financial-goal")
public class EditFinancialGoalServlet extends HttpServlet {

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
            int goalId = Integer.parseInt(request.getParameter("goalId"));

            String goalName = request.getParameter("goalName");
            double targetAmount =
                    Double.parseDouble(request.getParameter("targetAmount"));

            String targetDateText = request.getParameter("targetDate");

            if (goalId <= 0 || goalName == null
                    || goalName.trim().isEmpty()
                    || !Double.isFinite(targetAmount)
                    || targetAmount <= 0) {

                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=invalid");
                return;
            }

            if (targetDateText == null) {
                targetDateText = "";
            }

            Date targetDate = targetDateText.trim().isEmpty()
                    ? null : Date.valueOf(targetDateText);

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
                    || targetAmount < selectedGoal.getSavedAmount()) {

                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=invalid");
                return;
            }

            FinancialGoal goal = new FinancialGoal();

            goal.setId(goalId);
            goal.setUserId(userId);
            goal.setGoalName(goalName.trim());
            goal.setTargetAmount(targetAmount);
            goal.setTargetDate(targetDate);

            boolean success = FinancialGoalDAO.updateGoal(goal);

            if (success) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?success=edited");
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals?error=failed");
            }

        } catch (IllegalArgumentException e) {
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals?error=failed");
        }
    }
}
