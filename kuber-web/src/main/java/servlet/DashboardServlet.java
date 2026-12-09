
package servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import service.DashboardDataService;
import service.DashboardDataServiceImpl;

import model.Transaction;
import model.Budget;
import model.FinancialGoal;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private static final ExecutorService executor =
            Executors.newFixedThreadPool(3);

    private final DashboardDataService service =
            new DashboardDataServiceImpl();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp");
            return;
        }

        int userId = (Integer) session.getAttribute("userId");
        // Register dashboard visit safely using synchronization
        int dashboardVisitCount = service.registerDashboardVisit();

        request.setAttribute("dashboardVisitCount", dashboardVisitCount);

        try {
            // Start three independent tasks concurrently
            Future<List<Transaction>> transactionsFuture =
                    executor.submit(() ->
                            service.getTransactions(userId));

            Future<List<Budget>> budgetsFuture =
                    executor.submit(() ->
                            service.getBudgets(userId));

            Future<List<FinancialGoal>> goalsFuture =
                    executor.submit(() ->
                            service.getFinancialGoals(userId));

            // Collect the results
            List<Transaction> transactions =
                    transactionsFuture.get();

            List<Budget> budgets =
                    budgetsFuture.get();

            List<FinancialGoal> goals =
                    goalsFuture.get();

            // Send data to JSP
            request.setAttribute("transactions", transactions);
            request.setAttribute("budgets", budgets);
            request.setAttribute("goals", goals);

            request.getRequestDispatcher("/dashboard.jsp")
                    .forward(request, response);

        } catch (Exception e) {

            throw new ServletException(
                    "Unable to load dashboard data", e);
        }
    }
    // Shutdown background threads when the application stops
    public static void shutdownExecutor() {
        executor.shutdown();
    }
}
