<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%
    // Get logged-in user's name
    String fullName =
            (String) session.getAttribute("full_name");
%>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/dashboard.css">

</head>


<body>


<!-- ================================================= -->
<!-- NAVBAR -->
<!-- ================================================= -->

<nav class="navbar">

    <div class="brand">

        <div class="brand-logo">
            CP
        </div>

        <span>
            CareerPilot
        </span>

    </div>


    <div class="nav-links">

        <a href="${pageContext.request.contextPath}/dashboard.jsp"
           class="active">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/MyProfileServlet">
            Profile
        </a>

        <a href="${pageContext.request.contextPath}/login.jsp">
            Logout
        </a>

    </div>

</nav>



<!-- ================================================= -->
<!-- DASHBOARD -->
<!-- ================================================= -->

<main class="dashboard-page">

    <div class="dashboard-container">


        <!-- ================================================= -->
        <!-- WELCOME -->
        <!-- ================================================= -->

        <div class="dashboard-welcome">

            <div>

                <div class="dashboard-badge">
                    ✦ Career Dashboard
                </div>


                <h1>

                    Welcome,

                    <span>
                        <%= fullName != null
                                ? fullName
                                : "User" %>
                    </span>

                    👋

                </h1>


                <p>
                    Your career journey starts here.
                    Manage everything from one place.
                </p>

            </div>

        </div>



        <!-- ================================================= -->
        <!-- DASHBOARD CARDS -->
        <!-- ================================================= -->

        <div class="dashboard-grid">


            <!-- ================= PROFILE ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    👤
                </div>

                <h3>
                    My Profile
                </h3>

                <p>
                    View and update your career profile.
                </p>

                <a href="${pageContext.request.contextPath}/MyProfileServlet">
                    View Profile →
                </a>

            </div>



            <!-- ================= APPLICATIONS ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    💼
                </div>

                <h3>
                    Applications
                </h3>

                <p>
                    Track your job applications.
                </p>

                <a href="${pageContext.request.contextPath}/ApplicationServlet">
                    View Applications →
                </a>

            </div>



            <!-- ================= INTERVIEWS ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    📅
                </div>

                <h3>
                    Interviews
                </h3>

                <p>
                    Keep track of your upcoming interviews.
                </p>

                <a href="${pageContext.request.contextPath}/InterviewServlet">
                    View Interviews →
                </a>

            </div>



            <!-- ================= RESUMES ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    📄
                </div>

                <h3>
                    Resumes & Certificates
                </h3>

                <p>
                    Manage your resumes and certificates
                    in one place.
                </p>

                <a href="${pageContext.request.contextPath}/resume-certificates.jsp">
                    View Documents →
                </a>

            </div>



            <!-- ================= PLACEMENT TRACKER ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    🎯
                </div>

                <h3>
                    Placement Tracker
                </h3>

                <p>
                    Track your placement progress,
                    company status and career journey.
                </p>

                <a href="${pageContext.request.contextPath}/PlacementServlet">
                    View Placement Tracker →
                </a>

            </div>



            <!-- ================= WISHLIST ================= -->

            <div class="dashboard-card">

                <div class="dashboard-card-icon">
                    ⭐
                </div>

                <h3>
                    Wishlist Companies
                </h3>

                <p>
                    Save companies you want to work for
                    and keep track of future opportunities.
                </p>

                <a href="${pageContext.request.contextPath}/WishlistServlet">
                    View Wishlist →
                </a>

            </div>


        </div>


    </div>

</main>



<!-- ================================================= -->
<!-- FOOTER -->
<!-- ================================================= -->

<footer>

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

</footer>


</body>

</html>