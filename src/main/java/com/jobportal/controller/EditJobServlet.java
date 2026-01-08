package com.jobportal.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

import com.jobportal.dao.JobDAO;
import com.jobportal.model.Job;

public class EditJobServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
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
        Job job = JobDAO.getJobById(id);

        // 🔐 OWNER CHECK (MOST IMPORTANT)
        if (job == null || !loggedUser.equals(job.getPostedBy())) {
            res.sendRedirect("viewJobs");
            return;
        }

        req.setAttribute("job", job);
        RequestDispatcher rd = req.getRequestDispatcher("editjob.jsp");
        rd.forward(req, res);
    }
}
