<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>

    <meta charset="UTF-8">

    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Create Account</title>

    <!-- Main website CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <!-- Registration page CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/register.css">

</head>

<body>

    <!-- ================= HEADER ================= -->

    <header class="navbar">

        <div class="brand">

            <div class="brand-logo">
                CP
            </div>

            <span>CareerPilot</span>

        </div>


        <div class="nav-links">

            <a href="index.jsp">
                Home
            </a>

            <a href="index.jsp#features">
                Features
            </a>

            <a href="index.jsp#about">
                About
            </a>

            <a href="index.jsp#contact">
                Contact
            </a>

            <a href="login.jsp" class="login-btn">
                Login
            </a>

            <a href="register.jsp" class="register-btn">
                Register
            </a>

        </div>

    </header>


    <!-- ================= REGISTER SECTION ================= -->

    <div class="register-container">


        <!-- LEFT SIDE -->

        <div class="register-info">

            <div class="register-badge">
                ✦ Start Your Career Journey
            </div>


            <h1>

                Build Your Future With
                <span>CareerPilot</span>

            </h1>


            <p class="register-description">

                Create your CareerPilot account and keep your
                applications, interviews, resumes and career goals
                organized in one place.

            </p>


            <div class="benefit-list">


                <!-- BENEFIT 1 -->

                <div class="benefit-item">

                    <div class="benefit-icon">
                        ✓
                    </div>

                    <div>

                        <strong>
                            Organize your job search
                        </strong>

                        <p>
                            Keep all your applications in one place.
                        </p>

                    </div>

                </div>


                <!-- BENEFIT 2 -->

                <div class="benefit-item">

                    <div class="benefit-icon">
                        ✓
                    </div>

                    <div>

                        <strong>
                            Never miss an interview
                        </strong>

                        <p>
                            Keep track of important interview dates.
                        </p>

                    </div>

                </div>


                <!-- BENEFIT 3 -->

                <div class="benefit-item">

                    <div class="benefit-icon">
                        ✓
                    </div>

                    <div>

                        <strong>
                            Manage your career
                        </strong>

                        <p>
                            Build a clear path toward your goals.
                        </p>

                    </div>

                </div>


            </div>

        </div>


        <!-- ================= RIGHT SIDE FORM ================= -->

        <div class="register-card">


            <div class="form-header">

                <h2>
                    Create your account
                </h2>

                <p>
                    Start organizing your career today.
                </p>

            </div>


            <!--
                IMPORTANT:
                Form now sends data to RegisterServlet
            -->

            <form action="${pageContext.request.contextPath}/RegisterServlet"
                  method="post">


                <!-- FULL NAME -->

                <div class="form-group">

                    <label for="fullName">
                        Full Name
                    </label>

                    <input
                        type="text"
                        id="fullName"
                        name="fullName"
                        placeholder="Enter your full name"
                        required>

                </div>


                <!-- EMAIL -->

                <div class="form-group">

                    <label for="email">
                        Email Address
                    </label>

                    <input
                        type="email"
                        id="email"
                        name="email"
                        placeholder="Enter your email address"
                        required>

                </div>


                <!-- PASSWORD -->

                <div class="form-group">

                    <label for="password">
                        Password
                    </label>

                    <input
                        type="password"
                        id="password"
                        name="password"
                        placeholder="Create a password"
                        required>

                </div>


                <!-- CONFIRM PASSWORD -->

                <div class="form-group">

                    <label for="confirmPassword">
                        Confirm Password
                    </label>

                    <input
                        type="password"
                        id="confirmPassword"
                        name="confirmPassword"
                        placeholder="Confirm your password"
                        required>

                </div>


                <!-- TERMS -->

                <div class="terms">

                    <input
                        type="checkbox"
                        id="terms"
                        name="terms"
                        required>

                    <label for="terms">
                        I agree to the Terms & Conditions
                    </label>

                </div>


                <!-- SUBMIT -->

                <button
                    type="submit"
                    class="create-account-btn">

                    Create Account →

                </button>


                <!-- LOGIN LINK -->

                <div class="login-text">

                    Already have an account?

                    <a href="login.jsp">
                        Login here
                    </a>

                </div>


            </form>

        </div>

    </div>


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

            © 2026 CareerPilot. Built for your career journey.

        </div>


    </footer>


</body>

</html>