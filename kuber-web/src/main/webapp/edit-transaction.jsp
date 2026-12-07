
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="model.Transaction" %>

<%
    Transaction transaction =
            (Transaction) request.getAttribute("transaction");

    if (transaction == null) {
        response.sendRedirect("transaction-history");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Transaction - Kuber Manager</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: white;
            margin: 0;
            padding: 30px;
        }

        .container {
            max-width: 500px;
            margin: 40px auto;
            background: #1e293b;
            padding: 30px;
            border-radius: 12px;
        }

        h2 {
            text-align: center;
        }

        label {
            display: block;
            margin-top: 15px;
        }

        input, select, textarea {
            width: 100%;
            padding: 11px;
            margin-top: 7px;
            box-sizing: border-box;
            border: none;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        button {
            width: 100%;
            margin-top: 22px;
            padding: 12px;
            background: #22c55e;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 16px;
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 18px;
            color: #93c5fd;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Edit Transaction</h2>

    <form action="edit-transaction" method="post">

        <input type="hidden" name="id"
               value="<%= transaction.getId() %>">

        <label>Transaction Type</label>
        <select name="type" required>
            <option value="Income"
                <%= "Income".equals(transaction.getType()) ? "selected" : "" %>>
                Income
            </option>

            <option value="Expense"
                <%= "Expense".equals(transaction.getType()) ? "selected" : "" %>>
                Expense
            </option>
        </select>

        <label>Amount</label>
        <input type="number" name="amount"
               step="0.01" min="0.01"
               value="<%= transaction.getAmount() %>" required>

        <label>Category</label>
        <input type="text" name="category"
               value="<%= transaction.getCategory() %>" required>

        <label>Description</label>
        <textarea name="description" rows="3"><%= transaction.getDescription() == null ? "" : transaction.getDescription() %></textarea>

        <label>Transaction Date</label>
        <input type="date" name="transactionDate"
               value="<%= transaction.getTransactionDate() %>" required>

        <button type="submit">Update Transaction</button>

    </form>

    <a class="back" href="transaction-history">
        Back to Transaction History
    </a>

</div>

</body>
</html>
