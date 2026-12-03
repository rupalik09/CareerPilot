<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Navigate Your Career</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

    <!-- ================= NAVBAR ================= -->

    <nav class="navbar">

        <div class="brand">

            <div class="brand-logo">CP</div>

            <span>CareerPilot</span>

        </div>


        <div class="nav-links">

            <a href="index.jsp" class="active">Home</a>

            <a href="#features">Features</a>

            <a href="#about">About</a>

            <a href="#contact">Contact</a>

            <a href="login.jsp" class="login-btn">Login</a>

            <a href="register.jsp" class="register-btn">Register</a>

        </div>

    </nav>


    <!-- ================= HERO SECTION ================= -->

    <section class="hero">

        <div class="hero-content">

            <div class="badge">
                ✦ Your Career. Your Journey. Your Future.
            </div>


            <h1>
                Take Control of
                <span>Your Career Journey</span>
            </h1>


            <p>
                CareerPilot helps you organize your job applications,
                interviews, resumes and career goals — all in one place.
            </p>


            <div class="hero-buttons">

                <a href="register.jsp" class="primary-btn">
                    Get Started →
                </a>


                <a href="#features" class="secondary-btn">
                    Explore Features
                </a>

            </div>


            <div class="trust-text">

                ✓ Simple &nbsp;&nbsp;
                ✓ Organized &nbsp;&nbsp;
                ✓ Career-focused

            </div>

        </div>


        <!-- ================= DASHBOARD PREVIEW ================= -->

        <div class="dashboard-preview">

            <div class="preview-header">

                <div>

                    <small>Welcome back 👋</small>

                    <h3>Your Career Overview</h3>

                </div>


                <div class="profile-circle">
                    U
                </div>

            </div>


            <div class="preview-stats">

                <div class="mini-card">

                    <div class="mini-icon">
                        📋
                    </div>

                    <div>

                        <strong>12</strong>

                        <small>
                            Applications
                        </small>

                    </div>

                </div>


                <div class="mini-card">

                    <div class="mini-icon">
                        📅
                    </div>

                    <div>

                        <strong>04</strong>

                        <small>
                            Interviews
                        </small>

                    </div>

                </div>


                <div class="mini-card">

                    <div class="mini-icon">
                        ⭐
                    </div>

                    <div>

                        <strong>08</strong>

                        <small>
                            Wishlist
                        </small>

                    </div>

                </div>

            </div>


            <!-- PROFILE PROGRESS -->

            <div class="progress-section">

                <div class="progress-title">

                    <span>
                        Career Profile
                    </span>

                    <strong>
                        75%
                    </strong>

                </div>


                <div class="progress-bar">

                    <div class="progress-fill"></div>

                </div>


                <p>
                    Complete your profile to improve your opportunities.
                </p>

            </div>


            <!-- UPCOMING INTERVIEW -->

            <div class="upcoming">

                <div class="upcoming-title">

                    <strong>
                        Upcoming Interview
                    </strong>

                    <span>
                        Tomorrow
                    </span>

                </div>


                <div class="interview-item">

                    <div class="company-icon">
                        JD
                    </div>


                    <div>

                        <strong>
                            Java Developer
                        </strong>

                        <small>
                            Tech Solutions Pvt. Ltd.
                        </small>

                    </div>


                    <div class="interview-time">
                        10:30 AM
                    </div>

                </div>

            </div>

        </div>

    </section>



    <!-- ================= FEATURES SECTION ================= -->

    <section class="features-section" id="features">

        <div class="section-heading">

            <span>
                POWERFUL FEATURES
            </span>


            <h2>

                Everything You Need

                <br>

                To Move Forward

            </h2>


            <p>

                One platform to manage every important part
                of your job search.

            </p>

        </div>



        <div class="features-grid">


            <!-- FEATURE 1 -->

            <div class="feature-card">

                <div class="feature-icon">
                    📋
                </div>


                <h3>
                    Application Tracker
                </h3>


                <p>

                    Keep track of every company, position and
                    application status without losing information.

                </p>


                <a href="#">
                    Explore →
                </a>

            </div>



            <!-- FEATURE 2 -->

            <div class="feature-card">

                <div class="feature-icon purple">
                    📅
                </div>


                <h3>
                    Interview Calendar
                </h3>


                <p>

                    Schedule interviews, organize important dates
                    and stay prepared for every opportunity.

                </p>


                <a href="#">
                    Explore →
                </a>

            </div>



            <!-- FEATURE 3 -->

            <div class="feature-card">

                <div class="feature-icon orange">
                    📄
                </div>


                <h3>
                    Resume Manager
                </h3>


                <p>

                    Keep your resume information organized and ready
                    whenever a new opportunity appears.

                </p>


                <a href="#">
                    Explore →
                </a>

            </div>



            <!-- FEATURE 4 -->

            <div class="feature-card">

                <div class="feature-icon green">
                    ⭐
                </div>


                <h3>
                    Job Wishlist
                </h3>


                <p>

                    Save interesting job opportunities and come back
                    to them whenever you're ready.

                </p>


                <a href="#">
                    Explore →
                </a>

            </div>


        </div>

    </section>



    <!-- ================= CTA SECTION ================= -->

    <section class="cta" id="about">

        <div>

            <span>
                READY TO TAKE THE NEXT STEP?
            </span>


            <h2>

                Your dream career starts
                with one organized step.

            </h2>


            <p>

                Let CareerPilot keep your career journey organized.

            </p>


            <a href="register.jsp" class="primary-btn">

                Start Your Journey →

            </a>

        </div>

    </section>



    <!-- ================= FOOTER ================= -->

    <footer id="contact">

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