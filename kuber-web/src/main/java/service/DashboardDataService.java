
package service;

import model.Transaction;
import model.Budget;
import model.FinancialGoal;

import java.util.List;

public interface DashboardDataService {

    List<Transaction> getTransactions(int userId);

    List<Budget> getBudgets(int userId);

    List<FinancialGoal> getFinancialGoals(int userId);

    int registerDashboardVisit();
}
