<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%
    String fullName = (String) request.getAttribute("full_name");
    String email = (String) request.getAttribute("email");
    String phone = (String) request.getAttribute("phone");
    String college = (String) request.getAttribute("college");
    String branch = (String) request.getAttribute("branch");
    String cgpa = (String) request.getAttribute("cgpa");
    String skills = (String) request.getAttribute("skills");
    String linkedin = (String) request.getAttribute("linkedin");
    String github = (String) request.getAttribute("github");
    String profileImage = (String) request.getAttribute("profile_image");

    if (profileImage == null || profileImage.trim().isEmpty()) {
        profileImage = "default.png";
    }
%>

<!DOCTYPE html>

<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | My Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/profile-view.css">

</head>


<body>


<!-- ================= NAVBAR ================= -->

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

        <a href="dashboard.jsp">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/MyProfileServlet"
           class="active">
            Profile
        </a>

        <a href="login.jsp">
            Logout
        </a>

    </div>

</nav>


<!-- ================= PROFILE PAGE ================= -->

<main class="profile-view-page">

    <div class="profile-view-container">


        <!-- PAGE HEADER -->

        <div class="profile-view-header">

            <div>

                <div class="profile-view-badge">
                    ✦ My Profile
                </div>

                <h1>
                    Your Career Profile
                </h1>

                <p>
                    View your personal and career information.
                </p>

            </div>


            <!-- UPDATE BUTTON -->

         <a href="${pageContext.request.contextPath}/ProfileServlet"
   class="update-profile-btn">
    ✏ Update Profile
</a>

           
        </div>



        <!-- PROFILE CARD -->

        <div class="profile-view-card">


            <!-- PROFILE PHOTO -->

            <div class="profile-view-left">

                <div class="profile-photo-wrapper">

                    <img
                        src="${pageContext.request.contextPath}/uploads/<%= profileImage %>"
                        alt="Profile Photo"
                        class="profile-view-photo">

                </div>


                <h2>
                    <%= fullName != null && !fullName.trim().isEmpty()
                        ? fullName
                        : "User" %>
                </h2>


                <p class="profile-email">

                    <%= email != null
                        ? email
                        : "" %>

                </p>

            </div>



            <!-- PROFILE INFORMATION -->

            <div class="profile-view-right">


                <div class="profile-info-grid">


                    <!-- PHONE -->

                    <div class="profile-info-item">

                        <span>
                            Phone
                        </span>

                        <strong>

                            <%= phone != null &&
                                !phone.trim().isEmpty()
                                ? phone
                                : "Not added" %>

                        </strong>

                    </div>



                    <!-- COLLEGE -->

                    <div class="profile-info-item">

                        <span>
                            College
                        </span>

                        <strong>

                            <%= college != null &&
                                !college.trim().isEmpty()
                                ? college
                                : "Not added" %>

                        </strong>

                    </div>



                    <!-- BRANCH -->

                    <div class="profile-info-item">

                        <span>
                            Branch
                        </span>

                        <strong>

                            <%= branch != null &&
                                !branch.trim().isEmpty()
                                ? branch
                                : "Not added" %>

                        </strong>

                    </div>



                    <!-- CGPA -->

                    <div class="profile-info-item">

                        <span>
                            CGPA
                        </span>

                        <strong>

                            <%= cgpa != null &&
                                !cgpa.trim().isEmpty()
                                ? cgpa
                                : "Not added" %>

                        </strong>

                    </div>



                    <!-- SKILLS -->

                    <div class="profile-info-item full-width">

                        <span>
                            Skills
                        </span>

                        <strong>

                            <%= skills != null &&
                                !skills.trim().isEmpty()
                                ? skills
                                : "Not added" %>

                        </strong>

                    </div>



                    <!-- LINKEDIN -->

                    <div class="profile-info-item">

                        <span>
                            LinkedIn
                        </span>

                        <%
                            if (linkedin != null &&
                                !linkedin.trim().isEmpty()) {
                        %>

                            <a href="<%= linkedin %>"
                               target="_blank"
                               rel="noopener noreferrer">

                                View LinkedIn

                            </a>

                        <%
                            } else {
                        %>

                            <strong>
                                Not added
                            </strong>

                        <%
                            }
                        %>

                    </div>



                    <!-- GITHUB -->

                    <div class="profile-info-item">

                        <span>
                            GitHub
                        </span>

                        <%
                            if (github != null &&
                                !github.trim().isEmpty()) {
                        %>

                            <a href="<%= github %>"
                               target="_blank"
                               rel="noopener noreferrer">

                                View GitHub

                            </a>

                        <%
                            } else {
                        %>

                            <strong>
                                Not added
                            </strong>

                        <%
                            }
                        %>

                    </div>


                </div>

            </div>

        </div>


    </div>

</main>


<!-- ================= FOOTER ================= -->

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