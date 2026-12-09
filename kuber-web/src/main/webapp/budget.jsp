
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%@ page import="model.Budget" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Budget> budgets =
            (List<Budget>) request.getAttribute("budgets");

    Map<Integer, Double> spendingMap =
            (Map<Integer, Double>) request.getAttribute("spendingMap");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Budget Management - Kuber Manager</title>

    <style>
        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: white;
        }

        .container {
            max-width: 1200px;
            margin: auto;
        }

        h2 {
            text-align: center;
        }

        .form-box {
            background: #1e293b;
            padding: 25px;
            border-radius: 10px;
            margin-top: 25px;
        }

        input, select {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            box-sizing: border-box;
            border: none;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        button {
            padding: 12px;
            margin-top: 10px;
            background: #22c55e;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
        }

        .add-button {
            width: 100%;
            font-size: 16px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 30px;
            background: #1e293b;
        }

        th, td {
            padding: 14px;
            text-align: left;
            border-bottom: 1px solid #475569;
        }

        th {
            background: #334155;
        }

        .empty {
            text-align: center;
            margin-top: 25px;
            color: #cbd5e1;
        }

        .progress-bg {
            width: 150px;
            height: 10px;
            background: #475569;
            border-radius: 10px;
            overflow: hidden;
        }

        .progress-fill {
            height: 100%;
            border-radius: 10px;
        }

        .status {
            font-weight: bold;
        }

        .safe {
            color: #4ade80;
        }

        .warning {
            color: #facc15;
        }

        .danger {
            color: #f87171;
        }

        .action-box {
            min-width: 160px;
        }

        .action-box input,
        .action-box select {
            min-width: 150px;
        }

        .edit-button {
            background: #2563eb;
            width: 100%;
        }

        .delete-button {
            background: #dc2626;
            width: 100%;
        }

        .delete-form {
            margin-top: 8px;
        }

        .back {
            display: inline-block;
            margin-top: 25px;
            color: #93c5fd;
            text-decoration: none;
        }
        .alert-box {
            padding: 15px;
            margin: 20px 0;
            border-radius: 8px;
            font-weight: bold;
        }

        .alert-warning {
            background: #713f12;
            color: #facc15;
            border: 1px solid #eab308;
        }

        .alert-danger {
            background: #7f1d1d;
            color: #fca5a5;
            border: 1px solid #ef4444;
        }

        .alert-success {
            background: #14532d;
            color: #86efac;
            border: 1px solid #22c55e;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Budget Management</h2>
    <%
        int warningCount = 0;
        int exceededCount = 0;

        if (budgets != null && spendingMap != null) {
            for (Budget budget : budgets) {

                double spent = spendingMap.getOrDefault(
                        budget.getId(), 0.0);

                double percentage =
                        (spent / budget.getAmount()) * 100;

                if (percentage >= 100) {
                    exceededCount++;
                } else if (percentage >= 80) {
                    warningCount++;
                }
            }
        }
    %>

    <% if (exceededCount > 0) { %>

        <div class="alert-box alert-danger">
            Budget Alert! You have exceeded
            <%= exceededCount %> budget(s).
            Please control your spending.
        </div>

    <% } else if (warningCount > 0) { %>

        <div class="alert-box alert-warning">
            Warning! You have reached 80% of
            <%= warningCount %> budget(s).
        </div>

    <% } else if (budgets != null && !budgets.isEmpty()) { %>

        <div class="alert-box alert-success">
            Great! All your budgets are within limits.
        </div>

    <% } %>

    <div class="form-box">

        <h3>Create New Budget</h3>

        <form action="add-budget" method="post">

            <label>Category</label>

            <select name="category" required>
                <option value="">Select Category</option>
                <option value="Food">Food</option>
                <option value="Travel">Travel</option>
                <option value="Shopping">Shopping</option>
                <option value="Bills">Bills</option>
                <option value="Education">Education</option>
                <option value="Health">Health</option>
                <option value="Entertainment">Entertainment</option>
                <option value="Other">Other</option>
            </select>

            <label>Budget Amount (₹)</label>

            <input type="number" name="amount"
                   min="0.01" step="0.01"
                   placeholder="Enter budget amount" required>

            <label>Duration</label>

            <select name="duration" required>
                <option value="">Select Duration</option>
                <option value="Weekly">Weekly</option>
                <option value="Monthly">Monthly</option>
                <option value="Yearly">Yearly</option>
            </select>

            <button class="add-button" type="submit">
                Add Budget
            </button>

        </form>

    </div>

    <h3>Your Budgets</h3>

    <% if (budgets == null || budgets.isEmpty()) { %>

        <p class="empty">No budgets created yet.</p>

    <% } else { %>

        <table>

            <thead>
            <tr>
                <th>ID</th>
                <th>Category</th>
                <th>Budget</th>
                <th>Spent</th>
                <th>Remaining</th>
                <th>Progress</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
            </thead>

            <tbody>

            <% for (Budget b : budgets) {

                double spent = spendingMap == null ? 0 :
                        spendingMap.getOrDefault(b.getId(), 0.0);

                double remaining = b.getAmount() - spent;

                double percentage =
                        (spent / b.getAmount()) * 100;

                int progress = (int) Math.min(percentage, 100);

                String status;
                String statusClass;

                if (spent > b.getAmount()) {
                    status = "Budget Exceeded!";
                    statusClass = "danger";
                } else if (percentage >= 80) {
                    status = "80% Reached!";
                    statusClass = "warning";
                } else {
                    status = "Within Budget";
                    statusClass = "safe";
                }

                String progressColor =
                        percentage >= 100 ? "#ef4444" :
                        percentage >= 80 ? "#eab308" : "#22c55e";
            %>

                <tr>

                    <td><%= b.getId() %></td>

                    <td>
                        <%= b.getCategory() %>
                        <br>
                        <small><%= b.getDuration() %></small>
                    </td>

                    <td>
                        ₹<%= String.format("%.2f", b.getAmount()) %>
                    </td>

                    <td>
                        ₹<%= String.format("%.2f", spent) %>
                    </td>

                    <td>
                        ₹<%= String.format("%.2f", remaining) %>
                    </td>

                    <td>
                        <div class="progress-bg">
                            <div class="progress-fill"
                                 style="width:<%= progress %>%; background:<%= progressColor %>;">
                            </div>
                        </div>

                        <small>
                            <%= String.format("%.1f", percentage) %>%
                        </small>
                    </td>

                    <td class="status <%= statusClass %>">
                        <%= status %>
                    </td>

                    <td class="action-box">

                        <!-- EDIT BUDGET FORM -->

                        <form action="edit-budget" method="post">

                            <input type="hidden" name="id"
                                   value="<%= b.getId() %>">

                            <select name="category" required>
                                <option value="Food"
                                    <%= "Food".equals(b.getCategory()) ? "selected" : "" %>>
                                    Food
                                </option>

                                <option value="Travel"
                                    <%= "Travel".equals(b.getCategory()) ? "selected" : "" %>>
                                    Travel
                                </option>

                                <option value="Shopping"
                                    <%= "Shopping".equals(b.getCategory()) ? "selected" : "" %>>
                                    Shopping
                                </option>

                                <option value="Bills"
                                    <%= "Bills".equals(b.getCategory()) ? "selected" : "" %>>
                                    Bills
                                </option>

                                <option value="Education"
                                    <%= "Education".equals(b.getCategory()) ? "selected" : "" %>>
                                    Education
                                </option>

                                <option value="Health"
                                    <%= "Health".equals(b.getCategory()) ? "selected" : "" %>>
                                    Health
                                </option>

                                <option value="Entertainment"
                                    <%= "Entertainment".equals(b.getCategory()) ? "selected" : "" %>>
                                    Entertainment
                                </option>

                                <option value="Other"
                                    <%= "Other".equals(b.getCategory()) ? "selected" : "" %>>
                                    Other
                                </option>
                            </select>

                            <input type="number" name="amount"
                                   value="<%= b.getAmount() %>"
                                   min="0.01" step="0.01" required>

                            <select name="duration" required>
                                <option value="Weekly"
                                    <%= "Weekly".equals(b.getDuration()) ? "selected" : "" %>>
                                    Weekly
                                </option>

                                <option value="Monthly"
                                    <%= "Monthly".equals(b.getDuration()) ? "selected" : "" %>>
                                    Monthly
                                </option>

                                <option value="Yearly"
                                    <%= "Yearly".equals(b.getDuration()) ? "selected" : "" %>>
                                    Yearly
                                </option>
                            </select>

                            <button type="submit" class="edit-button">
                                Update
                            </button>

                        </form>

                        <!-- DELETE BUDGET FORM -->

                        <form action="delete-budget" method="post"
                              class="delete-form"
                              onsubmit="return confirm('Are you sure you want to delete this budget?');">

                            <input type="hidden" name="id"
                                   value="<%= b.getId() %>">

                            <button type="submit" class="delete-button">
                                Delete
                            </button>

                        </form>

                    </td>

                </tr>

            <% } %>

            </tbody>

        </table>

    <% } %>

    <a class="back" href="dashboard.jsp">
        ← Back to Dashboard
    </a>

</div>

</body>
</html>
