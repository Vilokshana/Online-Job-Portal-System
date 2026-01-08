<%@ page import="java.util.List" %>
<%@ page import="com.jobportal.model.Job" %>

<%
    String role = (String) session.getAttribute("role");
    String loggedUser = (String) session.getAttribute("userEmail");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Available Jobs</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="jobs-container">
    <h2>Available Jobs</h2>

    <table class="jobs-table">
        <thead>
            <tr>
                <th>Title</th>
                <th>Company</th>
                <th>Location</th>
                <th>Description</th>
                <th>Last Date</th>
                <th>Contact Email</th>
                <th>Contact Phone</th>

                <% if ("employer".equals(role)) { %>
                    <th>Action</th>
                <% } %>
            </tr>
        </thead>

        <tbody>
        <%
            List<Job> jobs = (List<Job>) request.getAttribute("jobs");

            if (jobs != null && !jobs.isEmpty()) {
                for (Job job : jobs) {
        %>
            <tr>
                <td><%= job.getTitle() %></td>
                <td><%= job.getCompany() %></td>
                <td><%= job.getLocation() %></td>
                <td><%= job.getDescription() %></td>
                <td><%= job.getLastDate() %></td>
                <td><%= job.getContactEmail() %></td>
                <td><%= job.getContactPhone() %></td>

                <%-- ✅ EDIT ONLY IF JOB OWNER --%>
                <% if ("employer".equals(role) && loggedUser.equals(job.getPostedBy())) { %>
                    <td>
                        <a href="editJob?id=<%= job.getId() %>">Edit</a>
                    </td>
                <% } %>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="8" style="text-align:center;">
                    No jobs available
                </td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>

    <br>
    <a href="home.jsp">Back</a>
</div>

</body>
</html>
