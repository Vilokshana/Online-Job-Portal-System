package com.jobportal.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

public class UpdateJobServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        String loggedUser = (String) session.getAttribute("userEmail");

        if (!"employer".equals(role)) {
            res.sendRedirect("login.jsp");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        Job existingJob = JobDAO.getJobById(id);

        // 🔐 OWNER CHECK (DO NOT REMOVE)
        if (existingJob == null || !loggedUser.equals(existingJob.getPostedBy())) {
            res.sendRedirect("viewJobs");
            return;
        }

        Job job = new Job();
        job.setId(id);
        job.setTitle(req.getParameter("title"));
        job.setCompany(req.getParameter("company"));
        job.setLocation(req.getParameter("location"));
        job.setDescription(req.getParameter("description"));
        job.setLastDate(req.getParameter("lastDate"));
        job.setContactEmail(req.getParameter("contactEmail"));
        job.setContactPhone(req.getParameter("contactPhone"));

        JobDAO.updateJob(job);
        res.sendRedirect("viewJobs");
    }
}
