<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<%!
    private String escapeHtml(Object value) {
        if (value == null) return "";

        return value.toString()
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
%>

<%
    if (session.getAttribute("userId") == null ||
            !"Admin".equalsIgnoreCase(
                    String.valueOf(session.getAttribute("role")))) {

        response.sendRedirect(
                request.getContextPath() + "/login.jsp"
        );
        return;
    }

    List<Map<String, Object>> users =
            (List<Map<String, Object>>) request.getAttribute("users");

    String csrfToken =
            (String) session.getAttribute("adminCsrfToken");

    Object adminMessage = request.getAttribute("adminMessage");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Kuber Manager - Admin Dashboard</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            padding: 30px;
            font-family: Arial, sans-serif;
            background: #0f172a;
            color: white;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            flex-wrap: wrap;
            gap: 15px;
        }

        h1 {
            color: #22c55e;
        }

        .card {
            background: #1e293b;
            padding: 25px;
            margin-top: 25px;
            border-radius: 12px;
            overflow-x: auto;
        }

        .message {
            background: #14532d;
            color: #bbf7d0;
            padding: 12px;
            border-radius: 7px;
            margin-top: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
            min-width: 850px;
        }

        th, td {
            padding: 13px;
            text-align: left;
            border-bottom: 1px solid #475569;
        }

        th {
            color: #22c55e;
        }

        .role {
            color: #22c55e;
            font-weight: bold;
        }

        .status {
            font-weight: bold;
        }

        .ACTIVE {
            color: #4ade80;
        }

        .RESTRICTED {
            color: #facc15;
        }

        .BLOCKED {
            color: #f87171;
        }

        .actions {
            display: flex;
            flex-wrap: wrap;
            gap: 7px;
        }

        button {
            border: none;
            padding: 8px 11px;
            border-radius: 5px;
            cursor: pointer;
            color: white;
            font-weight: bold;
        }

        .activate {
            background: #16a34a;
        }

        .restrict {
            background: #ca8a04;
        }

        .block {
            background: #dc2626;
        }

        .unblock {
            background: #2563eb;
        }

        .logout {
            background: #dc2626;
            color: white;
            padding: 11px 16px;
            border-radius: 6px;
            text-decoration: none;
        }

        .admin-label {
            color: #22c55e;
            font-weight: bold;
        }

        form {
            margin: 0;
        }
    </style>
</head>

<body>

<div class="header">

    <div>
        <h1>Kuber Manager - Admin Panel</h1>

        <p>
            Welcome,
            <%= escapeHtml(session.getAttribute("email")) %>
        </p>
    </div>

    <a class="logout"
       href="${pageContext.request.contextPath}/logout">
        Logout
    </a>

</div>

<div class="card">

    <h2>Admin Dashboard</h2>

    <p>
        Account Role:
        <span class="admin-label">ADMIN</span>
    </p>

    <% if (adminMessage != null) { %>

        <div class="message">
            <%= escapeHtml(adminMessage) %>
        </div>

    <% } %>

    <h3>Registered Users</h3>

    <table>

        <thead>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Status</th>
            <th>Actions</th>
        </tr>
        </thead>

        <tbody>

        <% if (users != null && !users.isEmpty()) {

            for (Map<String, Object> user : users) {

                String role =
                        String.valueOf(user.get("role"));

                String status =
                        String.valueOf(user.get("status"));

                int id =
                        ((Number) user.get("id")).intValue();
        %>

            <tr>

                <td><%= id %></td>

                <td>
                    <%= escapeHtml(user.get("name")) %>
                </td>

                <td>
                    <%= escapeHtml(user.get("email")) %>
                </td>

                <td>
                    <%= escapeHtml(role) %>
                </td>

                <td>
                    <span class="status <%= escapeHtml(status) %>">
                        <%= escapeHtml(status) %>
                    </span>
                </td>

                <td>

                    <% if ("User".equalsIgnoreCase(role)) { %>

                        <div class="actions">

                            <% if ("ACTIVE".equalsIgnoreCase(status)) { %>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="RESTRICTED">

                                    <button class="restrict" type="submit">
                                        Restrict
                                    </button>

                                </form>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="BLOCKED">

                                    <button class="block" type="submit">
                                        Block
                                    </button>

                                </form>

                            <% } else if ("RESTRICTED".equalsIgnoreCase(status)) { %>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="ACTIVE">

                                    <button class="activate" type="submit">
                                        Activate
                                    </button>

                                </form>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="BLOCKED">

                                    <button class="block" type="submit">
                                        Block
                                    </button>

                                </form>

                            <% } else if ("BLOCKED".equalsIgnoreCase(status)) { %>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="ACTIVE">

                                    <button class="unblock" type="submit">
                                        Unblock
                                    </button>

                                </form>

                                <form method="post"
                                      action="${pageContext.request.contextPath}/admin-dashboard">

                                    <input type="hidden"
                                           name="csrfToken"
                                           value="<%= escapeHtml(csrfToken) %>">

                                    <input type="hidden"
                                           name="userId"
                                           value="<%= id %>">

                                    <input type="hidden"
                                           name="status"
                                           value="RESTRICTED">

                                    <button class="restrict" type="submit">
                                        Restrict
                                    </button>

                                </form>

                            <% } else { %>

                                <span>Unknown status</span>

                            <% } %>

                        </div>

                    <% } else { %>

                        <span class="admin-label">
                            Admin Account
                        </span>

                    <% } %>

                </td>

            </tr>

        <%  }

           } else { %>

            <tr>
                <td colspan="6">No users found.</td>
            </tr>

        <% } %>

        </tbody>

    </table>

</div>

</body>
</html>