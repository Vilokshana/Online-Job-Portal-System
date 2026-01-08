package com.jobportal.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

public class PostJobServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // ✅ SAFE session check
        HttpSession session = req.getSession(false);
        if (session == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        String role = (String) session.getAttribute("role");
        String postedBy = (String) session.getAttribute("userEmail");

        // ✅ Allow only employer to post job
        if (role == null || !"employer".equals(role) || postedBy == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        Job job = new Job();
        job.setTitle(req.getParameter("title"));
        job.setCompany(req.getParameter("company"));
        job.setLocation(req.getParameter("location"));
        job.setDescription(req.getParameter("description"));
        job.setLastDate(req.getParameter("lastDate"));
        job.setContactEmail(req.getParameter("contactEmail"));
        job.setContactPhone(req.getParameter("contactPhone"));

        // ✅ SET OWNER
        job.setPostedBy(postedBy);

        JobDAO.addJob(job);

        res.sendRedirect("viewJobs");
    }
}
