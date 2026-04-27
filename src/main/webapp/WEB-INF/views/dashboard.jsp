<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Georgia', serif;
            background: #f4f1ec;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            padding: 40px 20px;
        }
        .header {
            text-align: center;
            margin-bottom: 48px;
        }
        .header h1 {
            font-size: 2.4rem;
            color: #1a1a1a;
            letter-spacing: -1px;
            margin-bottom: 8px;
        }
        .header p {
            color: #666;
            font-size: 1rem;
        }
        .cards {
            display: flex;
            gap: 32px;
            flex-wrap: wrap;
            justify-content: center;
            max-width: 800px;
        }
        .card {
            background: #fff;
            border: 2px solid #1a1a1a;
            border-radius: 4px;
            padding: 40px 36px;
            width: 300px;
            text-align: center;
            text-decoration: none;
            color: #1a1a1a;
            transition: background 0.2s, color 0.2s;
            cursor: pointer;
        }
        .card:hover {
            background: #1a1a1a;
            color: #f4f1ec;
        }
        .card .icon {
            font-size: 3rem;
            margin-bottom: 20px;
            display: block;
        }
        .card h2 {
            font-size: 1.4rem;
            margin-bottom: 10px;
            letter-spacing: -0.5px;
        }
        .card p {
            font-size: 0.9rem;
            opacity: 0.7;
            line-height: 1.5;
        }
        .logout {
            margin-top: 48px;
            font-size: 0.9rem;
            color: #888;
        }
        .logout a {
            color: #1a1a1a;
            text-decoration: underline;
        }
        .welcome-tag {
            background: #1a1a1a;
            color: #f4f1ec;
            font-size: 0.8rem;
            padding: 4px 12px;
            border-radius: 20px;
            display: inline-block;
            margin-bottom: 16px;
            letter-spacing: 1px;
            text-transform: uppercase;
        }
    </style>
</head>
<body>
    <div class="header">
        <span class="welcome-tag">Logged in as ${sessionScope.loggedInUser}</span>
        <h1>What would you like to manage?</h1>
        <p>Choose a section to get started</p>
    </div>

    <div class="cards">
        <a class="card" href="${pageContext.request.contextPath}/register">
            <span class="icon">👤</span>
            <h2>Employees</h2>
            <p>Register, view and manage employee records in the system.</p>
        </a>
        <a class="card" href="${pageContext.request.contextPath}/products">
            <span class="icon">📦</span>
            <h2>Products</h2>
            <p>Add, view and manage product listings with images and pricing.</p>
        </a>
    </div>

    <div class="logout">
        <a href="${pageContext.request.contextPath}/logout">Logout</a>
    </div>
</body>
</html>
