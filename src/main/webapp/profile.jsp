<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Profile</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/profile.css">

</head>


<body>


<!-- =====================================================
     HEADER
===================================================== -->

<header class="navbar">

    <div class="brand">

        <div class="brand-logo">
            CP
        </div>

        <span>
            CareerPilot
        </span>

    </div>


    <div class="nav-links">

        <a href="${pageContext.request.contextPath}/dashboard.jsp">
            Dashboard
        </a>

        <a href="${pageContext.request.contextPath}/MyProfileServlet">
            My Profile
        </a>

        <!-- IMPORTANT:
             ProfileServlet GET will open the profile form -->
        <a href="${pageContext.request.contextPath}/ProfileServlet"
           class="active">
            Profile
        </a>

    </div>

</header>



<!-- =====================================================
     PROFILE PAGE
===================================================== -->

<main class="profile-page">

    <div class="profile-container">


        <!-- =================================================
             PAGE HEADER
        ================================================== -->

        <div class="profile-heading">

            <div>

                <div class="profile-badge">
                    ✦ Career Profile
                </div>


                <h1>
                    Complete Your Profile
                </h1>


                <p>
                    Add your career information to make your
                    CareerPilot profile complete.
                </p>

            </div>

        </div>



        <!-- =================================================
             ERROR MESSAGE
        ================================================== -->

        <% if (request.getAttribute("error") != null) { %>

            <div class="error-message">

                <%= request.getAttribute("error") %>

            </div>

        <% } %>



        <!-- =================================================
             SUCCESS MESSAGE
        ================================================== -->

        <% if (request.getAttribute("success") != null) { %>

            <div class="success-message">

                <%= request.getAttribute("success") %>

            </div>

        <% } %>



        <!-- =================================================
             PROFILE FORM
        ================================================== -->

        <div class="profile-card">


            <form
                action="${pageContext.request.contextPath}/ProfileServlet"
                method="post"
                enctype="multipart/form-data">


                <!-- =================================================
                     PROFILE PHOTO
                ================================================== -->

                <div class="photo-section">

                    <h2>
                        Profile Photo
                    </h2>

                    <p>
                        Add a professional photo to your profile.
                    </p>


                    <div class="photo-upload-area">


                        <!-- PHOTO PREVIEW -->

                        <div class="profile-photo-preview">

                            <%
                                String profileImage =
                                    (String) request.getAttribute("profile_image");

                                if (profileImage == null ||
                                    profileImage.trim().isEmpty()) {

                                    profileImage = "default.png";
                                }
                            %>


                            <img
                                id="profilePreview"
                                src="${pageContext.request.contextPath}/uploads/<%= profileImage %>"
                                alt="Profile Photo">


                        </div>



                        <!-- PHOTO UPLOAD -->

                        <div class="photo-upload-content">


                            <label
                                for="profileImage"
                                class="choose-photo-btn">

                                📷 Choose Photo

                            </label>


                            <input
                                type="file"
                                id="profileImage"
                                name="profileImage"
                                accept="image/png,image/jpeg,image/webp">


                            <p>
                                JPG, PNG or WEBP
                            </p>

                            <p>
                                Maximum size: 5 MB
                            </p>


                        </div>

                    </div>

                </div>



                <!-- =================================================
                     PERSONAL & ACADEMIC DETAILS
                ================================================== -->

                <div class="form-section">

                    <h2>
                        Personal & Academic Details
                    </h2>

                    <p>
                        Tell us about your education and skills.
                    </p>


                    <div class="form-grid">


                        <!-- PHONE -->

                        <div class="form-group">

                            <label for="phone">
                                Phone Number
                            </label>


                            <input
                                type="tel"
                                id="phone"
                                name="phone"
                                placeholder="Enter your phone number"
                                value="<%= request.getAttribute("phone") != null
                                    ? request.getAttribute("phone")
                                    : "" %>">

                        </div>



                        <!-- COLLEGE -->

                        <div class="form-group">

                            <label for="college">
                                College / University
                            </label>


                            <input
                                type="text"
                                id="college"
                                name="college"
                                placeholder="Enter your college"
                                value="<%= request.getAttribute("college") != null
                                    ? request.getAttribute("college")
                                    : "" %>">

                        </div>



                        <!-- BRANCH -->

                        <div class="form-group">

                            <label for="branch">
                                Branch
                            </label>


                            <input
                                type="text"
                                id="branch"
                                name="branch"
                                placeholder="e.g. Computer Science"
                                value="<%= request.getAttribute("branch") != null
                                    ? request.getAttribute("branch")
                                    : "" %>">

                        </div>



                        <!-- CGPA -->

                        <div class="form-group">

                            <label for="cgpa">
                                CGPA
                            </label>


                            <input
                                type="number"
                                id="cgpa"
                                name="cgpa"
                                step="0.01"
                                min="0"
                                max="10"
                                placeholder="e.g. 8.50"
                                value="<%= request.getAttribute("cgpa") != null
                                    ? request.getAttribute("cgpa")
                                    : "" %>">

                        </div>


                    </div>

                </div>



                <!-- =================================================
                     SKILLS
                ================================================== -->

                <div class="form-section">

                    <h2>
                        Skills
                    </h2>


                    <p>
                        Add the technical and professional skills
                        you have.
                    </p>


                    <div class="form-group">

                        <label for="skills">
                            Your Skills
                        </label>


                        <textarea
                            id="skills"
                            name="skills"
                            rows="5"
                            placeholder="e.g. Java, HTML, CSS, JavaScript, MySQL"><%= request.getAttribute("skills") != null
                                ? request.getAttribute("skills")
                                : "" %></textarea>

                    </div>

                </div>



                <!-- =================================================
                     PROFESSIONAL LINKS
                ================================================== -->

                <div class="form-section">

                    <h2>
                        Professional Links
                    </h2>


                    <p>
                        Add your professional profiles.
                    </p>


                    <div class="form-grid">


                        <!-- LINKEDIN -->

                        <div class="form-group">

                            <label for="linkedin">
                                LinkedIn
                            </label>


                            <input
                                type="url"
                                id="linkedin"
                                name="linkedin"
                                placeholder="https://linkedin.com/in/yourname"
                                value="<%= request.getAttribute("linkedin") != null
                                    ? request.getAttribute("linkedin")
                                    : "" %>">

                        </div>



                        <!-- GITHUB -->

                        <div class="form-group">

                            <label for="github">
                                GitHub
                            </label>


                            <input
                                type="url"
                                id="github"
                                name="github"
                                placeholder="https://github.com/yourname"
                                value="<%= request.getAttribute("github") != null
                                    ? request.getAttribute("github")
                                    : "" %>">

                        </div>


                    </div>

                </div>



                <!-- =================================================
                     BUTTONS
                ================================================== -->

                <div class="profile-actions">


                    <a
                        href="${pageContext.request.contextPath}/dashboard.jsp"
                        class="cancel-btn">

                        Cancel

                    </a>


                    <button
                        type="submit"
                        class="save-profile-btn">

                        Save Profile →

                    </button>


                </div>


            </form>

        </div>

    </div>

</main>



<!-- =====================================================
     FOOTER
===================================================== -->

<footer class="footer">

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



<!-- =====================================================
     IMAGE PREVIEW JAVASCRIPT
===================================================== -->

<script>

    const imageInput =
        document.getElementById("profileImage");

    const imagePreview =
        document.getElementById("profilePreview");


    imageInput.addEventListener("change", function () {

        const file = this.files[0];

        if (file) {

            imagePreview.src =
                URL.createObjectURL(file);

        }

    });

</script>


</body>

</html>