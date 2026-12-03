<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>CareerPilot | Login</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/login.css">
</head>

<body>

    <!-- ================= NAVBAR ================= -->

    <nav class="navbar">

        <div class="brand">
            <div class="brand-logo">CP</div>
            <span>CareerPilot</span>
        </div>

        <div class="nav-links">

            <a href="index.jsp">Home</a>
            <a href="index.jsp#features">Features</a>
            <a href="index.jsp#about">About</a>
            <a href="index.jsp#contact">Contact</a>

            <a href="login.jsp" class="login-btn active">
                Login
            </a>

            <a href="register.jsp" class="register-btn">
                Register
            </a>

        </div>

    </nav>


    <!-- ================= LOGIN SECTION ================= -->

    <main class="login-page">

        <div class="login-container">

            <!-- LEFT SIDE -->

            <div class="login-info">

                <div class="login-badge">
                    ✦ Welcome Back
                </div>

                <h1>
                    Continue Your
                    <span>Career Journey</span>
                </h1>

                <p>
                    Login to CareerPilot and keep your applications,
                    interviews, resumes and career goals organized
                    in one place.
                </p>

                <div class="login-points">

                    <div class="login-point">
                        <div class="point-icon">✓</div>
                        <div>
                            <strong>Stay Organized</strong>
                            <small>Manage your career journey in one place.</small>
                        </div>
                    </div>

                    <div class="login-point">
                        <div class="point-icon">✓</div>
                        <div>
                            <strong>Track Applications</strong>
                            <small>Never lose track of your opportunities.</small>
                        </div>
                    </div>

                    <div class="login-point">
                        <div class="point-icon">✓</div>
                        <div>
                            <strong>Be Interview Ready</strong>
                            <small>Keep your upcoming interviews organized.</small>
                        </div>
                    </div>

                </div>

            </div>


            <!-- RIGHT SIDE LOGIN CARD -->

            <div class="login-card">

                <div class="login-card-header">

                    <h2>Welcome Back 👋</h2>

                    <p>
                        Login to your CareerPilot account.
                    </p>

                </div>


                <!-- LOGIN FORM -->

                <form action="${pageContext.request.contextPath}/LoginServlet" method="post">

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


                    <div class="form-group">

                        <div class="password-label">

                            <label for="password">
                                Password
                            </label>

                            <a href="#">
                                Forgot password?
                            </a>

                        </div>

                        <input
                            type="password"
                            id="password"
                            name="password"
                            placeholder="Enter your password"
                            required>

                    </div>


                    <div class="remember-row">

                        <label>
                            <input
                                type="checkbox"
                                name="remember">

                            <span>Remember me</span>
                        </label>

                    </div>


                    <button
                        type="submit"
                        class="login-submit">

                        Login to CareerPilot →

                    </button>

                </form>


                <div class="register-link">

                    Don't have an account?

                    <a href="register.jsp">
                        Create an account
                    </a>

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
                <strong>CareerPilot</strong>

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