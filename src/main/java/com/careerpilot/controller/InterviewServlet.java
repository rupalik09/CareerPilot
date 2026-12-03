package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.careerpilot.util.DBConnection;

@WebServlet("/InterviewServlet")
public class InterviewServlet extends HttpServlet {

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
        // SUCCESS MESSAGE
        // -------------------------------------------------

        String success =
                request.getParameter("success");

        if ("added".equals(success)) {

            request.setAttribute(
                    "success",
                    "Interview scheduled successfully."
            );

        } else if ("updated".equals(success)) {

            request.setAttribute(
                    "success",
                    "Interview updated successfully."
            );

        } else if ("deleted".equals(success)) {

            request.setAttribute(
                    "success",
                    "Interview deleted successfully."
            );
        }

        // -------------------------------------------------
        // ACTION
        // -------------------------------------------------

        String action =
                request.getParameter("action");

        // =================================================
        // EDIT
        // =================================================

        if ("edit".equals(action)) {

            loadEditInterview(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // =================================================
        // DEFAULT
        // LOAD PAGE
        // =================================================

        loadPageData(
                request,
                response,
                registerId
        );
    }

    // =====================================================
    // POST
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
        // ACTION
        // -------------------------------------------------

        String action =
                request.getParameter("action");

        // =================================================
        // ADD
        // =================================================

        if ("add".equals(action)) {

            addInterview(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // =================================================
        // UPDATE
        // =================================================

        if ("update".equals(action)) {

            updateInterview(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // =================================================
        // DELETE
        // =================================================

        if ("delete".equals(action)) {

            deleteInterview(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // -------------------------------------------------
        // UNKNOWN ACTION
        // -------------------------------------------------

        response.sendRedirect(
                request.getContextPath()
                + "/InterviewServlet"
        );
    }

    // =====================================================
    // LOAD PAGE DATA
    // =====================================================

    private void loadPageData(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        try {

            List<Application> applications =
                    getApplications(registerId);

            List<Interview> interviews =
                    getInterviews(registerId);

            request.setAttribute(
                    "applications",
                    applications
            );

            request.setAttribute(
                    "interviews",
                    interviews
            );

            request.getRequestDispatcher(
                    "/interview-calendar.jsp"
            ).forward(
                    request,
                    response
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Unable to load interview calendar."
            );

            request.getRequestDispatcher(
                    "/interview-calendar.jsp"
            ).forward(
                    request,
                    response
            );
        }
    }

    // =====================================================
    // GET APPLICATIONS
    // =====================================================

    private List<Application> getApplications(
            int registerId)
            throws Exception {

        List<Application> applications =
                new ArrayList<Application>();

        String sql =
                "SELECT application_id, "
                + "company_name, "
                + "job_role "
                + "FROM applications "
                + "WHERE register_id = ? "
                + "ORDER BY company_name ASC";

        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(sql)
        ) {

            ps.setInt(1, registerId);

            try (
                ResultSet rs =
                        ps.executeQuery()
            ) {

                while (rs.next()) {

                    Application application =
                            new Application();

                    application.setApplicationId(
                            rs.getInt("application_id")
                    );

                    application.setCompanyName(
                            rs.getString("company_name")
                    );

                    application.setJobRole(
                            rs.getString("job_role")
                    );

                    applications.add(application);
                }
            }
        }

        return applications;
    }

    // =====================================================
    // GET INTERVIEWS
    // =====================================================

    private List<Interview> getInterviews(
            int registerId)
            throws Exception {

        List<Interview> interviews =
                new ArrayList<Interview>();

        String sql =
                "SELECT i.interview_id, "
                + "i.application_id, "
                + "i.interview_date, "
                + "i.interview_time, "
                + "i.interview_mode, "
                + "i.interview_location, "
                + "i.status, "
                + "i.notes, "
                + "i.created_at, "
                + "a.company_name, "
                + "a.job_role "
                + "FROM interviews i "
                + "INNER JOIN applications a "
                + "ON i.application_id = a.application_id "
                + "WHERE a.register_id = ? "
                + "ORDER BY i.interview_date ASC, "
                + "i.interview_time ASC";

        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(sql)
        ) {

            ps.setInt(1, registerId);

            try (
                ResultSet rs =
                        ps.executeQuery()
            ) {

                while (rs.next()) {

                    Interview interview =
                            new Interview();

                    interview.setInterviewId(
                            rs.getInt("interview_id")
                    );

                    interview.setApplicationId(
                            rs.getInt("application_id")
                    );

                    interview.setInterviewDate(
                            rs.getDate("interview_date")
                    );

                    interview.setInterviewTime(
                            rs.getTime("interview_time")
                    );

                    interview.setInterviewMode(
                            rs.getString("interview_mode")
                    );

                    interview.setInterviewLocation(
                            rs.getString("interview_location")
                    );

                    interview.setStatus(
                            rs.getString("status")
                    );

                    interview.setNotes(
                            rs.getString("notes")
                    );

                    interview.setCreatedAt(
                            rs.getTimestamp("created_at")
                    );

                    interview.setCompanyName(
                            rs.getString("company_name")
                    );

                    interview.setJobRole(
                            rs.getString("job_role")
                    );

                    interviews.add(interview);
                }
            }
        }

        return interviews;
    }

    // =====================================================
    // ADD INTERVIEW
    // =====================================================

    private void addInterview(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String applicationIdParameter =
                request.getParameter("application_id");

        String interviewDate =
                request.getParameter("interview_date");

        String interviewTime =
                request.getParameter("interview_time");

        String interviewMode =
                request.getParameter("interview_mode");

        String interviewLocation =
                request.getParameter("interview_location");

        String status =
                request.getParameter("status");

        String notes =
                request.getParameter("notes");

        // -------------------------------------------------
        // VALIDATION
        // -------------------------------------------------

        if (applicationIdParameter == null ||
            applicationIdParameter.trim().isEmpty()) {

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Please select an application."
            );

            return;
        }

        if (interviewDate == null ||
            interviewDate.trim().isEmpty()) {

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Please select an interview date."
            );

            return;
        }

        if (interviewTime == null ||
            interviewTime.trim().isEmpty()) {

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Please select an interview time."
            );

            return;
        }

        try {

            int applicationId =
                    Integer.parseInt(
                            applicationIdParameter
                    );

            // -------------------------------------------------
            // SECURITY CHECK
            // -------------------------------------------------

            if (!applicationBelongsToUser(
                    applicationId,
                    registerId)) {

                forwardWithError(
                        request,
                        response,
                        registerId,
                        "Invalid application selected."
                );

                return;
            }

            Date date =
                    Date.valueOf(
                            interviewDate.trim()
                    );

            Time time =
                    parseInterviewTime(
                            interviewTime
                    );

            if (time == null) {

                forwardWithError(
                        request,
                        response,
                        registerId,
                        "Please select an interview time."
                );

                return;
            }

            String sql =
                    "INSERT INTO interviews "
                    + "(application_id, "
                    + "interview_date, "
                    + "interview_time, "
                    + "interview_mode, "
                    + "interview_location, "
                    + "status, "
                    + "notes) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";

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

                ps.setDate(
                        2,
                        date
                );

                ps.setTime(
                        3,
                        time
                );

                ps.setString(
                        4,
                        emptyToDefault(
                                interviewMode,
                                "Online"
                        )
                );

                ps.setString(
                        5,
                        emptyToNull(
                                interviewLocation
                        )
                );

                ps.setString(
                        6,
                        emptyToDefault(
                                status,
                                "Scheduled"
                        )
                );

                ps.setString(
                        7,
                        emptyToNull(
                                notes
                        )
                );

                ps.executeUpdate();
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/InterviewServlet?success=added"
            );

        } catch (IllegalArgumentException e) {

            e.printStackTrace();

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Please enter a valid date and time."
            );

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Unable to add interview."
            );
        }
    }

    // =====================================================
    // PARSE HTML TIME
    // =====================================================

    private Time parseInterviewTime(
            String timeValue) {

        if (timeValue == null ||
            timeValue.trim().isEmpty()) {

            return null;
        }

        String time =
                timeValue.trim();

        /*
         * HTML input type="time" normally sends:
         *
         * HH:mm
         *
         * java.sql.Time.valueOf() expects:
         *
         * HH:mm:ss
         */

        if (time.length() == 5) {

            time = time + ":00";
        }

        return Time.valueOf(time);
    }

    // =====================================================
    // LOAD EDIT INTERVIEW
    // =====================================================

    private void loadEditInterview(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
                request.getParameter("id");

        try {

            if (idParameter == null ||
                idParameter.trim().isEmpty()) {

                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Interview ID is required."
                );

                return;
            }

            int interviewId =
                    Integer.parseInt(
                            idParameter
                    );

            Interview interview =
                    getInterview(
                            interviewId,
                            registerId
                    );

            if (interview == null) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Interview not found."
                );

                return;
            }

            List<Application> applications =
                    getApplications(registerId);

            List<Interview> interviews =
                    getInterviews(registerId);

            request.setAttribute(
                    "editInterview",
                    interview
            );

            request.setAttribute(
                    "applications",
                    applications
            );

            request.setAttribute(
                    "interviews",
                    interviews
            );

            request.getRequestDispatcher(
                    "/interview-calendar.jsp"
            ).forward(
                    request,
                    response
            );

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid interview ID."
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load interview."
            );
        }
    }

    // =====================================================
    // GET ONE INTERVIEW
    // =====================================================

    private Interview getInterview(
            int interviewId,
            int registerId)
            throws Exception {

        String sql =
                "SELECT i.interview_id, "
                + "i.application_id, "
                + "i.interview_date, "
                + "i.interview_time, "
                + "i.interview_mode, "
                + "i.interview_location, "
                + "i.status, "
                + "i.notes, "
                + "i.created_at, "
                + "a.company_name, "
                + "a.job_role "
                + "FROM interviews i "
                + "INNER JOIN applications a "
                + "ON i.application_id = a.application_id "
                + "WHERE i.interview_id = ? "
                + "AND a.register_id = ?";

        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    interviewId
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

                    Interview interview =
                            new Interview();

                    interview.setInterviewId(
                            rs.getInt("interview_id")
                    );

                    interview.setApplicationId(
                            rs.getInt("application_id")
                    );

                    interview.setInterviewDate(
                            rs.getDate("interview_date")
                    );

                    interview.setInterviewTime(
                            rs.getTime("interview_time")
                    );

                    interview.setInterviewMode(
                            rs.getString("interview_mode")
                    );

                    interview.setInterviewLocation(
                            rs.getString("interview_location")
                    );

                    interview.setStatus(
                            rs.getString("status")
                    );

                    interview.setNotes(
                            rs.getString("notes")
                    );

                    interview.setCreatedAt(
                            rs.getTimestamp("created_at")
                    );

                    interview.setCompanyName(
                            rs.getString("company_name")
                    );

                    interview.setJobRole(
                            rs.getString("job_role")
                    );

                    return interview;
                }
            }
        }

        return null;
    }

    // =====================================================
    // UPDATE INTERVIEW
    // =====================================================

    private void updateInterview(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
                request.getParameter("interview_id");

        String applicationIdParameter =
                request.getParameter("application_id");

        String interviewDate =
                request.getParameter("interview_date");

        String interviewTime =
                request.getParameter("interview_time");

        String interviewMode =
                request.getParameter("interview_mode");

        String interviewLocation =
                request.getParameter("interview_location");

        String status =
                request.getParameter("status");

        String notes =
                request.getParameter("notes");

        try {

            int interviewId =
                    Integer.parseInt(
                            idParameter
                    );

            int applicationId =
                    Integer.parseInt(
                            applicationIdParameter
                    );

            if (!applicationBelongsToUser(
                    applicationId,
                    registerId)) {

                forwardWithError(
                        request,
                        response,
                        registerId,
                        "Invalid application selected."
                );

                return;
            }

            if (!interviewBelongsToUser(
                    interviewId,
                    registerId)) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "You cannot modify this interview."
                );

                return;
            }

            Date date =
                    Date.valueOf(
                            interviewDate.trim()
                    );

            Time time =
                    parseInterviewTime(
                            interviewTime
                    );

            if (time == null) {

                forwardWithError(
                        request,
                        response,
                        registerId,
                        "Please select an interview time."
                );

                return;
            }

            String sql =
                    "UPDATE interviews SET "
                    + "application_id = ?, "
                    + "interview_date = ?, "
                    + "interview_time = ?, "
                    + "interview_mode = ?, "
                    + "interview_location = ?, "
                    + "status = ?, "
                    + "notes = ? "
                    + "WHERE interview_id = ?";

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

                ps.setDate(
                        2,
                        date
                );

                ps.setTime(
                        3,
                        time
                );

                ps.setString(
                        4,
                        emptyToDefault(
                                interviewMode,
                                "Online"
                        )
                );

                ps.setString(
                        5,
                        emptyToNull(
                                interviewLocation
                        )
                );

                ps.setString(
                        6,
                        emptyToDefault(
                                status,
                                "Scheduled"
                        )
                );

                ps.setString(
                        7,
                        emptyToNull(
                                notes
                        )
                );

                ps.setInt(
                        8,
                        interviewId
                );

                ps.executeUpdate();
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/InterviewServlet?success=updated"
            );

        } catch (IllegalArgumentException e) {

            e.printStackTrace();

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Please enter a valid date and time."
            );

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                    request,
                    response,
                    registerId,
                    "Unable to update interview."
            );
        }
    }

    // =====================================================
    // DELETE INTERVIEW
    // =====================================================

    private void deleteInterview(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
                request.getParameter("interview_id");

        try {

            int interviewId =
                    Integer.parseInt(
                            idParameter
                    );

            if (!interviewBelongsToUser(
                    interviewId,
                    registerId)) {

                response.sendError(
                        HttpServletResponse.SC_FORBIDDEN,
                        "You cannot delete this interview."
                );

                return;
            }

            String sql =
                    "DELETE FROM interviews "
                    + "WHERE interview_id = ?";

            try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
            ) {

                ps.setInt(
                        1,
                        interviewId
                );

                ps.executeUpdate();
            }

            response.sendRedirect(
                    request.getContextPath()
                    + "/InterviewServlet?success=deleted"
            );

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid interview ID."
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to delete interview."
            );
        }
    }

    // =====================================================
    // APPLICATION BELONGS TO USER
    // =====================================================

    private boolean applicationBelongsToUser(
            int applicationId,
            int registerId)
            throws Exception {

        String sql =
                "SELECT application_id "
                + "FROM applications "
                + "WHERE application_id = ? "
                + "AND register_id = ?";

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

                return rs.next();
            }
        }
    }

    // =====================================================
    // INTERVIEW BELONGS TO USER
    // =====================================================

    private boolean interviewBelongsToUser(
            int interviewId,
            int registerId)
            throws Exception {

        String sql =
                "SELECT i.interview_id "
                + "FROM interviews i "
                + "INNER JOIN applications a "
                + "ON i.application_id = a.application_id "
                + "WHERE i.interview_id = ? "
                + "AND a.register_id = ?";

        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    conn.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    interviewId
            );

            ps.setInt(
                    2,
                    registerId
            );

            try (
                ResultSet rs =
                        ps.executeQuery()
            ) {

                return rs.next();
            }
        }
    }

    // =====================================================
    // FORWARD WITH ERROR
    // =====================================================

    private void forwardWithError(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId,
            String error)
            throws ServletException, IOException {

        request.setAttribute(
                "error",
                error
        );

        try {

            request.setAttribute(
                    "applications",
                    getApplications(registerId)
            );

            request.setAttribute(
                    "interviews",
                    getInterviews(registerId)
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        request.getRequestDispatcher(
                "/interview-calendar.jsp"
        ).forward(
                request,
                response
        );
    }

    // =====================================================
    // STRING HELPERS
    // =====================================================

    private String emptyToNull(
            String value) {

        if (value == null ||
            value.trim().isEmpty()) {

            return null;
        }

        return value.trim();
    }

    private String emptyToDefault(
            String value,
            String defaultValue) {

        if (value == null ||
            value.trim().isEmpty()) {

            return defaultValue;
        }

        return value.trim();
    }

    // =====================================================
    // APPLICATION MODEL
    // =====================================================

    public static class Application {

        private int applicationId;
        private String companyName;
        private String jobRole;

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
    }

    // =====================================================
    // INTERVIEW MODEL
    // =====================================================

    public static class Interview {

        private int interviewId;
        private int applicationId;

        private Date interviewDate;
        private Time interviewTime;

        private String interviewMode;
        private String interviewLocation;
        private String status;
        private String notes;

        private java.sql.Timestamp createdAt;

        private String companyName;
        private String jobRole;

        public int getInterviewId() {
            return interviewId;
        }

        public void setInterviewId(
                int interviewId) {

            this.interviewId =
                    interviewId;
        }

        public int getApplicationId() {
            return applicationId;
        }

        public void setApplicationId(
                int applicationId) {

            this.applicationId =
                    applicationId;
        }

        public Date getInterviewDate() {
            return interviewDate;
        }

        public void setInterviewDate(
                Date interviewDate) {

            this.interviewDate =
                    interviewDate;
        }

        public Time getInterviewTime() {
            return interviewTime;
        }

        public void setInterviewTime(
                Time interviewTime) {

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

        public String getStatus() {
            return status;
        }

        public void setStatus(
                String status) {

            this.status =
                    status;
        }

        public String getNotes() {
            return notes;
        }

        public void setNotes(
                String notes) {

            this.notes =
                    notes;
        }

        public java.sql.Timestamp getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(
                java.sql.Timestamp createdAt) {

            this.createdAt =
                    createdAt;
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
    }
}