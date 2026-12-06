
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");

    // Prevent access without login
    if (userId == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }

    String email = (String) session.getAttribute("email");
    String role = (String) session.getAttribute("role");

    // Escape values before displaying them
    String safeEmail = email == null ? "" :
        email.replace("&", "&amp;")
             .replace("<", "&lt;")
             .replace(">", "&gt;")
             .replace("\"", "&quot;");

    String safeRole = role == null ? "" :
        role.replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;");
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

        .container {
            max-width: 900px;
            margin: 60px auto;
            padding: 30px;
        }

        .card {
            background: #1e293b;
            padding: 30px;
            border-radius: 12px;
            margin-top: 25px;
        }

        .info {
            margin: 18px 0;
            color: #cbd5e1;
        }

        .value {
            color: #22c55e;
            font-weight: bold;
        }
    </style>
</head>

<body>

<div class="navbar">
    Kuber Manager
    <a href="<%= request.getContextPath() %>/logout"
       style="float:right; color:#22c55e; text-decoration:none; font-size:16px;">
        Logout
    </a>
</div>

<div class="container">
    <h1>Welcome to Kuber Manager!</h1>
    <p>Your personal money management dashboard.</p>

    <div class="card">
        <h2>Account Information</h2>

        <div class="info">
            User ID: <span class="value"><%= userId %></span>
        </div>

        <div class="info">
            Email: <span class="value"><%= safeEmail %></span>
        </div>

        <div class="info">
            Role: <span class="value"><%= safeRole %></span>
        </div>
    </div>
</div>

</body>
</html>
