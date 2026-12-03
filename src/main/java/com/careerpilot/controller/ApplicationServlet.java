package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.careerpilot.util.DBConnection;

@WebServlet("/ApplicationServlet")
public class ApplicationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // =====================================================
    // GET
    // =====================================================

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // -------------------------------------------------
        // CHECK LOGIN
        // -------------------------------------------------

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("register_id") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }

        int registerId =
            (Integer) session.getAttribute("register_id");


        // -------------------------------------------------
        // CHECK EDIT REQUEST
        // -------------------------------------------------

        String action =
            request.getParameter("action");

        if ("edit".equals(action)) {

            String idParameter =
                request.getParameter("id");

            if (idParameter == null ||
                idParameter.trim().isEmpty()) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/ApplicationServlet"
                );

                return;
            }

            try {

                int applicationId =
                    Integer.parseInt(idParameter);

                Application application =
                    getApplication(
                        registerId,
                        applicationId
                    );

                if (application == null) {

                    request.setAttribute(
                        "error",
                        "Application not found."
                    );

                } else {

                    request.setAttribute(
                        "editApplication",
                        application
                    );
                }

            } catch (NumberFormatException e) {

                request.setAttribute(
                    "error",
                    "Invalid application ID."
                );

            } catch (Exception e) {

                e.printStackTrace();

                request.setAttribute(
                    "error",
                    "Unable to load application."
                );
            }
        }


        // -------------------------------------------------
        // LOAD APPLICATIONS
        // -------------------------------------------------

        try {

            loadApplications(
                request,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to load applications."
            );
        }


        // -------------------------------------------------
        // OPEN JSP
        // -------------------------------------------------

        request.getRequestDispatcher(
            "/applications.jsp"
        ).forward(request, response);
    }


    // =====================================================
    // POST
    // ADD / UPDATE / DELETE
    // =====================================================

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // -------------------------------------------------
        // CHECK LOGIN
        // -------------------------------------------------

        HttpSession session =
            request.getSession(false);

        if (session == null ||
            session.getAttribute("register_id") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }

        int registerId =
            (Integer) session.getAttribute("register_id");


        // -------------------------------------------------
        // GET ACTION
        // -------------------------------------------------

        String action =
            request.getParameter("action");


        // =================================================
        // DELETE
        // =================================================

        if ("delete".equals(action)) {

            deleteApplication(
                request,
                response,
                registerId
            );

            return;
        }


        // =================================================
        // FORM DATA
        // =================================================

        String applicationId =
            request.getParameter("application_id");

        String companyName =
            request.getParameter("company_name");

        String jobRole =
            request.getParameter("job_role");

        String applicationDate =
            request.getParameter("application_date");

        String status =
            request.getParameter("status");

        String jobLink =
            request.getParameter("job_link");

        String notes =
            request.getParameter("notes");


        // =================================================
        // VALIDATION
        // =================================================

        if (companyName == null ||
            companyName.trim().isEmpty() ||

            jobRole == null ||
            jobRole.trim().isEmpty() ||

            applicationDate == null ||
            applicationDate.trim().isEmpty()) {

            request.setAttribute(
                "error",
                "Please fill in all required fields."
            );

            forwardWithApplications(
                request,
                response,
                registerId
            );

            return;
        }


        // =================================================
        // DEFAULT STATUS
        // =================================================

        if (status == null ||
            status.trim().isEmpty()) {

            status = "Applied";
        }


        try {

            Date sqlDate =
                Date.valueOf(applicationDate);


            // =================================================
            // UPDATE
            // =================================================

            if (applicationId != null &&
                !applicationId.trim().isEmpty()) {

                int id =
                    Integer.parseInt(applicationId);


                String sql =
                    "UPDATE applications SET " +
                    "company_name = ?, " +
                    "job_role = ?, " +
                    "application_date = ?, " +
                    "status = ?, " +
                    "job_link = ?, " +
                    "notes = ? " +
                    "WHERE application_id = ? " +
                    "AND register_id = ?";


                try (
                    Connection conn =
                        DBConnection.getConnection();

                    PreparedStatement ps =
                        conn.prepareStatement(sql)
                ) {

                    ps.setString(
                        1,
                        companyName.trim()
                    );

                    ps.setString(
                        2,
                        jobRole.trim()
                    );

                    ps.setDate(
                        3,
                        sqlDate
                    );

                    ps.setString(
                        4,
                        status
                    );

                    ps.setString(
                        5,
                        cleanValue(jobLink)
                    );

                    ps.setString(
                        6,
                        cleanValue(notes)
                    );

                    ps.setInt(
                        7,
                        id
                    );

                    ps.setInt(
                        8,
                        registerId
                    );


                    int rows =
                        ps.executeUpdate();


                    if (rows == 0) {

                        request.setAttribute(
                            "error",
                            "Application not found or you do not have permission to edit it."
                        );

                        forwardWithApplications(
                            request,
                            response,
                            registerId
                        );

                        return;
                    }
                }


                // UPDATE SUCCESS

                response.sendRedirect(
                    request.getContextPath()
                    + "/ApplicationServlet"
                );

                return;
            }


            // =================================================
            // INSERT
            // =================================================

            String sql =
                "INSERT INTO applications " +
                "(register_id, company_name, job_role, " +
                "application_date, status, job_link, notes) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";


            try (
                Connection conn =
                    DBConnection.getConnection();

                PreparedStatement ps =
                    conn.prepareStatement(sql)
            ) {

                ps.setInt(
                    1,
                    registerId
                );

                ps.setString(
                    2,
                    companyName.trim()
                );

                ps.setString(
                    3,
                    jobRole.trim()
                );

                ps.setDate(
                    4,
                    sqlDate
                );

                ps.setString(
                    5,
                    status
                );

                ps.setString(
                    6,
                    cleanValue(jobLink)
                );

                ps.setString(
                    7,
                    cleanValue(notes)
                );


                ps.executeUpdate();
            }


            // INSERT SUCCESS

            response.sendRedirect(
                request.getContextPath()
                + "/ApplicationServlet"
            );

        } catch (IllegalArgumentException e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Please enter a valid application date."
            );

            forwardWithApplications(
                request,
                response,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Something went wrong while saving the application."
            );

            forwardWithApplications(
                request,
                response,
                registerId
            );
        }
    }


    // =====================================================
    // CLEAN EMPTY VALUES
    // =====================================================

    private String cleanValue(String value) {

        if (value == null ||
            value.trim().isEmpty()) {

            return null;
        }

        return value.trim();
    }


    // =====================================================
    // LOAD ALL APPLICATIONS
    // =====================================================

    private void loadApplications(
            HttpServletRequest request,
            int registerId)
            throws Exception {

        List<Application> applications =
            new ArrayList<Application>();


        String sql =
            "SELECT application_id, company_name, job_role, " +
            "application_date, status, job_link, notes " +
            "FROM applications " +
            "WHERE register_id = ? " +
            "ORDER BY application_date DESC, application_id DESC";


        try (
            Connection conn =
                DBConnection.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                registerId
            );


            try (
                ResultSet rs =
                    ps.executeQuery()
            ) {

                while (rs.next()) {

                    Application app =
                        new Application();


                    app.setApplicationId(
                        rs.getInt("application_id")
                    );

                    app.setCompanyName(
                        rs.getString("company_name")
                    );

                    app.setJobRole(
                        rs.getString("job_role")
                    );

                    app.setApplicationDate(
                        rs.getDate("application_date")
                    );

                    app.setStatus(
                        rs.getString("status")
                    );

                    app.setJobLink(
                        rs.getString("job_link")
                    );

                    app.setNotes(
                        rs.getString("notes")
                    );


                    applications.add(app);
                }
            }
        }


        request.setAttribute(
            "applications",
            applications
        );
    }


    // =====================================================
    // GET ONE APPLICATION
    // =====================================================

    private Application getApplication(
            int registerId,
            int applicationId)
            throws Exception {

        String sql =
            "SELECT application_id, company_name, job_role, " +
            "application_date, status, job_link, notes " +
            "FROM applications " +
            "WHERE application_id = ? " +
            "AND register_id = ?";


        try (
            Connection conn =
                DBConnection.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                applicationId
            );

            ps.setInt(
                2,
                registerId
            );


            try (
                ResultSet rs =
                    ps.executeQuery()
            ) {

                if (rs.next()) {

                    Application app =
                        new Application();


                    app.setApplicationId(
                        rs.getInt("application_id")
                    );

                    app.setCompanyName(
                        rs.getString("company_name")
                    );

                    app.setJobRole(
                        rs.getString("job_role")
                    );

                    app.setApplicationDate(
                        rs.getDate("application_date")
                    );

                    app.setStatus(
                        rs.getString("status")
                    );

                    app.setJobLink(
                        rs.getString("job_link")
                    );

                    app.setNotes(
                        rs.getString("notes")
                    );


                    return app;
                }
            }
        }


        return null;
    }


    // =====================================================
    // DELETE APPLICATION
    // =====================================================

    private void deleteApplication(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
            request.getParameter("application_id");


        if (idParameter == null ||
            idParameter.trim().isEmpty()) {

            response.sendRedirect(
                request.getContextPath()
                + "/ApplicationServlet"
            );

            return;
        }


        try {

            int applicationId =
                Integer.parseInt(idParameter);


            String sql =
                "DELETE FROM applications " +
                "WHERE application_id = ? " +
                "AND register_id = ?";


            try (
                Connection conn =
                    DBConnection.getConnection();

                PreparedStatement ps =
                    conn.prepareStatement(sql)
            ) {

                ps.setInt(
                    1,
                    applicationId
                );

                ps.setInt(
                    2,
                    registerId
                );


                int rows =
                    ps.executeUpdate();


                if (rows == 0) {

                    request.setAttribute(
                        "error",
                        "Application not found or you do not have permission to delete it."
                    );

                    forwardWithApplications(
                        request,
                        response,
                        registerId
                    );

                    return;
                }
            }


            // DELETE SUCCESS

            response.sendRedirect(
                request.getContextPath()
                + "/ApplicationServlet"
            );

        } catch (NumberFormatException e) {

            request.setAttribute(
                "error",
                "Invalid application ID."
            );

            forwardWithApplications(
                request,
                response,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to delete application."
            );

            forwardWithApplications(
                request,
                response,
                registerId
            );
        }
    }


    // =====================================================
    // FORWARD WITH APPLICATIONS
    // =====================================================

    private void forwardWithApplications(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        try {

            loadApplications(
                request,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to load applications."
            );
        }


        request.getRequestDispatcher(
            "/applications.jsp"
        ).forward(request, response);
    }


    // =====================================================
    // APPLICATION MODEL
    // =====================================================

    public static class Application {

        private int applicationId;

        private String companyName;

        private String jobRole;

        private Date applicationDate;

        private String status;

        private String jobLink;

        private String notes;


        public int getApplicationId() {
            return applicationId;
        }


        public void setApplicationId(
                int applicationId) {

            this.applicationId =
                applicationId;
        }


        public String getCompanyName() {
            return companyName;
        }


        public void setCompanyName(
                String companyName) {

            this.companyName =
                companyName;
        }


        public String getJobRole() {
            return jobRole;
        }


        public void setJobRole(
                String jobRole) {

            this.jobRole =
                jobRole;
        }


        public Date getApplicationDate() {
            return applicationDate;
        }


        public void setApplicationDate(
                Date applicationDate) {

            this.applicationDate =
                applicationDate;
        }


        public String getStatus() {
            return status;
        }


        public void setStatus(
                String status) {

            this.status =
                status;
        }


        public String getJobLink() {
            return jobLink;
        }


        public void setJobLink(
                String jobLink) {

            this.jobLink =
                jobLink;
        }


        public String getNotes() {
            return notes;
        }


        public void setNotes(
                String notes) {

            this.notes =
                notes;
        }
    }
}