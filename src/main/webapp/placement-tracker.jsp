<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.careerpilot.controller.PlacementServlet.Placement"%>

<%
    List<Placement> placements =
        (List<Placement>) request.getAttribute("placements");

    String search =
        (String) request.getAttribute("search");

    String applicationStatus =
        (String) request.getAttribute("applicationStatus");

    String interviewStatus =
        (String) request.getAttribute("interviewStatus");

    Integer totalApplications =
        (Integer) request.getAttribute("totalApplications");

    Integer totalInterviews =
        (Integer) request.getAttribute("totalInterviews");

    Integer totalSelected =
        (Integer) request.getAttribute("totalSelected");

    Integer totalRejected =
        (Integer) request.getAttribute("totalRejected");

    if (search == null) {
        search = "";
    }

    if (applicationStatus == null) {
        applicationStatus = "";
    }

    if (interviewStatus == null) {
        interviewStatus = "";
    }

    if (totalApplications == null) {
        totalApplications = 0;
    }

    if (totalInterviews == null) {
        totalInterviews = 0;
    }

    if (totalSelected == null) {
        totalSelected = 0;
    }

    if (totalRejected == null) {
        totalRejected = 0;
    }

    SimpleDateFormat dateFormat =
        new SimpleDateFormat("dd MMM yyyy");

    SimpleDateFormat timeFormat =
        new SimpleDateFormat("hh:mm a");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Placement Tracker</title>

    <!-- GLOBAL CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- PLACEMENT TRACKER CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/placement-tracker.css">

</head>


<body>


<!-- =====================================================
     HEADER
     ===================================================== -->

<!-- =====================================================
     HEADER
     ===================================================== -->

<header class="site-header">

    <div class="header-inner">

        <!-- BRAND -->
        <a href="${pageContext.request.contextPath}/dashboard.jsp"
           class="brand">

            <div class="brand-logo">
                CP
            </div>

            <span class="brand-name">
                CareerPilot
            </span>

        </a>


        <!-- RIGHT NAVIGATION -->
        <nav class="nav-links">

            <a href="${pageContext.request.contextPath}/dashboard.jsp">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/MyProfileServlet">
            My Profile
        </a>

        <a href="${pageContext.request.contextPath}/ApplicationServlet">
            Applications
        </a>

        <a href="${pageContext.request.contextPath}/resume-certificates.jsp">
            Resume &amp; Certificates
        </a>

        <a href="${pageContext.request.contextPath}/InterviewServlet">
            Interview Calendar
        </a>

        <a href="${pageContext.request.contextPath}/PlacementServlet"
           class="active">

            Placement Tracker

        </a>

        <a href="${pageContext.request.contextPath}/logout">
            Logout
        </a>

        </nav>

    </div>

</header>

<!-- =====================================================
     MAIN
     ===================================================== -->

<main class="placement-page">


    <!-- =================================================
         PAGE HEADER
         ================================================= -->

    <section class="placement-heading">

        <div class="page-badge">
            ✦ Placement Tracker
        </div>

        <h1>
            Track Your Placement Journey
        </h1>

        <p>
            Monitor your applications, interviews, and
            placement progress from one place.
        </p>

    </section>


    <!-- =================================================
         ERROR MESSAGE
         ================================================= -->

    <% if (request.getAttribute("error") != null) { %>

        <div class="placement-message error-message">

            <%= request.getAttribute("error") %>

        </div>

    <% } %>


    <!-- =================================================
         SUMMARY CARDS
         ================================================= -->

    <section class="placement-summary">


        <!-- TOTAL APPLICATIONS -->

        <div class="summary-card">

            <div class="summary-icon">
                📄
            </div>

            <div class="summary-content">

                <span class="summary-label">
                    Total Applications
                </span>

                <strong class="summary-number">
                    <%= totalApplications %>
                </strong>

            </div>

        </div>


        <!-- TOTAL INTERVIEWS -->

        <div class="summary-card">

            <div class="summary-icon">
                📅
            </div>

            <div class="summary-content">

                <span class="summary-label">
                    Total Interviews
                </span>

                <strong class="summary-number">
                    <%= totalInterviews %>
                </strong>

            </div>

        </div>


        <!-- SELECTED -->

        <div class="summary-card">

            <div class="summary-icon">
                🏆
            </div>

            <div class="summary-content">

                <span class="summary-label">
                    Selected
                </span>

                <strong class="summary-number">
                    <%= totalSelected %>
                </strong>

            </div>

        </div>


        <!-- REJECTED -->

        <div class="summary-card">

            <div class="summary-icon">
                ❌
            </div>

            <div class="summary-content">

                <span class="summary-label">
                    Rejected
                </span>

                <strong class="summary-number">
                    <%= totalRejected %>
                </strong>

            </div>

        </div>


    </section>


    <!-- =================================================
         SEARCH + FILTERS
         ================================================= -->

    <section class="tracker-filter-card">

        <div class="section-heading">

            <h2>
                Search &amp; Filter
            </h2>

            <p>
                Find a company or filter your placement progress.
            </p>

        </div>


        <form
            action="${pageContext.request.contextPath}/PlacementServlet"
            method="get"
            class="tracker-filter-form">


            <!-- SEARCH -->

            <div class="filter-group search-group">

                <label for="search">
                    Search
                </label>

                <input
                    type="text"
                    id="search"
                    name="search"
                    value="<%= search %>"
                    placeholder="Search company or job role...">

            </div>


            <!-- APPLICATION STATUS -->

            <div class="filter-group">

                <label for="application_status">
                    Application Status
                </label>

                <select
                    id="application_status"
                    name="application_status">

                    <option value=""
                        <%= applicationStatus.isEmpty()
                            ? "selected"
                            : "" %>>

                        All Applications

                    </option>

                    <option value="Applied"
                        <%= "Applied".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Applied

                    </option>

                    <option value="Under Review"
                        <%= "Under Review".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Under Review

                    </option>

                    <option value="Interview"
                        <%= "Interview".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Interview

                    </option>

                    <option value="Selected"
                        <%= "Selected".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Selected

                    </option>

                    <option value="Rejected"
                        <%= "Rejected".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Rejected

                    </option>

                    <option value="Withdrawn"
                        <%= "Withdrawn".equals(applicationStatus)
                            ? "selected"
                            : "" %>>

                        Withdrawn

                    </option>

                </select>

            </div>


            <!-- INTERVIEW STATUS -->

            <div class="filter-group">

                <label for="interview_status">
                    Interview Status
                </label>

                <select
                    id="interview_status"
                    name="interview_status">

                    <option value=""
                        <%= interviewStatus.isEmpty()
                            ? "selected"
                            : "" %>>

                        All Interviews

                    </option>

                    <option value="Scheduled"
                        <%= "Scheduled".equals(interviewStatus)
                            ? "selected"
                            : "" %>>

                        Scheduled

                    </option>

                    <option value="Completed"
                        <%= "Completed".equals(interviewStatus)
                            ? "selected"
                            : "" %>>

                        Completed

                    </option>

                    <option value="Cancelled"
                        <%= "Cancelled".equals(interviewStatus)
                            ? "selected"
                            : "" %>>

                        Cancelled

                    </option>

                </select>

            </div>


            <!-- BUTTONS -->

            <div class="filter-actions">

                <button
                    type="submit"
                    class="filter-btn">

                    🔍 Apply Filters

                </button>

                <a
                    href="${pageContext.request.contextPath}/PlacementServlet"
                    class="clear-filter-btn">

                    Clear

                </a>

            </div>


        </form>

    </section>


    <!-- =================================================
         PLACEMENT TRACKER
         ================================================= -->

    <section class="placement-list-card">


        <div class="section-heading">

            <h2>
                Placement Progress
            </h2>

            <p>
                A complete view of your applications and interviews.
            </p>

        </div>


        <% if (placements == null || placements.isEmpty()) { %>


            <!-- EMPTY STATE -->

            <div class="empty-placement-state">

                <div class="empty-placement-icon">
                    📊
                </div>

                <h3>
                    No placement records found
                </h3>

                <p>
                    Try changing your search or filters,
                    or add a job application first.
                </p>

            </div>


        <% } else { %>


            <!-- TABLE -->

            <div class="placement-table-wrapper">

                <table class="placement-table">


                    <thead>

                        <tr>

                            <th>
                                Company
                            </th>

                            <th>
                                Job Role
                            </th>

                            <th>
                                Applied On
                            </th>

                            <th>
                                Application
                            </th>

                            <th>
                                Interview
                            </th>

                            <th>
                                Overall Stage
                            </th>

                            <th>
                                Actions
                            </th>

                        </tr>

                    </thead>


                    <tbody>


                    <% for (Placement placement : placements) { %>


                        <tr>


                            <!-- COMPANY -->

                            <td>

                                <div class="company-cell">

                                    <strong>
                                        <%= placement.getCompanyName() %>
                                    </strong>

                                    <% if (placement.getJobLink() != null &&
                                           !placement.getJobLink().trim().isEmpty()) { %>

                                        <a
                                            href="<%= placement.getJobLink() %>"
                                            target="_blank"
                                            rel="noopener noreferrer">

                                            View Job →

                                        </a>

                                    <% } %>

                                </div>

                            </td>


                            <!-- JOB ROLE -->

                            <td>

                                <span class="job-role">

                                    <%= placement.getJobRole() %>

                                </span>

                            </td>


                            <!-- APPLICATION DATE -->

                            <td>

                                <% if (placement.getApplicationDate() != null) { %>

                                    <%= dateFormat.format(
                                            placement.getApplicationDate()
                                        ) %>

                                <% } else { %>

                                    —

                                <% } %>

                            </td>


                            <!-- APPLICATION STATUS -->

                            <td>

                                <span class="status-badge application-status">

                                    <%= placement.getApplicationStatus() %>

                                </span>

                            </td>


                            <!-- INTERVIEW -->

                            <td>


                                <% if (placement.getInterviewId() == null) { %>

                                    <span class="no-interview">
                                        No Interview
                                    </span>


                                <% } else { %>


                                    <div class="interview-cell">


                                        <% if (placement.getInterviewDate() != null) { %>

                                            <strong>

                                                <%= dateFormat.format(
                                                        placement.getInterviewDate()
                                                    ) %>

                                            </strong>

                                        <% } %>


                                        <% if (placement.getInterviewTime() != null) { %>

                                            <span>

                                                <%= timeFormat.format(
                                                        placement.getInterviewTime()
                                                    ) %>

                                            </span>

                                        <% } %>


                                        <% if (placement.getInterviewStatus() != null) { %>

                                            <span class="status-badge interview-status">

                                                <%= placement.getInterviewStatus() %>

                                            </span>

                                        <% } %>


                                    </div>


                                <% } %>


                            </td>


                            <!-- OVERALL STAGE -->

                            <td>

                                <span class="stage-badge">

                                    <%= placement.getOverallStage() %>

                                </span>

                            </td>


                            <!-- ACTIONS -->

                            <td>

                                <div class="placement-actions">


                                    <a
                                        href="${pageContext.request.contextPath}/ApplicationServlet?action=edit&id=<%= placement.getApplicationId() %>"
                                        class="small-action-btn edit-action">

                                        Application

                                    </a>


                                    <% if (placement.getInterviewId() != null) { %>


                                        <a
                                            href="${pageContext.request.contextPath}/InterviewServlet?action=edit&id=<%= placement.getInterviewId() %>"
                                            class="small-action-btn interview-action">

                                            Interview

                                        </a>


                                    <% } else { %>


                                        <a
                                            href="${pageContext.request.contextPath}/InterviewServlet"
                                            class="small-action-btn interview-action">

                                            Schedule

                                        </a>


                                    <% } %>


                                </div>

                            </td>


                        </tr>


                    <% } %>


                    </tbody>

                </table>

            </div>


        <% } %>


    </section>


</main>


<!-- =====================================================
     FOOTER
     ===================================================== -->

<footer class="site-footer">

    <div class="footer-inner">


        <div class="footer-brand">

            <div class="brand-logo">
                CP
            </div>

            <div>

                <strong>
                    CareerPilot
                </strong>

                <p>
                    Navigate your career with confidence.
                </p>

            </div>

        </div>


        <div class="footer-bottom">

            © 2026 CareerPilot.
            Built for your career journey.

        </div>


    </div>

</footer>


</body>

</html>