
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Kuber Manager - Create Account</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            background: #0f172a;
            color: #f8fafc;
        }

        .container {
            width: 400px;
            padding: 35px;
            background: #1e293b;
            border-radius: 15px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.3);
        }

        h1 {
            text-align: center;
            margin-bottom: 10px;
        }

        .subtitle {
            text-align: center;
            color: #94a3b8;
            margin-bottom: 25px;
        }

        label {
            display: block;
            margin-bottom: 7px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            margin-bottom: 18px;
            border: 1px solid #475569;
            border-radius: 7px;
            background: #334155;
            color: white;
            outline: none;
        }

        input:focus {
            border-color: #22c55e;
        }

        button {
            width: 100%;
            padding: 13px;
            border: none;
            border-radius: 7px;
            background: #22c55e;
            color: white;
            font-size: 16px;
            font-weight: bold;
            cursor: pointer;
        }

        button:hover {
            background: #16a34a;
        }

        .login-link {
            text-align: center;
            margin-top: 20px;
            color: #94a3b8;
        }

        a {
            color: #22c55e;
            text-decoration: none;
            font-weight: bold;
        }
        .message {
            padding: 12px;
            margin-bottom: 18px;
            border-radius: 7px;
            background: #334155;
            color: #22c55e;
            text-align: center;
            font-size: 14px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Create Account</h1>

    <p class="subtitle">
        Start managing your money today
    </p>
    <%
        String message = (String) request.getAttribute("message");

        if (message != null) {
    %>
        <div class="message">
            <%= message %>
        </div>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/register"
          method="post">

        <label>Full Name</label>
        <input type="text"
               name="name"
               placeholder="Enter your full name"
               maxlength="100"
               required>

        <label>Email Address</label>
        <input type="email"
               name="email"
               placeholder="Enter your email"
               maxlength="100"
               required>

        <label>Password</label>
        <input type="password"
               name="password"
               placeholder="Create a password"
               required>

        <label>Confirm Password</label>
        <input type="password"
               name="confirmPassword"
               placeholder="Confirm your password"
               required>

        <button type="submit">Create Account</button>

    </form>

    <div class="login-link">
        Already have an account?
        <a href="login.jsp">Login</a>
    </div>
 <p>
     Want to register as Admin?
     <a href="${pageContext.request.contextPath}/admin-register">
         Admin Registration
     </a>
 </p>
</div>

</body>
</html>
