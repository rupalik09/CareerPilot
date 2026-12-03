package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.careerpilot.util.DBConnection;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    // =====================================================
    // LOGIN
    // =====================================================

    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");


        // =====================================================
        // GET LOGIN FORM DATA
        // =====================================================

        String email =
                request.getParameter("email");

        String password =
                request.getParameter("password");


        // =====================================================
        // CHECK LOGIN CREDENTIALS
        // =====================================================

        String loginSql =
                "SELECT register_id, full_name, email " +
                "FROM register " +
                "WHERE email = ? AND password = ?";


        // =====================================================
        // CHECK WHETHER PROFILE EXISTS
        // =====================================================

        String profileSql =
                "SELECT profile_id " +
                "FROM profile " +
                "WHERE register_id = ?";


        try (
            Connection conn =
                    DBConnection.getConnection();

            PreparedStatement loginPs =
                    conn.prepareStatement(loginSql)
        ) {


            // =================================================
            // SET LOGIN PARAMETERS
            // =================================================

            loginPs.setString(1, email);

            loginPs.setString(2, password);


            // =================================================
            // EXECUTE LOGIN QUERY
            // =================================================

            try (ResultSet rs =
                    loginPs.executeQuery()) {


                // =================================================
                // LOGIN SUCCESSFUL
                // =================================================

                if (rs.next()) {


                    int registerId =
                            rs.getInt("register_id");


                    String fullName =
                            rs.getString("full_name");


                    String userEmail =
                            rs.getString("email");


                    // =================================================
                    // CREATE LOGIN SESSION
                    // =================================================

                    HttpSession session =
                            request.getSession(true);


                    session.setAttribute(
                        "register_id",
                        registerId
                    );


                    session.setAttribute(
                        "full_name",
                        fullName
                    );


                    session.setAttribute(
                        "email",
                        userEmail
                    );


                    // =================================================
                    // CHECK PROFILE
                    // =================================================

                    try (
                        PreparedStatement profilePs =
                                conn.prepareStatement(profileSql)
                    ) {


                        profilePs.setInt(
                            1,
                            registerId
                        );


                        try (
                            ResultSet profileRs =
                                    profilePs.executeQuery()
                        ) {


                            // =================================================
                            // PROFILE ALREADY EXISTS
                            // =================================================

                            if (profileRs.next()) {


                                /*
                                 * IMPORTANT:
                                 *
                                 * Do NOT directly open dashboard.jsp.
                                 *
                                 * MyProfileServlet first gets the
                                 * user's profile information from the
                                 * database and then forwards it to
                                 * dashboard.jsp.
                                 */

                                response.sendRedirect(
                                    request.getContextPath()
                                    + "/MyProfileServlet"
                                );


                            // =================================================
                            // PROFILE DOES NOT EXIST
                            // =================================================

                            } else {


                                /*
                                 * First-time user.
                                 *
                                 * Send them to profile creation page.
                                 */

                                response.sendRedirect(
                                    request.getContextPath()
                                    + "/profile.jsp"
                                );
                            }
                        }
                    }


                // =================================================
                // LOGIN FAILED
                // =================================================

                } else {


                    request.setAttribute(
                        "error",
                        "Invalid email or password."
                    );


                    request.getRequestDispatcher(
                        "/login.jsp"
                    ).forward(
                        request,
                        response
                    );
                }
            }


        // =====================================================
        // DATABASE / OTHER ERROR
        // =====================================================

        } catch (Exception e) {

            e.printStackTrace();


            request.setAttribute(
                "error",
                "Something went wrong. Please try again."
            );


            request.getRequestDispatcher(
                "/login.jsp"
            ).forward(
                request,
                response
            );
        }
    }


    // =====================================================
    // GET
    // =====================================================

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        /*
         * Login is performed using POST.
         *
         * If somebody directly opens /LoginServlet,
         * send them back to the login page.
         */

        response.sendRedirect(
            request.getContextPath() + "/login.jsp"
        );
    }
}