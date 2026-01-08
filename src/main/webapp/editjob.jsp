<%@ page import="com.jobportal.model.Job" %>

<%
    Job job = (Job) request.getAttribute("job");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Job</title>
    <link rel="stylesheet" href="css/style.css">

    <style>
        .edit-container {
            max-width: 700px;
            margin: 40px auto;
            background: #fff;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }

        .edit-container h2 {
            text-align: center;
            margin-bottom: 25px;
        }

        .form-grid {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }

        .form-group {
            display: flex;
            flex-direction: column;
        }

        .form-group.full {
            grid-column: span 2;
        }

        label {
            font-weight: 600;
            margin-bottom: 5px;
        }

        input, textarea {
            padding: 8px;
            border-radius: 5px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        textarea {
            resize: vertical;
            min-height: 80px;
        }

        .btn {
            margin-top: 25px;
            width: 100%;
            padding: 10px;
            background-color: #0d6efd;
            color: #fff;
            border: none;
            border-radius: 6px;
            font-size: 16px;
            cursor: pointer;
        }

        .btn:hover {
            background-color: #084298;
        }

        .back-btn {
            margin-top: 15px;
            text-align: center;
        }

        .back-btn a {
            display: inline-block;
            padding: 10px 30px;
            background: #0d6efd;
            color: #fff;
            border-radius: 6px;
            text-decoration: none;
        }
    </style>
</head>
<body>

<div class="edit-container">
    <h2>Edit Job</h2>

    <form action="updateJob" method="post">
        <input type="hidden" name="id" value="<%= job.getId() %>">

        <div class="form-grid">

            <div class="form-group">
                <label>Job Title</label>
                <input type="text" name="title" value="<%= job.getTitle() %>" required>
            </div>

            <div class="form-group">
                <label>Company</label>
                <input type="text" name="company" value="<%= job.getCompany() %>" required>
            </div>

            <div class="form-group">
                <label>Location</label>
                <input type="text" name="location" value="<%= job.getLocation() %>" required>
            </div>

            <div class="form-group">
                <label>Last Date</label>
                <input type="date" name="lastDate" value="<%= job.getLastDate() %>">
            </div>

            <div class="form-group full">
                <label>Description</label>
                <textarea name="description" required><%= job.getDescription() %></textarea>
            </div>

            <div  class="form-group">
                <label>Contact Email</label>
                <input type="email" name="contactEmail" value="<%= job.getContactEmail() %>">
            </div>

            <div class="form-group">
                <label>Contact Phone</label>
                <input type="text" name="contactPhone" value="<%= job.getContactPhone() %>">
            </div>

        </div>

        <button type="submit" class="btn">Update Job</button>
    </form>

    <div class="back-btn">
        <a href="viewJobs">Back</a>
    </div>
</div>

</body>
</html>
