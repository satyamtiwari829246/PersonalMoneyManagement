
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Kuber Manager - Login</title>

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
            width: 350px;
            padding: 30px;
            background: #1e293b;
            border-radius: 12px;
        }

        h2 {
            text-align: center;
            color: #22c55e;
        }

        input {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            box-sizing: border-box;
            border: 1px solid #475569;
            border-radius: 6px;
            background: #334155;
            color: white;
        }

        button {
            width: 100%;
            padding: 12px;
            margin-top: 15px;
            background: #22c55e;
            color: #0f172a;
            border: none;
            border-radius: 6px;
            font-weight: bold;
            cursor: pointer;
        }

        a {
            color: #22c55e;
            text-decoration: none;
        }

        p {
            text-align: center;
        }

        .message {
            color: #facc15;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Kuber Manager</h2>
    <p>Login to your account</p>

    <% if (request.getAttribute("message") != null) { %>
        <p class="message">
            <%= request.getAttribute("message") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <input type="email"
               name="email"
               placeholder="Email Address"
               required>

        <input type="password"
               name="password"
               placeholder="Password"
               required>

        <button type="submit">Login</button>

    </form>

    <p>
        Don't have an account?
        <a href="${pageContext.request.contextPath}/register.jsp">
            Register
        </a>
    </p>

    <p>
        <a href="${pageContext.request.contextPath}/admin-register">
            Admin Registration
        </a>
    </p>

</div>

</body>
</html>
