package com.jobportal.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

public class PostJobServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        Job job = new Job();
        job.setTitle(req.getParameter("title"));
        job.setCompany(req.getParameter("company"));
        job.setLocation(req.getParameter("location"));
        job.setDescription(req.getParameter("description"));

        JobDAO.addJob(job);

        // ✅ redirect to SERVLET, not JSP
        res.sendRedirect("viewJobs");
    }
}
