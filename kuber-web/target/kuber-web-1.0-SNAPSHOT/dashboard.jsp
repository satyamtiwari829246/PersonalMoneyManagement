
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="dao.BudgetDAO" %>
<%@ page import="model.Transaction" %>
<%@ page import="model.Budget" %>
<%@ page import="model.FinancialGoal" %>
<%@ page import="java.util.List" %>
<%@ page import="java.math.BigDecimal" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    // Receive data loaded by DashboardServlet
    List<Transaction> transactions =
        (List<Transaction>) request.getAttribute("transactions");

    List<Budget> budgets =
        (List<Budget>) request.getAttribute("budgets");

    List<FinancialGoal> goals =
        (List<FinancialGoal>) request.getAttribute("goals");

    // Receive synchronized dashboard visit count
    Integer dashboardVisitCount =
        (Integer) request.getAttribute("dashboardVisitCount");

    // Ensure all dashboard data is available
    if (transactions == null || budgets == null ||
        goals == null || dashboardVisitCount == null) {

        response.sendRedirect(request.getContextPath() + "/dashboard");
        return;
    }

    String email = (String) session.getAttribute("email");
    String role = (String) session.getAttribute("role");

    String safeEmail = email == null ? "" :
        email.replace("&", "&amp;")
             .replace("<", "&lt;")
             .replace(">", "&gt;")
             .replace("\"", "&quot;");

    String safeRole = role == null ? "" :
        role.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;");

    // Calculate budget alerts
    int warningCount = 0;
    int exceededCount = 0;

    for (Budget budget : budgets) {

        double spent = BudgetDAO.getTotalSpent(
            userId,
            budget.getCategory(),
            budget.getDuration()
        );

        double percentage = budget.getAmount() > 0
            ? (spent / budget.getAmount()) * 100
            : 0;

        if (percentage >= 100) {
            exceededCount++;
        } else if (percentage >= 80) {
            warningCount++;
        }
    }

    // Calculate total income and expenses
    BigDecimal totalIncome = BigDecimal.ZERO;
    BigDecimal totalExpense = BigDecimal.ZERO;

    for (Transaction transaction : transactions) {

        if ("Income".equalsIgnoreCase(transaction.getType())) {
            totalIncome = totalIncome.add(transaction.getAmount());
        } else if ("Expense".equalsIgnoreCase(transaction.getType())) {
            totalExpense = totalExpense.add(transaction.getAmount());
        }
    }

    BigDecimal balance = totalIncome.subtract(totalExpense);

    NumberFormat currency =
        NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    String formattedIncome = currency.format(totalIncome);
    String formattedExpense = currency.format(totalExpense);
    String formattedBalance = currency.format(balance);
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Kuber Manager - Dashboard</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: white;
        }

        .navbar {
            background: #1e293b;
            padding: 20px 40px;
            font-size: 22px;
            font-weight: bold;
        }

        .navbar a {
            float: right;
            color: #22c55e;
            text-decoration: none;
            font-size: 16px;
        }

        .container {
            max-width: 1000px;
            margin: 40px auto;
            padding: 20px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 20px;
            margin-top: 30px;
        }

        .card {
            background: #1e293b;
            padding: 25px;
            border-radius: 12px;
        }

        .card h3 {
            color: #cbd5e1;
            font-size: 16px;
        }

        .amount {
            font-size: 25px;
            font-weight: bold;
        }

        .income {
            color: #22c55e;
        }

        .expense {
            color: #f87171;
        }

        .balance {
            color: #38bdf8;
        }

        .info {
            margin: 18px 0;
            color: #cbd5e1;
        }

        .value {
            color: #22c55e;
            font-weight: bold;
        }

        .links {
            margin-top: 30px;
        }

        .links a {
            display: inline-block;
            padding: 12px 20px;
            margin: 8px 8px 8px 0;
            background: #22c55e;
            color: white;
            text-decoration: none;
            border-radius: 6px;
        }

        .links a:hover {
            background: #16a34a;
        }

        .budget-alert {
            padding: 18px;
            margin-top: 25px;
            border-radius: 8px;
            font-weight: bold;
        }

        .budget-warning {
            background: #713f12;
            color: #facc15;
            border: 1px solid #eab308;
        }

        .budget-danger {
            background: #7f1d1d;
            color: #fca5a5;
            border: 1px solid #ef4444;
        }

        .budget-safe {
            background: #14532d;
            color: #86efac;
            border: 1px solid #22c55e;
        }
    </style>
</head>

<body>

<div class="navbar">
    Kuber Manager
    <a href="<%= request.getContextPath() %>/logout">Logout</a>
</div>

<div class="container">

    <h1>Welcome to Kuber Manager!</h1>
    <p>Your personal money management dashboard.</p>

    <!-- Budget Alerts -->

    <% if (exceededCount > 0) { %>

        <div class="budget-alert budget-danger">
            Budget Alert! You have exceeded
            <%= exceededCount %> budget(s).
            Please control your spending.

            <br><br>

            <a href="<%= request.getContextPath() %>/budget"
               style="color:white;">
                View Budgets →
            </a>
        </div>

    <% } else if (warningCount > 0) { %>

        <div class="budget-alert budget-warning">
            Warning! You have reached 80% of
            <%= warningCount %> budget(s).

            <br><br>

            <a href="<%= request.getContextPath() %>/budget"
               style="color:white;">
                View Budgets →
            </a>
        </div>

    <% } else if (!budgets.isEmpty()) { %>

        <div class="budget-alert budget-safe">
            Great! All your budgets are within limits.
        </div>

    <% } %>

    <!-- Financial Summary -->

    <div class="cards">

        <div class="card">
            <h3>Total Income</h3>
            <div class="amount income">
                <%= formattedIncome %>
            </div>
        </div>

        <div class="card">
            <h3>Total Expenses</h3>
            <div class="amount expense">
                <%= formattedExpense %>
            </div>
        </div>

        <div class="card">
            <h3>Available Balance</h3>
            <div class="amount balance">
                <%= formattedBalance %>
            </div>
        </div>

    </div>

    <!-- Account Information -->

    <div class="card" style="margin-top:30px;">

        <h2>Account Information</h2>

        <div class="info">
            User ID:
            <span class="value"><%= userId %></span>
        </div>

        <div class="info">
            Email:
            <span class="value"><%= safeEmail %></span>
        </div>

        <div class="info">
            Role:
            <span class="value"><%= safeRole %></span>
        </div>

        <div class="info">
            Dashboard Visits:
            <span class="value"><%= dashboardVisitCount %></span>
        </div>

    </div>

    <!-- Recent Transactions -->

    <div class="card" style="margin-top:30px;">

        <h2>Recent Transactions</h2>

        <%
            int count = 0;

            if (transactions.isEmpty()) {
        %>

            <p style="color:#cbd5e1;">No transactions found.</p>

        <%
            } else {
        %>

        <div style="overflow-x:auto;">

            <table style="width:100%; border-collapse:collapse; text-align:left;">

                <thead>
                    <tr style="color:#94a3b8; border-bottom:1px solid #475569;">
                        <th style="padding:12px;">Date</th>
                        <th style="padding:12px;">Type</th>
                        <th style="padding:12px;">Category</th>
                        <th style="padding:12px;">Amount</th>
                    </tr>
                </thead>

                <tbody>

                <%
                    for (Transaction transaction : transactions) {

                        if (count == 5) {
                            break;
                        }

                        String type = transaction.getType();

                        String typeColor =
                            "Income".equalsIgnoreCase(type)
                            ? "#22c55e" : "#f87171";

                        String amount =
                            currency.format(transaction.getAmount());
                %>

                    <tr style="border-bottom:1px solid #334155;">

                        <td style="padding:12px;">
                            <%= transaction.getTransactionDate() %>
                        </td>

                        <td style="padding:12px; color:<%= typeColor %>;">
                            <%= type %>
                        </td>

                        <td style="padding:12px;">
                            <%= transaction.getCategory() %>
                        </td>

                        <td style="padding:12px; font-weight:bold;">
                            <%= amount %>
                        </td>

                    </tr>

                <%
                        count++;
                    }
                %>

                </tbody>
            </table>

        </div>

        <% } %>

        <a href="<%= request.getContextPath() %>/transaction-history"
           style="display:inline-block; margin-top:20px; color:#38bdf8; text-decoration:none;">
            View All Transactions →
        </a>

    </div>

    <!-- Navigation -->

    <div class="links">

        <a href="<%= request.getContextPath() %>/add-transaction.jsp">
            Add Income / Expense
        </a>

        <a href="<%= request.getContextPath() %>/transaction-history">
            Transaction History
        </a>

        <a href="<%= request.getContextPath() %>/budget">
            Budget Management
        </a>

        <a href="<%= request.getContextPath() %>/financial-goals">
            Financial Goals
        </a>

    </div>

</div>

</body>
</html>
