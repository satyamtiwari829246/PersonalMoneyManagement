
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Kuber Manager - Admin Registration</title>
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
            width: 360px;
            padding: 30px;
            background: #1e293b;
            border-radius: 12px;
        }

        h2 {
            text-align: center;
            margin-bottom: 25px;
        }

        input {
            width: 100%;
            box-sizing: border-box;
            padding: 12px;
            margin: 9px 0;
            border: none;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            border: none;
            border-radius: 6px;
            background: #22c55e;
            color: white;
            font-weight: bold;
            cursor: pointer;
        }

        .message {
            text-align: center;
            margin: 12px 0;
            color: #facc15;
        }

        a {
            color: #38bdf8;
            text-decoration: none;
        }

        p {
            text-align: center;
            margin-top: 18px;
        }
    </style>
</head>
<body>

<div class="container">
    <h2>Admin Registration</h2>

    <% if (request.getAttribute("message") != null) { %>
        <div class="message">
            <%= request.getAttribute("message") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/admin-register" method="post">

        <input type="text" name="name"
               placeholder="Full Name" required>

        <input type="email" name="email"
               placeholder="Email Address" required>

        <input type="password" name="password"
               placeholder="Password (8-72 characters)"
               minlength="8" maxlength="72" required>

        <input type="password" name="confirmPassword"
               placeholder="Confirm Password"
               minlength="8" maxlength="72" required>

        <input type="password" name="verificationCode"
               placeholder="Admin Verification Code" required>

        <button type="submit">Register as Admin</button>
    </form>

    <p>
        Already registered?
        <a href="${pageContext.request.contextPath}/login.jsp">Login</a>
    </p>

    <p>
        <a href="${pageContext.request.contextPath}/register.jsp">
            Normal User Registration
        </a>
    </p>
</div>

</body>
</html>
