package com.jobportal.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import  jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

@WebServlet("/viewJobs")
public class ViewJobsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        List<Job> jobs = JobDAO.getAllJobs();

        // ✅ send jobs to JSP
        req.setAttribute("jobs", jobs);

        // ✅ forward (NOT redirect)
        req.getRequestDispatcher("viewJobs.jsp")
           .forward(req, res);
    }
}
