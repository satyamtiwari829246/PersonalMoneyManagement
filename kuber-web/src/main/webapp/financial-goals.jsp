
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.FinancialGoal" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    List<FinancialGoal> goals =
            (List<FinancialGoal>) request.getAttribute("goals");

    NumberFormat currency =
            NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    if (goals == null) {
        goals = new java.util.ArrayList<>();
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Financial Goals - Kuber Manager</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px;
            background: #0f172a;
            color: #f8fafc;
            font-family: Arial, sans-serif;
        }

        .container {
            max-width: 1100px;
            margin: auto;
        }

        h1 {
            color: #22c55e;
        }

        .card {
            background: #1e293b;
            padding: 25px;
            border-radius: 12px;
            margin-top: 25px;
        }

        input {
            width: 100%;
            padding: 12px;
            margin: 10px 0 18px;
            border: 1px solid #475569;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        button {
            padding: 12px 22px;
            border: none;
            border-radius: 6px;
            background: #22c55e;
            color: #052e16;
            font-weight: bold;
            cursor: pointer;
        }

        .goal {
            background: #334155;
            padding: 20px;
            border-radius: 10px;
            margin-top: 18px;
        }

        .progress {
            height: 12px;
            background: #475569;
            border-radius: 10px;
            overflow: hidden;
            margin: 15px 0;
        }

        .progress-bar {
            height: 100%;
            background: #22c55e;
        }

        .back {
            color: #86efac;
            text-decoration: none;
        }

        .message {
            padding: 12px;
            border-radius: 6px;
            margin-top: 15px;
        }

        .success {
            background: #14532d;
            color: #86efac;
        }

        .error {
            background: #7f1d1d;
            color: #fca5a5;
        }
    </style>
</head>

<body>

<div class="container">

    <a class="back"
       href="<%= request.getContextPath() %>/dashboard.jsp">
        ← Back to Dashboard
    </a>

    <h1>Financial Goals</h1>
    <p>Plan your savings and track your financial future.</p>

    <% if ("added".equals(request.getParameter("success"))) { %>
        <div class="message success">
            Financial goal added successfully!
        </div>

    <% } %>
    <% if ("saved".equals(request.getParameter("success"))) { %>
        <div class="message success">
            Savings updated successfully!
        </div>
    <% } %>

    <% if (request.getParameter("error") != null) { %>
        <div class="message error">
            Unable to add goal. Please check your details.
        </div>
    <% } %>
    <% if ("edited".equals(request.getParameter("success"))) { %>
        <div class="message success">
            Financial goal updated successfully!
        </div>
    <% } %>

    <% if ("deleted".equals(request.getParameter("success"))) { %>
        <div class="message success">
            Financial goal deleted successfully!
        </div>
    <% } %>

    <!-- ADD GOAL FORM -->

    <div class="card">

        <h2>Create New Goal</h2>

        <form action="<%= request.getContextPath() %>/add-financial-goal"
              method="post">

            <label>Goal Name</label>
            <input type="text"
                   name="goalName"
                   placeholder="Example: Buy a Laptop"
                   maxlength="100"
                   required>

            <label>Target Amount (₹)</label>
            <input type="number"
                   name="targetAmount"
                   placeholder="Example: 50000"
                   min="0.01"
                   step="0.01"
                   required>

            <label>Target Date (Optional)</label>
            <input type="date" name="targetDate">

            <button type="submit">Add Financial Goal</button>

        </form>

    </div>

    <!-- DISPLAY GOALS -->

    <div class="card">

        <h2>Your Financial Goals</h2>

        <% if (goals.isEmpty()) { %>

            <p>No financial goals yet. Create your first goal!</p>

        <% } else { %>

            <% for (FinancialGoal goal : goals) {

                double target = goal.getTargetAmount();
                double saved = goal.getSavedAmount();

                double percentage = target > 0
                        ? (saved / target) * 100 : 0;

                percentage = Math.max(0, Math.min(percentage, 100));

                double remaining = Math.max(0, target - saved);

                String status = saved >= target
                        ? "Goal Completed!"
                        : "In Progress";
            %>

                <div class="goal">

                    <h3><%= goal.getGoalName() %></h3>

                    <p>
                        Target:
                        <%= currency.format(target) %>
                    </p>

                    <p>
                        Saved:
                        <%= currency.format(saved) %>
                    </p>

                    <p>
                        Remaining:
                        <%= currency.format(remaining) %>
                    </p>

                    <p>
                        Progress:
                        <%= String.format("%.1f", percentage) %>%
                    </p>

                    <div class="progress">
                        <div class="progress-bar"
                             style="width: <%= percentage %>%;">
                        </div>
                    </div>

                    <strong><%= status %></strong>
                    <form action="<%= request.getContextPath() %>/update-savings"
                          method="post">

                        <input type="hidden"
                               name="goalId"
                               value="<%= goal.getId() %>">

                        <label>Update Total Saved Amount (₹)</label>

                        <input type="number"
                               name="savedAmount"
                               value="<%= saved %>"
                               min="0"
                               max="<%= target %>"
                               step="0.01"
                               required>

                        <button type="submit">Update Savings</button>

                    </form>

<!-- EDIT FINANCIAL GOAL -->

<form action="<%= request.getContextPath() %>/edit-financial-goal"
      method="post">

    <input type="hidden"
           name="goalId"
           value="<%= goal.getId() %>">

    <label>Edit Goal Name</label>
    <input type="text"
           name="goalName"
           value="<%= goal.getGoalName() %>"
           maxlength="100"
           required>

    <label>Edit Target Amount (₹)</label>
    <input type="number"
           name="targetAmount"
           value="<%= target %>"
           min="<%= saved %>"
           step="0.01"
           required>

    <label>Edit Target Date</label>
    <input type="date"
           name="targetDate"
           value="<%= goal.getTargetDate() == null ? "" : goal.getTargetDate() %>">

    <button type="submit">Edit Goal</button>

</form>

<br>

<!-- DELETE FINANCIAL GOAL -->

<form action="<%= request.getContextPath() %>/delete-financial-goal"
      method="post"
      onsubmit="return confirm('Are you sure you want to delete this goal?');">

    <input type="hidden"
           name="goalId"
           value="<%= goal.getId() %>">

    <button type="submit"
            style="background:#ef4444;color:white;">
        Delete Goal
    </button>

</form>


                    <% if (goal.getTargetDate() != null) { %>
                        <p>
                            Target Date: <%= goal.getTargetDate() %>
                        </p>
                    <% } %>

                </div>

            <% } %>

        <% } %>

    </div>

</div>

</body>
</html>
