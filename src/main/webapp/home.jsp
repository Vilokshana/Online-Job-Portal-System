<%
    String user = (String) session.getAttribute("userEmail");
    String role = (String) session.getAttribute("role");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE  html>
<html>
<head>
    <title>Home</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="page-box">
    <h2>Welcome, <%= user %></h2>

    <% if ("employer".equals(role)) { %>
        <a href="postJob.jsp">Post Job</a>
    <% } %>

    <a href="viewJobs">View Jobs</a>

    <a href="logout">Logout</a>
</div>

</body>
</html>
