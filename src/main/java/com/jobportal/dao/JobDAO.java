package com.jobportal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.jobportal.model.Job;

public class JobDAO {

    // Insert Job
    public static void addJob(Job job) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
            	    "INSERT INTO jobs(title, company, location, description, last_date, contact_email, contact_phone, posted_by) " +
            	    "VALUES (?,?,?,?,?,?,?,?)"
            	);

            	ps.setString(1, job.getTitle());
            	ps.setString(2, job.getCompany());
            	ps.setString(3, job.getLocation());
            	ps.setString(4, job.getDescription());
            	ps.setString(5, job.getLastDate());
            	ps.setString(6, job.getContactEmail());
            	ps.setString(7, job.getContactPhone());
            	ps.setString(8, job.getPostedBy());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Fetch All Jobs
    public static List<Job> getAllJobs() {
        List<Job> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM jobs");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setLocation(rs.getString("location"));
                job.setDescription(rs.getString("description"));
                job.setLastDate(rs.getString("last_date"));
                job.setContactEmail(rs.getString("contact_email"));
                job.setContactPhone(rs.getString("contact_phone"));
                job.setPostedBy(rs.getString("posted_by"));

                list.add(job);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
 // Fetch job by ID (for edit)
    public static Job getJobById(int id) {
        Job job = null;

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement("SELECT * FROM jobs WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setLocation(rs.getString("location"));
                job.setDescription(rs.getString("description"));
                job.setLastDate(rs.getString("last_date"));
                job.setContactEmail(rs.getString("contact_email"));
                job.setContactPhone(rs.getString("contact_phone"));
                job.setPostedBy(rs.getString("posted_by"));

            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return job;
    }
 // Update job
    public static void updateJob(Job job) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "UPDATE jobs SET title=?, company=?, location=?, description=?, " +
                "last_date=?, contact_email=?, contact_phone=? WHERE id=?"
            );

            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getLocation());
            ps.setString(4, job.getDescription());
            ps.setString(5, job.getLastDate());
            ps.setString(6, job.getContactEmail());
            ps.setString(7, job.getContactPhone());
            ps.setInt(8, job.getId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
