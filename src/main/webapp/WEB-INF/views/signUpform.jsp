<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Registration</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div class="card">
        <h1>User Registration</h1>

        <% if (request.getAttribute("errorMessage") != null) { %>
            <div style="color:red; margin-bottom:10px;">${errorMessage}</div>
        <% } %>

        <form action="${pageContext.request.contextPath}/UserSignup" method="post">
            <label for="username">Username</label>
            <input type="text" id="username" name="username" required>

            <label for="password">Password</label>
            <input type="password" id="password" name="password" required>

            <button type="submit">Register</button>
        </form>

        <p style="margin-top:16px;">Already have an account?
            <a href="${pageContext.request.contextPath}/login">Login here</a>
        </p>
    </div>
</body>
</html>