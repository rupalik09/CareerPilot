<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>
        CareerPilot | Resume & Certificates
    </title>

    <!-- GLOBAL CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- PAGE CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/resume-certificates.css">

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

        <a href="${pageContext.request.contextPath}/resume-certificates.jsp"
           class="active">
            Resume &amp; Certificates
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

<main class="documents-page">


    <!-- =================================================
         PAGE HEADER
         ================================================= -->

    <section class="documents-heading">


        <div class="page-badge">
            ✦ Career Documents
        </div>


        <h1>
            Resume &amp; Certificates
        </h1>


        <p>
            Keep your resume and professional certificates
            organized in one place.
        </p>


    </section>



    <!-- =================================================
         ERROR MESSAGE
         ================================================= -->

    <% if (request.getAttribute("error") != null) { %>

        <div class="document-message error-message">

            <%= request.getAttribute("error") %>

        </div>

    <% } %>



    <!-- =================================================
         SUCCESS MESSAGE
         ================================================= -->

    <% if (request.getAttribute("success") != null) { %>

        <div class="document-message success-message">

            <%= request.getAttribute("success") %>

        </div>

    <% } %>



    <!-- =================================================
         GET CURRENT RESUME
         ================================================= -->

    <%
        Map resume =
            (Map) request.getAttribute("resume");
    %>



    <!-- =================================================
         RESUME SECTION
         ================================================= -->

    <section class="document-card resume-card">


        <!-- CARD HEADER -->

        <div class="document-card-header">


            <div class="document-icon resume-icon">
                📄
            </div>


            <div>

                <h2>
                    My Resume
                </h2>

                <p>
                    Keep your latest resume ready for applications.
                </p>

            </div>


        </div>



        <!-- =================================================
             CURRENT RESUME
             ================================================= -->

        <% if (resume != null) { %>


            <div class="current-document">


                <!-- FILE INFORMATION -->

                <div class="file-info">


                    <div class="file-icon">
                        PDF
                    </div>


                    <div class="file-details">

                        <strong>
                            <%= resume.get("file_name") %>
                        </strong>

                        <span>
                            Uploaded on
                            <%= resume.get("uploaded_at") %>
                        </span>

                    </div>


                </div>



                <!-- =================================================
                     RESUME ACTIONS
                     ================================================= -->

                <div class="document-actions">


                    <!-- VIEW RESUME -->

                    <a
                        href="${pageContext.request.contextPath}/ResumeCertificateServlet?action=viewResume"
                        target="_blank"
                        class="view-btn">

                        View

                    </a>



                    <!-- DOWNLOAD RESUME -->

                    <a
                        href="${pageContext.request.contextPath}/ResumeCertificateServlet?action=downloadResume"
                        class="download-btn">

                        Download

                    </a>



                    <!-- REPLACE RESUME -->

                    <a
                        href="${pageContext.request.contextPath}/resume-certificates.jsp?replace=resume"
                        class="replace-btn">

                        Replace

                    </a>



                    <!-- DELETE RESUME -->

                    <form
                        action="${pageContext.request.contextPath}/ResumeCertificateServlet"
                        method="post"
                        onsubmit="return confirm('Are you sure you want to delete your resume?');">


                        <input
                            type="hidden"
                            name="action"
                            value="deleteResume">


                        <button
                            type="submit"
                            class="delete-btn">

                            Delete

                        </button>


                    </form>


                </div>


            </div>


        <% } else { %>


            <!-- =================================================
                 NO RESUME
                 ================================================= -->

            <div class="empty-document">


                <div class="empty-document-icon">
                    📄
                </div>


                <h3>
                    No resume uploaded
                </h3>


                <p>
                    Upload your latest resume to keep it
                    available for job applications.
                </p>


            </div>


        <% } %>



        <!-- =================================================
             RESUME UPLOAD / REPLACE
             ================================================= -->

        <div class="upload-section">


            <h3>

                <%= resume != null
                    ? "Replace Resume"
                    : "Upload Resume" %>

            </h3>


            <p>
                PDF files only. Maximum size: 5 MB.
            </p>



            <form
                action="${pageContext.request.contextPath}/ResumeCertificateServlet"
                method="post"
                enctype="multipart/form-data"
                class="upload-form">


                <input
                    type="hidden"
                    name="action"
                    value="uploadResume">


                <!-- FILE LABEL -->

                <label
                    for="resumeFile"
                    class="file-input-label">

                    Choose Resume

                </label>


                <!-- FILE INPUT -->

                <input
                    type="file"
                    id="resumeFile"
                    name="resumeFile"
                    accept=".pdf,application/pdf"
                    required>


                <!-- UPLOAD BUTTON -->

                <button
                    type="submit"
                    class="upload-btn">

                    <%= resume != null
                        ? "Replace Resume →"
                        : "Upload Resume →" %>

                </button>


            </form>


        </div>


    </section>



    <!-- =====================================================
         CERTIFICATES SECTION
         ===================================================== -->

    <section class="document-card certificates-card">


        <!-- CARD HEADER -->

        <div class="document-card-header">


            <div class="document-icon certificate-icon">
                🏆
            </div>


            <div>

                <h2>
                    My Certificates
                </h2>

                <p>
                    Store certificates that showcase your skills
                    and achievements.
                </p>

            </div>


        </div>



        <!-- =================================================
             CERTIFICATE UPLOAD
             ================================================= -->

        <div class="certificate-upload">


            <form
                action="${pageContext.request.contextPath}/ResumeCertificateServlet"
                method="post"
                enctype="multipart/form-data">


                <input
                    type="hidden"
                    name="action"
                    value="uploadCertificate">



                <div class="certificate-form-grid">


                    <!-- CERTIFICATE NAME -->

                    <div class="form-group">


                        <label for="certificateName">

                            Certificate Name *

                        </label>


                        <input
                            type="text"
                            id="certificateName"
                            name="certificateName"
                            placeholder="e.g. Java Programming Certificate"
                            required>


                    </div>



                    <!-- CERTIFICATE FILE -->

                    <div class="form-group">


                        <label for="certificateFile">

                            Certificate File *

                        </label>


                        <input
                            type="file"
                            id="certificateFile"
                            name="certificateFile"
                            accept=".pdf,.jpg,.jpeg,.png"
                            required>


                    </div>


                </div>



                <!-- UPLOAD CERTIFICATE -->

                <button
                    type="submit"
                    class="upload-btn">

                    Upload Certificate →

                </button>


            </form>


        </div>



        <!-- =================================================
             GET CERTIFICATES
             ================================================= -->

        <%
            List certificates =
                (List) request.getAttribute("certificates");
        %>



        <!-- =================================================
             EMPTY CERTIFICATE STATE
             ================================================= -->

        <% if (certificates == null ||
               certificates.isEmpty()) { %>


            <div class="empty-document certificate-empty">


                <div class="empty-document-icon">
                    🏆
                </div>


                <h3>
                    No certificates yet
                </h3>


                <p>
                    Upload your certificates to build your
                    professional portfolio.
                </p>


            </div>


        <% } else { %>



            <!-- =================================================
                 CERTIFICATE LIST
                 ================================================= -->

            <div class="certificates-list">


                <% for (Object certificateObject : certificates) {

                    Map certificate =
                        (Map) certificateObject;

                %>


                    <!-- =================================================
                         SINGLE CERTIFICATE
                         ================================================= -->

                    <div class="certificate-item">


                        <!-- CERTIFICATE INFORMATION -->

                        <div class="certificate-file-info">


                            <div class="certificate-file-icon">
                                📜
                            </div>


                            <div class="file-details">


                                <strong>

                                    <%= certificate.get("certificate_name") %>

                                </strong>


                                <span>

                                    <%= certificate.get("file_name") %>

                                </span>


                                <small>

                                    Uploaded on
                                    <%= certificate.get("uploaded_at") %>

                                </small>


                            </div>


                        </div>



                        <!-- =================================================
                             CERTIFICATE ACTIONS
                             ================================================= -->

                        <div class="document-actions">


                            <!-- VIEW CERTIFICATE -->

                            <a
                                href="${pageContext.request.contextPath}/ResumeCertificateServlet?action=viewCertificate&id=<%= certificate.get("certificate_id") %>"
                                target="_blank"
                                class="view-btn">

                                View

                            </a>



                            <!-- DOWNLOAD CERTIFICATE -->

                            <a
                                href="${pageContext.request.contextPath}/ResumeCertificateServlet?action=downloadCertificate&id=<%= certificate.get("certificate_id") %>"
                                class="download-btn">

                                Download

                            </a>



                            <!-- DELETE CERTIFICATE -->

                            <form
                                action="${pageContext.request.contextPath}/ResumeCertificateServlet"
                                method="post"
                                onsubmit="return confirm('Are you sure you want to delete this certificate?');">


                                <input
                                    type="hidden"
                                    name="action"
                                    value="deleteCertificate">


                                <input
                                    type="hidden"
                                    name="certificate_id"
                                    value="<%= certificate.get("certificate_id") %>">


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