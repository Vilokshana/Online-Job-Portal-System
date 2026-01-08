<%
    String user = (String) session.getAttribute("userEmail");
    String role = (String) session.getAttribute("role");

    if (user == null || !"employer".equals(role)) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Post Job</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="page-box">
    <h2>Post a Job</h2>

    <form action="postJob" method="post" class="post-job-form">

        <div class="form-group">
            <label>Job Title</label>
            <input type="text" name="title" required>
        </div>

        <div class="form-group">
            <label>Company Name</label>
            <input type="text" name="company" required>
        </div>

        <div class="form-group">
            <label>Location</label>
            <input type="text" name="location" required>
        </div>

        <div class="form-group">
            <label>Job Description</label>
            <textarea name="description" required></textarea>
        </div>

        <!-- ✅ NEW FIELDS -->
        <div class="form-group">
            <label>Last Date to Apply</label>
            <input type="date" name="lastDate" required>
        </div>

        <div class="form-group">
            <label>Contact Email</label>
            <input type="email" name="contactEmail" required>
        </div>

        <div class="form-group">
            <label>Contact Phone</label>
            <input type="text" name="contactPhone" pattern="[0-9]{10}" required>
        </div>

        <button type="submit" class="btn">Post Job</button>
    </form>

    <br>
    <a href="home.jsp">Back to Home</a>
</div>

</body>
</html>
