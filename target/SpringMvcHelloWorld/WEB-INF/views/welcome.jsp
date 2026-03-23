<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Welcome to Beauty Company</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <div>
        <h1>Welcome, ${user.username}!</h1>
        <p>Your login was successful.</p>
     </div>

     <div>
        <a class="back-link" href="${pageContext.request.contextPath}/home">Go to Home Page</a>
     </div>

     <!-- <div>
        <a class="back-link" href="${pageContext.request.contextPath}/signup">Register Another User</a>
     </div> -->
    </div>

    <!-- <div class="card">
        <h1>Registration Summary</h1>
        <table>
            <tr>
                <th>Name</th>
                <td>${employee.name}</td>
            </tr>
            <tr>
                <th>Email</th>
                <td>${employee.email}</td>
            </tr>
            <tr>
                <th>Contact Number</th>
                <td>${employee.contactNumber}</td>
            </tr>
            <tr>
                <th>Position</th>
                <td>${employee.position}</td>
            </tr>
        </table> -->
        <!-- <a class="back-link" href="${pageContext.request.contextPath}/home">Done</a> -->
    <!-- </div> -->
</body>
</html>
