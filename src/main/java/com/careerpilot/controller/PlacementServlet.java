package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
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

@WebServlet("/PlacementServlet")
public class PlacementServlet extends HttpServlet {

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
        // SEARCH
        // -------------------------------------------------

        String search =
                request.getParameter("search");

        if (search == null) {
            search = "";
        }

        search = search.trim();


        // -------------------------------------------------
        // APPLICATION STATUS FILTER
        // -------------------------------------------------

        String applicationStatus =
                request.getParameter("application_status");

        if (applicationStatus == null) {
            applicationStatus = "";
        }

        applicationStatus =
                applicationStatus.trim();


        // -------------------------------------------------
        // INTERVIEW STATUS FILTER
        // -------------------------------------------------

        String interviewStatus =
                request.getParameter("interview_status");

        if (interviewStatus == null) {
            interviewStatus = "";
        }

        interviewStatus =
                interviewStatus.trim();


        // -------------------------------------------------
        // LOAD DATA
        // -------------------------------------------------

        try {

            List<Placement> placements =
                    getPlacements(
                            registerId,
                            search,
                            applicationStatus,
                            interviewStatus
                    );


            // -------------------------------------------------
            // SUMMARY
            // -------------------------------------------------

            int totalApplications =
                    getTotalApplications(registerId);

            int totalInterviews =
                    getTotalInterviews(registerId);

            int totalSelected =
                    getApplicationsByStatus(
                            registerId,
                            "Selected"
                    );

            int totalRejected =
                    getApplicationsByStatus(
                            registerId,
                            "Rejected"
                    );


            // -------------------------------------------------
            // SEND DATA TO JSP
            // -------------------------------------------------

            request.setAttribute(
                    "placements",
                    placements
            );

            request.setAttribute(
                    "search",
                    search
            );

            request.setAttribute(
                    "applicationStatus",
                    applicationStatus
            );

            request.setAttribute(
                    "interviewStatus",
                    interviewStatus
            );

            request.setAttribute(
                    "totalApplications",
                    totalApplications
            );

            request.setAttribute(
                    "totalInterviews",
                    totalInterviews
            );

            request.setAttribute(
                    "totalSelected",
                    totalSelected
            );

            request.setAttribute(
                    "totalRejected",
                    totalRejected
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Unable to load placement tracker."
            );

            // Set default values so JSP doesn't fail
            request.setAttribute(
                    "placements",
                    new ArrayList<Placement>()
            );

            request.setAttribute(
                    "totalApplications",
                    0
            );

            request.setAttribute(
                    "totalInterviews",
                    0
            );

            request.setAttribute(
                    "totalSelected",
                    0
            );

            request.setAttribute(
                    "totalRejected",
                    0
            );
        }


        // -------------------------------------------------
        // OPEN JSP
        // -------------------------------------------------

        request.getRequestDispatcher(
                "/placement-tracker.jsp"
        ).forward(
                request,
                response
        );
    }


    // =====================================================
    // GET PLACEMENTS
    // =====================================================

    private List<Placement> getPlacements(
            int registerId,
            String search,
            String applicationStatus,
            String interviewStatus)
            throws Exception {

        List<Placement> placements =
                new ArrayList<Placement>();


        /*
         * Get every application belonging to the
         * logged-in user.
         *
         * LEFT JOIN is used because an application
         * may not have an interview yet.
         *
         * If an application has multiple interviews,
         * the latest interview is selected.
         */

        String sql =
                "SELECT " +
                "a.application_id, " +
                "a.company_name, " +
                "a.job_role, " +
                "a.application_date, " +
                "a.status AS application_status, " +
                "a.job_link, " +
                "a.notes, " +

                "i.interview_id, " +
                "i.interview_date, " +
                "i.interview_time, " +
                "i.interview_mode, " +
                "i.interview_location, " +
                "i.status AS interview_status " +

                "FROM applications a " +

                "LEFT JOIN interviews i " +
                "ON i.interview_id = (" +

                    "SELECT i2.interview_id " +
                    "FROM interviews i2 " +
                    "WHERE i2.application_id = a.application_id " +

                    "ORDER BY " +
                    "i2.interview_date DESC, " +
                    "i2.interview_time DESC, " +
                    "i2.interview_id DESC " +

                    "LIMIT 1" +

                ") " +

                "WHERE a.register_id = ? " +

                "AND (" +
                    "a.company_name LIKE ? " +
                    "OR a.job_role LIKE ?" +
                ") " +

                "AND (" +
                    "? = '' " +
                    "OR a.status = ?" +
                ") " +

                "AND (" +
                    "? = '' " +
                    "OR i.status = ?" +
                ") " +

                "ORDER BY " +
                "a.application_date DESC, " +
                "a.application_id DESC";


        String searchPattern =
                "%" + search + "%";


        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(sql)
        ) {

            int index = 1;


            // -------------------------------------------------
            // REGISTER ID
            // -------------------------------------------------

            ps.setInt(
                    index++,
                    registerId
            );


            // -------------------------------------------------
            // SEARCH COMPANY
            // -------------------------------------------------

            ps.setString(
                    index++,
                    searchPattern
            );


            // -------------------------------------------------
            // SEARCH JOB ROLE
            // -------------------------------------------------

            ps.setString(
                    index++,
                    searchPattern
            );


            // -------------------------------------------------
            // APPLICATION STATUS
            // -------------------------------------------------

            ps.setString(
                    index++,
                    applicationStatus
            );

            ps.setString(
                    index++,
                    applicationStatus
            );


            // -------------------------------------------------
            // INTERVIEW STATUS
            // -------------------------------------------------

            ps.setString(
                    index++,
                    interviewStatus
            );

            ps.setString(
                    index++,
                    interviewStatus
            );


            // -------------------------------------------------
            // EXECUTE
            // -------------------------------------------------

            try (
                ResultSet rs =
                        ps.executeQuery()
            ) {

                while (rs.next()) {

                    Placement placement =
                            new Placement();


                    // -------------------------------------------------
                    // APPLICATION DATA
                    // -------------------------------------------------

                    placement.setApplicationId(
                            rs.getInt(
                                    "application_id"
                            )
                    );

                    placement.setCompanyName(
                            rs.getString(
                                    "company_name"
                            )
                    );

                    placement.setJobRole(
                            rs.getString(
                                    "job_role"
                            )
                    );

                    placement.setApplicationDate(
                            rs.getDate(
                                    "application_date"
                            )
                    );

                    placement.setApplicationStatus(
                            rs.getString(
                                    "application_status"
                            )
                    );

                    placement.setJobLink(
                            rs.getString(
                                    "job_link"
                            )
                    );

                    placement.setApplicationNotes(
                            rs.getString(
                                    "notes"
                            )
                    );


                    // -------------------------------------------------
                    // INTERVIEW ID
                    // -------------------------------------------------

                    int interviewId =
                            rs.getInt(
                                    "interview_id"
                            );

                    if (rs.wasNull()) {

                        placement.setInterviewId(
                                null
                        );

                    } else {

                        placement.setInterviewId(
                                Integer.valueOf(
                                        interviewId
                                )
                        );
                    }


                    // -------------------------------------------------
                    // INTERVIEW DATA
                    // -------------------------------------------------

                    placement.setInterviewDate(
                            rs.getDate(
                                    "interview_date"
                            )
                    );

                    placement.setInterviewTime(
                            rs.getTime(
                                    "interview_time"
                            )
                    );

                    placement.setInterviewMode(
                            rs.getString(
                                    "interview_mode"
                            )
                    );

                    placement.setInterviewLocation(
                            rs.getString(
                                    "interview_location"
                            )
                    );

                    placement.setInterviewStatus(
                            rs.getString(
                                    "interview_status"
                            )
                    );


                    // -------------------------------------------------
                    // OVERALL STAGE
                    // -------------------------------------------------

                    placement.setOverallStage(
                            calculateOverallStage(
                                    placement
                            )
                    );


                    placements.add(
                            placement
                    );
                }
            }
        }


        return placements;
    }


    // =====================================================
    // CALCULATE OVERALL STAGE
    // =====================================================

    private String calculateOverallStage(
            Placement placement) {

        String applicationStatus =
                placement.getApplicationStatus();


        if (applicationStatus == null ||
            applicationStatus.trim().isEmpty()) {

            return "Applied";
        }


        // -------------------------------------------------
        // FINAL STATES
        // -------------------------------------------------

        if ("Selected".equalsIgnoreCase(
                applicationStatus)) {

            return "Selected";
        }


        if ("Rejected".equalsIgnoreCase(
                applicationStatus)) {

            return "Rejected";
        }


        if ("Withdrawn".equalsIgnoreCase(
                applicationStatus)) {

            return "Withdrawn";
        }


        // -------------------------------------------------
        // INTERVIEW
        // -------------------------------------------------

        String interviewStatus =
                placement.getInterviewStatus();


        if (interviewStatus != null) {

            if ("Completed".equalsIgnoreCase(
                    interviewStatus)) {

                return "Interview Completed";
            }


            if ("Scheduled".equalsIgnoreCase(
                    interviewStatus)) {

                return "Interview Scheduled";
            }


            if ("Cancelled".equalsIgnoreCase(
                    interviewStatus)) {

                return "Interview Cancelled";
            }
        }


        // -------------------------------------------------
        // APPLICATION STATUS
        // -------------------------------------------------

        if ("Interview".equalsIgnoreCase(
                applicationStatus)) {

            return "Interview";
        }


        if ("Under Review".equalsIgnoreCase(
                applicationStatus)) {

            return "Under Review";
        }


        return "Applied";
    }


    // =====================================================
    // TOTAL APPLICATIONS
    // =====================================================

    private int getTotalApplications(
            int registerId)
            throws Exception {

        String sql =
                "SELECT COUNT(*) " +
                "FROM applications " +
                "WHERE register_id = ?";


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

                if (rs.next()) {

                    return rs.getInt(1);
                }
            }
        }


        return 0;
    }


    // =====================================================
    // TOTAL INTERVIEWS
    // =====================================================

    private int getTotalInterviews(
            int registerId)
            throws Exception {

        String sql =
                "SELECT COUNT(*) " +
                "FROM interviews i " +

                "INNER JOIN applications a " +
                "ON i.application_id = a.application_id " +

                "WHERE a.register_id = ?";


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

                if (rs.next()) {

                    return rs.getInt(1);
                }
            }
        }


        return 0;
    }


    // =====================================================
    // APPLICATION STATUS COUNT
    // =====================================================

    private int getApplicationsByStatus(
            int registerId,
            String status)
            throws Exception {

        String sql =
                "SELECT COUNT(*) " +
                "FROM applications " +
                "WHERE register_id = ? " +
                "AND status = ?";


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
                    status
            );


            try (
                ResultSet rs =
                        ps.executeQuery()
            ) {

                if (rs.next()) {

                    return rs.getInt(1);
                }
            }
        }


        return 0;
    }


    // =====================================================
    // PLACEMENT MODEL
    // =====================================================

    public static class Placement {

        // -------------------------------------------------
        // APPLICATION
        // -------------------------------------------------

        private int applicationId;

        private String companyName;

        private String jobRole;

        private java.sql.Date applicationDate;

        private String applicationStatus;

        private String jobLink;

        private String applicationNotes;


        // -------------------------------------------------
        // INTERVIEW
        // -------------------------------------------------

        private Integer interviewId;

        private java.sql.Date interviewDate;

        private java.sql.Time interviewTime;

        private String interviewMode;

        private String interviewLocation;

        private String interviewStatus;


        // -------------------------------------------------
        // OVERALL
        // -------------------------------------------------

        private String overallStage;


        // =================================================
        // APPLICATION GETTERS / SETTERS
        // =================================================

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


        public java.sql.Date getApplicationDate() {

            return applicationDate;
        }


        public void setApplicationDate(
                java.sql.Date applicationDate) {

            this.applicationDate =
                    applicationDate;
        }


        public String getApplicationStatus() {

            return applicationStatus;
        }


        public void setApplicationStatus(
                String applicationStatus) {

            this.applicationStatus =
                    applicationStatus;
        }


        public String getJobLink() {

            return jobLink;
        }


        public void setJobLink(
                String jobLink) {

            this.jobLink =
                    jobLink;
        }


        public String getApplicationNotes() {

            return applicationNotes;
        }


        public void setApplicationNotes(
                String applicationNotes) {

            this.applicationNotes =
                    applicationNotes;
        }


        // =================================================
        // INTERVIEW GETTERS / SETTERS
        // =================================================

        public Integer getInterviewId() {

            return interviewId;
        }


        public void setInterviewId(
                Integer interviewId) {

            this.interviewId =
                    interviewId;
        }


        public java.sql.Date getInterviewDate() {

            return interviewDate;
        }


        public void setInterviewDate(
                java.sql.Date interviewDate) {

            this.interviewDate =
                    interviewDate;
        }


        public java.sql.Time getInterviewTime() {

            return interviewTime;
        }


        public void setInterviewTime(
                java.sql.Time interviewTime) {

            this.interviewTime =
                    interviewTime;
        }


        public String getInterviewMode() {

            return interviewMode;
        }


        public void setInterviewMode(
                String interviewMode) {

            this.interviewMode =
                    interviewMode;
        }


        public String getInterviewLocation() {

            return interviewLocation;
        }


        public void setInterviewLocation(
                String interviewLocation) {

            this.interviewLocation =
                    interviewLocation;
        }


        public String getInterviewStatus() {

            return interviewStatus;
        }


        public void setInterviewStatus(
                String interviewStatus) {

            this.interviewStatus =
                    interviewStatus;
        }


        // =================================================
        // OVERALL GETTERS / SETTERS
        // =================================================

        public String getOverallStage() {

            return overallStage;
        }


        public void setOverallStage(
                String overallStage) {

            this.overallStage =
                    overallStage;
        }
    }
}