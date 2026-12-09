
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Transaction - Kuber Manager</title>
    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: white;
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .container {
            background: #1e293b;
            padding: 30px;
            width: 380px;
            border-radius: 12px;
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-top: 15px;
            margin-bottom: 7px;
        }

        input, select, textarea {
            width: 100%;
            padding: 10px;
            box-sizing: border-box;
            border: 1px solid #475569;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        textarea {
            resize: vertical;
        }

        button {
            width: 100%;
            margin-top: 22px;
            padding: 12px;
            background: #22c55e;
            border: none;
            border-radius: 6px;
            color: white;
            font-size: 16px;
            cursor: pointer;
        }

        .message {
            text-align: center;
            margin-top: 12px;
        }

        .success { color: #4ade80; }
        .error { color: #f87171; }

        .back {
            display: block;
            text-align: center;
            margin-top: 18px;
            color: #93c5fd;
            text-decoration: none;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Add Transaction</h2>

    <form action="add-transaction" method="post">

        <label>Transaction Type</label>
        <select name="type" required>
            <option value="">Select Type</option>
            <option value="Income">Income</option>
            <option value="Expense">Expense</option>
        </select>

        <label>Amount (₹)</label>
        <input type="number" name="amount"
               min="0.01" step="0.01" required>

        <label>Category</label>
        <input type="text" name="category"
               maxlength="50" placeholder="e.g. Salary, Food" required>

        <label>Description</label>
        <textarea name="description" rows="3"
                  maxlength="255" placeholder="Optional details"></textarea>

        <label>Transaction Date</label>
        <input type="date" name="transactionDate" required>

        <button type="submit">Save Transaction</button>
    </form>

    <%
        String success = request.getParameter("success");
        String error = request.getParameter("error");

        if ("true".equals(success)) {
    %>
        <p class="message success">Transaction added successfully!</p>
    <%
        } else if (error != null) {
    %>
        <p class="message error">
            <%= "invalid".equals(error) ? "Please enter valid transaction details." :
                "Transaction could not be saved. Please try again." %>
        </p>
    <%
        }
    %>

    <a class="back"
       href="${pageContext.request.contextPath}/dashboard">
       Back to Dashboard
    </a>
</div>

</body>
</html>
