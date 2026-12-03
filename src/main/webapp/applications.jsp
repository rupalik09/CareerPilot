<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.careerpilot.controller.ApplicationServlet.Application"%>

<%
    List<Application> applications =
        (List<Application>) request.getAttribute("applications");

    Application editApplication =
        (Application) request.getAttribute("editApplication");

    boolean editMode =
        editApplication != null;

    SimpleDateFormat dateFormat =
        new SimpleDateFormat("yyyy-MM-dd");
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Applications</title>

    <!-- YOUR EXISTING GLOBAL CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- APPLICATION PAGE CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/applications.css">

</head>

<body>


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


        <!-- NAVIGATION -->
        <nav class="nav-links">

            <a href="${pageContext.request.contextPath}/dashboard.jsp">
                Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/MyProfileServlet">
                My Profile
            </a>

            <a href="${pageContext.request.contextPath}/ApplicationServlet"
               class="active">
                Applications
            </a>

            <a href="${pageContext.request.contextPath}/logout">
                Logout
            </a>

        </nav>

    </div>

</header>


<!-- =====================================================
     APPLICATIONS PAGE
     ===================================================== -->

<main class="applications-page">


    <!-- =================================================
         PAGE HEADER
         ================================================= -->

    <section class="applications-heading">

        <div class="page-badge">
            ✦ Career Applications
        </div>

        <h1>
            My Applications
        </h1>

        <p>
            Track your job applications and keep your
            career journey organized.
        </p>

    </section>



    <!-- =================================================
         ERROR
         ================================================= -->

    <% if (request.getAttribute("error") != null) { %>

        <div class="error-message">

            <%= request.getAttribute("error") %>

        </div>

    <% } %>



    <!-- =================================================
         ADD / EDIT APPLICATION
         ================================================= -->

    <section class="application-form-card">


        <div class="section-heading">

            <h2>

                <%= editMode
                    ? "Edit Application"
                    : "Add New Application" %>

            </h2>

            <p>

                <%= editMode
                    ? "Update the details of your job application."
                    : "Add the details of a job you have applied for." %>

            </p>

        </div>



        <form
            action="${pageContext.request.contextPath}/ApplicationServlet"
            method="post">


            <!-- EDIT ID -->

            <% if (editMode) { %>

                <input
                    type="hidden"
                    name="application_id"
                    value="<%= editApplication.getApplicationId() %>">

            <% } %>



            <!-- =================================================
                 COMPANY + JOB ROLE
                 ================================================= -->

            <div class="form-grid">


                <div class="form-group">

                    <label for="company_name">
                        Company Name *
                    </label>

                    <input
                        type="text"
                        id="company_name"
                        name="company_name"
                        placeholder="e.g. Google"
                        required
                        value="<%= editMode
                            ? (editApplication.getCompanyName() == null
                                ? ""
                                : editApplication.getCompanyName())
                            : "" %>">

                </div>



                <div class="form-group">

                    <label for="job_role">
                        Job Role *
                    </label>

                    <input
                        type="text"
                        id="job_role"
                        name="job_role"
                        placeholder="e.g. Software Developer"
                        required
                        value="<%= editMode
                            ? (editApplication.getJobRole() == null
                                ? ""
                                : editApplication.getJobRole())
                            : "" %>">

                </div>

            </div>



            <!-- =================================================
                 DATE + STATUS
                 ================================================= -->

            <div class="form-grid">


                <div class="form-group">

                    <label for="application_date">
                        Application Date *
                    </label>

                    <input
                        type="date"
                        id="application_date"
                        name="application_date"
                        required
                        value="<%= editMode &&
                                  editApplication.getApplicationDate() != null
                            ? dateFormat.format(
                                editApplication.getApplicationDate()
                              )
                            : "" %>">

                </div>



                <div class="form-group">

                    <label for="status">
                        Status
                    </label>

                    <select
                        id="status"
                        name="status">

                        <option value="Applied"
                            <%= editMode &&
                                "Applied".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Applied
                        </option>

                        <option value="Under Review"
                            <%= editMode &&
                                "Under Review".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Under Review
                        </option>

                        <option value="Interview"
                            <%= editMode &&
                                "Interview".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Interview
                        </option>

                        <option value="Selected"
                            <%= editMode &&
                                "Selected".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Selected
                        </option>

                        <option value="Rejected"
                            <%= editMode &&
                                "Rejected".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Rejected
                        </option>

                        <option value="Withdrawn"
                            <%= editMode &&
                                "Withdrawn".equals(editApplication.getStatus())
                                ? "selected"
                                : "" %>>
                            Withdrawn
                        </option>

                    </select>

                </div>

            </div>



            <!-- =================================================
                 JOB LINK
                 ================================================= -->

            <div class="form-group">

                <label for="job_link">
                    Job Link
                </label>

                <input
                    type="url"
                    id="job_link"
                    name="job_link"
                    placeholder="https://company.com/job"
                    value="<%= editMode &&
                              editApplication.getJobLink() != null
                        ? editApplication.getJobLink()
                        : "" %>">

            </div>



            <!-- =================================================
                 NOTES
                 ================================================= -->

            <div class="form-group">

                <label for="notes">
                    Notes
                </label>

                <textarea
                    id="notes"
                    name="notes"
                    rows="5"
                    placeholder="Add any notes about this application..."><%= editMode &&
                    editApplication.getNotes() != null
                    ? editApplication.getNotes()
                    : "" %></textarea>

            </div>



            <!-- =================================================
                 BUTTONS
                 ================================================= -->

            <div class="form-actions">

                <% if (editMode) { %>

                    <a
                        href="${pageContext.request.contextPath}/ApplicationServlet"
                        class="cancel-btn">
                        Cancel
                    </a>

                    <button
                        type="submit"
                        class="save-btn">
                        Update Application →
                    </button>

                <% } else { %>

                    <button
                        type="submit"
                        class="save-btn">
                        Add Application →
                    </button>

                <% } %>

            </div>

        </form>

    </section>



    <!-- =================================================
         APPLICATION LIST
         ================================================= -->

    <section class="applications-list-card">


        <div class="section-heading">

            <h2>
                My Applications
            </h2>

            <p>
                Your previously added applications.
            </p>

        </div>



        <% if (applications == null || applications.isEmpty()) { %>


            <div class="empty-state">

                <div class="empty-icon">
                    📋
                </div>

                <h3>
                    No applications yet
                </h3>

                <p>
                    Add your first job application using
                    the form above.
                </p>

            </div>


        <% } else { %>


            <div class="table-wrapper">

                <table class="applications-table">

                    <thead>

                        <tr>

                            <th>Company</th>
                            <th>Job Role</th>
                            <th>Applied On</th>
                            <th>Status</th>
                            <th>Job Link</th>
                            <th>Notes</th>
                            <th>Actions</th>

                        </tr>

                    </thead>


                    <tbody>

                    <% for (Application app : applications) { %>

                        <tr>

                            <td>
                                <strong>
                                    <%= app.getCompanyName() %>
                                </strong>
                            </td>


                            <td>
                                <%= app.getJobRole() %>
                            </td>


                            <td>
                                <%= app.getApplicationDate() %>
                            </td>


                            <td>

                                <span class="status-badge">
                                    <%= app.getStatus() %>
                                </span>

                            </td>


                            <td>

                                <% if (app.getJobLink() != null &&
                                       !app.getJobLink().trim().isEmpty()) { %>

                                    <a
                                        href="<%= app.getJobLink() %>"
                                        target="_blank"
                                        rel="noopener noreferrer"
                                        class="job-link">
                                        View Job →
                                    </a>

                                <% } else { %>

                                    <span class="no-data">
                                        —
                                    </span>

                                <% } %>

                            </td>


                            <td>

                                <% if (app.getNotes() != null &&
                                       !app.getNotes().trim().isEmpty()) { %>

                                    <span class="notes-text">
                                        <%= app.getNotes() %>
                                    </span>

                                <% } else { %>

                                    <span class="no-data">
                                        —
                                    </span>

                                <% } %>

                            </td>


                            <td>

                                <div class="action-buttons">

                                    <a
                                        href="${pageContext.request.contextPath}/ApplicationServlet?action=edit&id=<%= app.getApplicationId() %>"
                                        class="edit-btn">
                                        Edit
                                    </a>


                                    <form
                                        action="${pageContext.request.contextPath}/ApplicationServlet"
                                        method="post"
                                        onsubmit="return confirm('Are you sure you want to delete this application?');">

                                        <input
                                            type="hidden"
                                            name="action"
                                            value="delete">

                                        <input
                                            type="hidden"
                                            name="application_id"
                                            value="<%= app.getApplicationId() %>">

                                        <button
                                            type="submit"
                                            class="delete-btn">
                                            Delete
                                        </button>

                                    </form>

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