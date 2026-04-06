<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Welcome</title>
</head>
<body>
    <h1>Welcome, ${user.username}!</h1>
    <p>Your registration was successful.</p>

    <table border="1" cellpadding="8">
        <tr>
            <td><b>ID</b></td>
            <td>${user.id}</td>
        </tr>
        <tr>
            <td><b>Username</b></td>
            <td>${user.username}</td>
        </tr>
        <tr>
            <td><b>Password</b></td>
            <td>${user.password}</td>
        </tr>
    </table>

    <br>
    <a href="${pageContext.request.contextPath}/signup">Register Another</a>
    &nbsp;|&nbsp;
    <a href="${pageContext.request.contextPath}/home">Go to Home</a>
</body>
</html>