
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

@WebServlet("/add-financial-goal")
public class AddFinancialGoalServlet extends HttpServlet {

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

            String goalName = request.getParameter("goalName");
            String targetAmountText =
                    request.getParameter("targetAmount");
            String targetDateText =
                    request.getParameter("targetDate");

            if (goalName == null || goalName.trim().isEmpty()
                    || targetAmountText == null
                    || targetAmountText.trim().isEmpty()) {

                response.sendRedirect(
                        request.getContextPath() + "/financial-goals.jsp?error=invalid");
                return;
            }

            double targetAmount = Double.parseDouble(targetAmountText);

            if (!Double.isFinite(targetAmount) || targetAmount <= 0) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals.jsp?error=invalid");
                return;
            }

            Date targetDate = null;

            if (targetDateText != null && !targetDateText.trim().isEmpty()) {
                targetDate = Date.valueOf(targetDateText);
            }

            FinancialGoal goal = new FinancialGoal();

            goal.setUserId(userId);
            goal.setGoalName(goalName.trim());
            goal.setTargetAmount(targetAmount);
            goal.setSavedAmount(0);
            goal.setTargetDate(targetDate);

            boolean success = FinancialGoalDAO.addGoal(goal);

            if (success) {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals.jsp?success=added");
            } else {
                response.sendRedirect(
                        request.getContextPath() + "/financial-goals.jsp?error=failed");
            }

        } catch (IllegalArgumentException e) {
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals.jsp?error=invalid");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(
                    request.getContextPath() + "/financial-goals.jsp?error=failed");
        }
    }
}
