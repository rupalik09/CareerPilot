<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.careerpilot.controller.InterviewServlet" %>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        CareerPilot | Interview Calendar
    </title>

    <!-- GLOBAL CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- PAGE CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/interview-calendar.css">

</head>


<body>


<!-- =====================================================
     NAVBAR
     ===================================================== -->

<header class="navbar">

    <div class="navbar-inner">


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


        <!-- NAVIGATION -->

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

            <a href="${pageContext.request.contextPath}/InterviewServlet"
               class="active">

                Interview Calendar

            </a>

            <a href="${pageContext.request.contextPath}/logout">
                Logout
            </a>

        </nav>

    </div>

</header>


<!-- =====================================================
     MAIN PAGE
     ===================================================== -->

<main class="interview-page">


    <!-- =================================================
         PAGE HEADER
         ================================================= -->

    <section class="interview-heading">

        <div class="page-badge">
            ✦ Interview Calendar
        </div>

        <h1>
            Interview Calendar
        </h1>

        <p>
            Keep track of your upcoming interviews,
            schedules, and interview details in one place.
        </p>

    </section>


    <!-- =================================================
         ERROR MESSAGE
         ================================================= -->

    <% if (request.getAttribute("error") != null) { %>

        <div class="interview-message error-message">

            <%= request.getAttribute("error") %>

        </div>

    <% } %>


    <!-- =================================================
         SUCCESS MESSAGE
         ================================================= -->

    <% if (request.getAttribute("success") != null) { %>

        <div class="interview-message success-message">

            <%= request.getAttribute("success") %>

        </div>

    <% } %>


    <!-- =================================================
         GET DATA
         ================================================= -->

    <%
        InterviewServlet.Interview editInterview =
            (InterviewServlet.Interview)
            request.getAttribute("editInterview");


        List<InterviewServlet.Application> applications =
            (List<InterviewServlet.Application>)
            request.getAttribute("applications");


        List<InterviewServlet.Interview> interviews =
            (List<InterviewServlet.Interview>)
            request.getAttribute("interviews");
    %>


    <!-- =================================================
         SCHEDULE / EDIT INTERVIEW
         ================================================= -->

    <section class="interview-card">


        <!-- CARD HEADER -->

        <div class="card-header">

            <div class="calendar-icon">
                📅
            </div>

            <div>

                <h2>

                    <%= editInterview != null
                        ? "Edit Interview"
                        : "Schedule Interview" %>

                </h2>

                <p>

                    <%= editInterview != null
                        ? "Update your interview details."
                        : "Add an interview for one of your job applications." %>

                </p>

            </div>

        </div>


        <!-- FORM -->

        <form
            action="${pageContext.request.contextPath}/InterviewServlet"
            method="post"
            class="interview-form">


            <!-- ACTION -->

            <input
                type="hidden"
                name="action"
                value="<%= editInterview != null
                        ? "update"
                        : "add" %>">


            <!-- INTERVIEW ID FOR EDIT -->

            <% if (editInterview != null) { %>

                <input
                    type="hidden"
                    name="interview_id"
                    value="<%= editInterview.getInterviewId() %>">

            <% } %>


            <!-- =================================================
                 APPLICATION
                 ================================================= -->

            <div class="form-group">

                <label for="applicationId">

                    Application *

                </label>


                <select
                    id="applicationId"
                    name="application_id"
                    required>

                    <option value="">
                        Select Application
                    </option>


                    <%
                        if (applications != null) {

                            for (
                                InterviewServlet.Application app
                                : applications
                            ) {

                                boolean selected =
                                    editInterview != null &&
                                    editInterview.getApplicationId()
                                    == app.getApplicationId();
                    %>


                        <option
                            value="<%= app.getApplicationId() %>"
                            <%= selected ? "selected" : "" %>>

                            <%= app.getCompanyName() %>
                            -
                            <%= app.getJobRole() %>

                        </option>


                    <%
                            }
                        }
                    %>

                </select>

            </div>


            <!-- =================================================
                 DATE
                 ================================================= -->

            <div class="form-group">

                <label for="interviewDate">

                    Interview Date *

                </label>


                <input
                    type="date"
                    id="interviewDate"
                    name="interview_date"
                    value="<%= editInterview != null &&
                               editInterview.getInterviewDate() != null
                               ? editInterview.getInterviewDate().toString()
                               : "" %>"
                    required>

            </div>


            <!-- =================================================
                 TIME
                 ================================================= -->

            <div class="form-group">

                <label for="interviewTime">

                    Interview Time *

                </label>


                <input
                    type="time"
                    id="interviewTime"
                    name="interview_time"
                    value="<%= editInterview != null &&
                               editInterview.getInterviewTime() != null
                               ? editInterview.getInterviewTime().toString().substring(0, 5)
                               : "" %>"
                    required>

            </div>


            <!-- =================================================
                 MODE
                 ================================================= -->

            <div class="form-group">

                <label for="interviewMode">

                    Interview Mode *

                </label>


                <select
                    id="interviewMode"
                    name="interview_mode"
                    required>


                    <option
                        value="Online"
                        <%= editInterview != null &&
                            "Online".equals(
                                editInterview.getInterviewMode()
                            )
                            ? "selected"
                            : "" %>>

                        Online

                    </option>


                    <option
                        value="Offline"
                        <%= editInterview != null &&
                            "Offline".equals(
                                editInterview.getInterviewMode()
                            )
                            ? "selected"
                            : "" %>>

                        Offline

                    </option>


                    <option
                        value="Hybrid"
                        <%= editInterview != null &&
                            "Hybrid".equals(
                                editInterview.getInterviewMode()
                            )
                            ? "selected"
                            : "" %>>

                        Hybrid

                    </option>


                </select>

            </div>


            <!-- =================================================
                 LOCATION
                 ================================================= -->

            <div class="form-group full-width">

                <label for="interviewLocation">

                    Location / Meeting Link

                </label>


                <input
                    type="text"
                    id="interviewLocation"
                    name="interview_location"
                    value="<%= editInterview != null &&
                               editInterview.getInterviewLocation() != null
                               ? editInterview.getInterviewLocation()
                               : "" %>"
                    placeholder="Office address or meeting link">

            </div>


            <!-- =================================================
                 STATUS
                 ================================================= -->

            <div class="form-group">

                <label for="status">

                    Status

                </label>


                <select
                    id="status"
                    name="status">


                    <option
                        value="Scheduled"
                        <%= editInterview == null ||
                            "Scheduled".equals(
                                editInterview.getStatus()
                            )
                            ? "selected"
                            : "" %>>

                        Scheduled

                    </option>


                    <option
                        value="Completed"
                        <%= editInterview != null &&
                            "Completed".equals(
                                editInterview.getStatus()
                            )
                            ? "selected"
                            : "" %>>

                        Completed

                    </option>


                    <option
                        value="Cancelled"
                        <%= editInterview != null &&
                            "Cancelled".equals(
                                editInterview.getStatus()
                            )
                            ? "selected"
                            : "" %>>

                        Cancelled

                    </option>


                </select>

            </div>


            <!-- =================================================
                 NOTES
                 ================================================= -->

            <div class="form-group full-width">

                <label for="interviewNotes">

                    Notes

                </label>


                <textarea
                    id="interviewNotes"
                    name="notes"
                    rows="4"
                    placeholder="Add interview preparation notes..."><%= editInterview != null &&
                    editInterview.getNotes() != null
                    ? editInterview.getNotes()
                    : "" %></textarea>

            </div>


            <!-- =================================================
                 BUTTON
                 ================================================= -->

            <div class="form-submit">


                <button
                    type="submit"
                    class="primary-btn">


                    <%= editInterview != null
                        ? "Update Interview"
                        : "+ Schedule Interview" %>


                </button>


                <% if (editInterview != null) { %>


                    <a
                        href="${pageContext.request.contextPath}/InterviewServlet"
                        class="cancel-btn">

                        Cancel

                    </a>


                <% } %>


            </div>


        </form>

    </section>


    <!-- =====================================================
         INTERVIEW LIST
         ===================================================== -->

    <section class="interview-card">


        <!-- CARD HEADER -->

        <div class="card-header">

            <div class="calendar-icon">
                🗓️
            </div>

            <div>

                <h2>
                    My Interviews
                </h2>

                <p>
                    View and manage your scheduled interviews.
                </p>

            </div>

        </div>


        <!-- =================================================
             EMPTY STATE
             ================================================= -->

        <% if (interviews == null ||
               interviews.isEmpty()) { %>


            <div class="empty-interviews">


                <div class="empty-icon">
                    📅
                </div>


                <h3>
                    No interviews scheduled
                </h3>


                <p>
                    Your upcoming interviews will appear here
                    once you schedule one.
                </p>


            </div>


        <% } else { %>


            <!-- =================================================
                 INTERVIEW LIST
                 ================================================= -->

            <div class="interview-list">


                <% for (
                    InterviewServlet.Interview interview
                    : interviews
                ) { %>


                    <div class="interview-item">


                        <!-- DATE -->

                        <div class="interview-date">


                            <div class="date-day">

                                <%= interview.getInterviewDate() %>

                            </div>


                            <div class="date-time">

                                <%= interview.getInterviewTime() %>

                            </div>


                        </div>


                        <!-- DETAILS -->

                        <div class="interview-details">


                            <h3>

                                <%= interview.getCompanyName() %>

                            </h3>


                            <p>

                                <strong>

                                    <%= interview.getJobRole() %>

                                </strong>

                            </p>


                            <span>

                                📍
                                <%= interview.getInterviewMode() %>


                                <% if (
                                    interview.getInterviewLocation()
                                    != null &&
                                    !interview.getInterviewLocation()
                                    .trim().isEmpty()
                                ) { %>

                                    ·
                                    <%= interview.getInterviewLocation() %>

                                <% } %>

                            </span>


                            <% if (
                                interview.getNotes() != null &&
                                !interview.getNotes().trim().isEmpty()
                            ) { %>


                                <small>

                                    <%= interview.getNotes() %>

                                </small>


                            <% } %>


                        </div>


                        <!-- STATUS -->

                        <div class="interview-status">


                            <span class="status-badge">

                                <%= interview.getStatus() %>

                            </span>


                        </div>


                        <!-- ACTIONS -->

                        <div class="interview-actions">


                            <!-- EDIT -->

                            <a
                                href="${pageContext.request.contextPath}/InterviewServlet?action=edit&id=<%= interview.getInterviewId() %>"
                                class="edit-btn">

                                Edit

                            </a>


                            <!-- DELETE -->

                            <form
                                action="${pageContext.request.contextPath}/InterviewServlet"
                                method="post"
                                onsubmit="return confirm('Are you sure you want to delete this interview?');">


                                <input
                                    type="hidden"
                                    name="action"
                                    value="delete">


                                <input
                                    type="hidden"
                                    name="interview_id"
                                    value="<%= interview.getInterviewId() %>">


                                <button
                                    type="submit"
                                    class="delete-btn">

                                    Delete

                                </button>


                            </form>


                        </div>


                    </div>


                <% } %>


            </div>


        <% } %>


    </section>


</main>


<!-- =====================================================
     FOOTER
     ===================================================== -->

<footer>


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