<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Login</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="card">
        <h1>User Login</h1>

        <% if (request.getAttribute("error") != null) { %>
            <div style="color:green; margin-bottom:10px;">${error}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Login</button>
        </form>

        <p style="margin-top:16px;">Don't have an account?
            <a href="${pageContext.request.contextPath}/signup">Register here</a>
        </p>
    </div>
</body>
</html>