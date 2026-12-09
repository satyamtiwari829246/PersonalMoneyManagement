
package service;

import dao.TransactionDAO;
import dao.BudgetDAO;
import dao.FinancialGoalDAO;

import model.Transaction;
import model.Budget;
import model.FinancialGoal;

import java.util.List;

public class DashboardDataServiceImpl implements DashboardDataService {

    @Override
    public List<Transaction> getTransactions(int userId) {
        return TransactionDAO.getTransactionsByUserId(userId);
    }

    @Override
    public List<Budget> getBudgets(int userId) {
        return BudgetDAO.getBudgetsByUserId(userId);
    }

    @Override
    public List<FinancialGoal> getFinancialGoals(int userId) {
        return FinancialGoalDAO.getGoalsByUserId(userId);
    }

    // Shared counter for dashboard visits
    private int dashboardVisitCount = 0;

    // Synchronization: only one thread can update this counter at a time
    @Override
    public synchronized int registerDashboardVisit() {
        dashboardVisitCount++;
        return dashboardVisitCount;
    }

}
