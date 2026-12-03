<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.careerpilot.controller.WishlistServlet.WishlistCompany"%>

<%
List<WishlistCompany> companies =
        (List<WishlistCompany>) request.getAttribute("companies");

WishlistCompany editCompany =
        (WishlistCompany) request.getAttribute("editCompany");

boolean editMode =
        editCompany != null;

String search =
        (String) request.getAttribute("search");

if (search == null) {
    search = "";
}

String priority =
        (String) request.getAttribute("priority");

if (priority == null) {
    priority = "";
}
%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Wishlist Companies</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/wishlist.css">

</head>

<body>


<!-- =====================================================
     HEADER
     ===================================================== -->

<header class="top-navbar">

    <div class="navbar-container">

        <!-- Logo -->
        <a href="${pageContext.request.contextPath}/DashboardServlet"
           class="navbar-brand">

            <div class="brand-logo">
                CP
            </div>

            <span class="brand-name">
                CareerPilot
            </span>

        </a>

        <!-- Navigation -->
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
     MAIN
     ===================================================== -->

<main class="wishlist-page">


    <!-- PAGE HEADER -->

    <section class="wishlist-heading">

        <div class="page-badge">
            ⭐ Wishlist Companies
        </div>

        <h1>
            Companies I Want to Work For
        </h1>

        <p>
            Save companies you are interested in and keep track
            of future career opportunities.
        </p>

    </section>


    <!-- ERROR -->

    <% if (request.getAttribute("error") != null) { %>

        <div class="error-message">
            <%= request.getAttribute("error") %>
        </div>

    <% } %>


    <!-- =================================================
         ADD / EDIT FORM
         ================================================= -->

    <section class="wishlist-form-card">

        <div class="section-heading">

            <h2>

                <%= editMode
                    ? "Edit Wishlist Company"
                    : "Add Company to Wishlist" %>

            </h2>

            <p>

                <%= editMode
                    ? "Update the company details."
                    : "Save a company you would like to work for." %>

            </p>

        </div>


        <form
            action="${pageContext.request.contextPath}/WishlistServlet"
            method="post">


            <% if (editMode) { %>

                <input
                    type="hidden"
                    name="wishlist_id"
                    value="<%= editCompany.getWishlistId() %>">

            <% } %>


            <!-- COMPANY + ROLE -->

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
                        value="<%= editMode &&
                            editCompany.getCompanyName() != null
                            ? editCompany.getCompanyName()
                            : "" %>">

                </div>


                <div class="form-group">

                    <label for="target_role">
                        Target Role
                    </label>

                    <input
                        type="text"
                        id="target_role"
                        name="target_role"
                        placeholder="e.g. Software Developer"
                        value="<%= editMode &&
                            editCompany.getTargetRole() != null
                            ? editCompany.getTargetRole()
                            : "" %>">

                </div>

            </div>


            <!-- WEBSITE + PRIORITY -->

            <div class="form-grid">

                <div class="form-group">

                    <label for="company_website">
                        Company Website
                    </label>

                    <input
                        type="url"
                        id="company_website"
                        name="company_website"
                        placeholder="https://company.com"
                        value="<%= editMode &&
                            editCompany.getCompanyWebsite() != null
                            ? editCompany.getCompanyWebsite()
                            : "" %>">

                </div>


                <div class="form-group">

                    <label for="priority">
                        Priority
                    </label>

                    <select
                        id="priority"
                        name="priority">

                        <option value="High"
                            <%= editMode &&
                                "High".equals(editCompany.getPriority())
                                ? "selected"
                                : "" %>>
                            High
                        </option>

                        <option value="Medium"
                            <%= !editMode ||
                                "Medium".equals(editCompany.getPriority())
                                ? "selected"
                                : "" %>>
                            Medium
                        </option>

                        <option value="Low"
                            <%= editMode &&
                                "Low".equals(editCompany.getPriority())
                                ? "selected"
                                : "" %>>
                            Low
                        </option>

                    </select>

                </div>

            </div>


            <!-- NOTES -->

            <div class="form-group">

                <label for="notes">
                    Notes
                </label>

                <textarea
                    id="notes"
                    name="notes"
                    rows="4"
                    placeholder="Why are you interested in this company?"><%= editMode &&
                    editCompany.getNotes() != null
                    ? editCompany.getNotes()
                    : "" %></textarea>

            </div>


            <!-- BUTTONS -->

            <div class="form-actions">

                <% if (editMode) { %>

                    <a
                        href="${pageContext.request.contextPath}/WishlistServlet"
                        class="cancel-btn">
                        Cancel
                    </a>

                    <button
                        type="submit"
                        class="save-btn">
                        Update Company →
                    </button>

                <% } else { %>

                    <button
                        type="submit"
                        class="save-btn">
                        Add to Wishlist →
                    </button>

                <% } %>

            </div>

        </form>

    </section>


    <!-- =================================================
         SEARCH + FILTER
         ================================================= -->

    <section class="wishlist-search-card">

        <div class="section-heading">

            <h2>
                Search Wishlist
            </h2>

            <p>
                Find a company or filter by priority.
            </p>

        </div>


        <form
            action="${pageContext.request.contextPath}/WishlistServlet"
            method="get"
            class="search-form">

            <input
                type="text"
                name="search"
                placeholder="Search company or role..."
                value="<%= search %>">


            <select name="priority">

                <option value="">
                    All Priorities
                </option>

                <option value="High"
                    <%= "High".equals(priority)
                        ? "selected"
                        : "" %>>
                    High
                </option>

                <option value="Medium"
                    <%= "Medium".equals(priority)
                        ? "selected"
                        : "" %>>
                    Medium
                </option>

                <option value="Low"
                    <%= "Low".equals(priority)
                        ? "selected"
                        : "" %>>
                    Low
                </option>

            </select>


            <button type="submit"
                    class="search-btn">
                Search
            </button>


            <a
                href="${pageContext.request.contextPath}/WishlistServlet"
                class="clear-btn">
                Clear
            </a>

        </form>

    </section>


    <!-- =================================================
         COMPANY LIST
         ================================================= -->

    <section class="wishlist-list-card">

        <div class="section-heading">

            <h2>
                My Wishlist
            </h2>

            <p>
                Companies you are interested in.
            </p>

        </div>


        <% if (companies == null || companies.isEmpty()) { %>

            <div class="empty-state">

                <div class="empty-icon">
                    ⭐
                </div>

                <h3>
                    No wishlist companies yet
                </h3>

                <p>
                    Add your first company using the form above.
                </p>

            </div>

        <% } else { %>


            <div class="wishlist-grid">

                <% for (WishlistCompany company : companies) { %>

                    <div class="company-card">


                        <div class="company-card-top">

                            <div>

                                <h3>
                                    <%= company.getCompanyName() %>
                                </h3>

                                <% if (company.getTargetRole() != null &&
                                       !company.getTargetRole().trim().isEmpty()) { %>

                                    <p class="target-role">
                                        <%= company.getTargetRole() %>
                                    </p>

                                <% } %>

                            </div>


                            <span class="priority-badge
                                priority-<%= company.getPriority().toLowerCase() %>">

                                <%= company.getPriority() %>

                            </span>

                        </div>


                        <% if (company.getNotes() != null &&
                               !company.getNotes().trim().isEmpty()) { %>

                            <p class="company-notes">
                                <%= company.getNotes() %>
                            </p>

                        <% } %>


                        <div class="company-card-bottom">


                            <% if (company.getCompanyWebsite() != null &&
                                   !company.getCompanyWebsite().trim().isEmpty()) { %>

                                <a
                                    href="<%= company.getCompanyWebsite() %>"
                                    target="_blank"
                                    rel="noopener noreferrer"
                                    class="website-link">

                                    Visit Website →

                                </a>

                            <% } else { %>

                                <span class="no-data">
                                    No website
                                </span>

                            <% } %>


                            <div class="action-buttons">

                                <a
                                    href="${pageContext.request.contextPath}/WishlistServlet?action=edit&id=<%= company.getWishlistId() %>"
                                    class="edit-btn">

                                    Edit

                                </a>


                                <form
                                    action="${pageContext.request.contextPath}/WishlistServlet"
                                    method="post"
                                    onsubmit="return confirm('Are you sure you want to remove this company from your wishlist?');">

                                    <input
                                        type="hidden"
                                        name="action"
                                        value="delete">

                                    <input
                                        type="hidden"
                                        name="wishlist_id"
                                        value="<%= company.getWishlistId() %>">

                                    <button
                                        type="submit"
                                        class="delete-btn">

                                        Delete

                                    </button>

                                </form>

                            </div>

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