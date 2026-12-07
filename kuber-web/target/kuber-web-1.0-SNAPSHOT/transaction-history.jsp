
<%@ page import="java.util.List" %>
<%@ page import="model.Transaction" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    List<Transaction> transactions =
        (List<Transaction>) request.getAttribute("transactions");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Transaction History - Kuber Manager</title>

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

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 25px;
            background: #1e293b;
        }

        th, td {
            padding: 13px;
            text-align: left;
            border-bottom: 1px solid #475569;
        }

        th {
            background: #334155;
        }

        .income {
            color: #4ade80;
        }

        .expense {
            color: #f87171;
        }

        .back {
            display: inline-block;
            margin-top: 25px;
            color: #93c5fd;
            text-decoration: none;
        }

        .empty {
            text-align: center;
            margin-top: 35px;
            color: #cbd5e1;
        }

        .action-btn {
            display: inline-block;
            padding: 7px 12px;
            border-radius: 5px;
            color: white;
            text-decoration: none;
            border: none;
            cursor: pointer;
            font-size: 13px;
        }

        .edit-btn {
            background: #2563eb;
        }

        .delete-btn {
            background: #dc2626;
        }

        .action-form {
            display: inline;
        }
    </style>
</head>

<body>
<div class="container">

    <h2>Transaction History</h2>

    <% if (transactions == null || transactions.isEmpty()) { %>

        <p class="empty">No transactions found.</p>

    <% } else { %>

        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Amount</th>
                <th>Category</th>
                <th>Description</th>
                <th>Date</th>
                <th>Actions</th>
            </tr>
            </thead>

            <tbody>
            <% for (Transaction t : transactions) { %>

                <tr>
                    <td><%= t.getId() %></td>

                    <td class="<%= "Income".equals(t.getType())
                            ? "income" : "expense" %>">
                        <%= t.getType() %>
                    </td>

                    <td>₹<%= t.getAmount() %></td>
                    <td><%= t.getCategory() %></td>
                    <td><%= t.getDescription() == null
                            ? "-" : t.getDescription() %></td>
                    <td><%= t.getTransactionDate() %></td>

                    <td>
                        <a class="action-btn edit-btn"
                           href="edit-transaction?id=<%= t.getId() %>">
                            Edit
                        </a>

                        <form class="action-form"
                              action="delete-transaction"
                              method="post"
                              onsubmit="return confirm('Are you sure you want to delete this transaction?');">

                            <input type="hidden" name="id"
                                   value="<%= t.getId() %>">

                            <button type="submit"
                                    class="action-btn delete-btn">
                                Delete
                            </button>
                        </form>
                    </td>
                </tr>

            <% } %>
            </tbody>
        </table>

    <% } %>

    <a class="back" href="dashboard.jsp">← Back to Dashboard</a>

</div>
</body>
</html>
