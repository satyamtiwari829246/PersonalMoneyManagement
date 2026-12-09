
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

@WebServlet("/financial-goals")
public class FinancialGoalServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        List<FinancialGoal> goals =
                FinancialGoalDAO.getGoalsByUserId(userId);

        request.setAttribute("goals", goals);

        request.getRequestDispatcher("/financial-goals.jsp")
                .forward(request, response);
    }
}
