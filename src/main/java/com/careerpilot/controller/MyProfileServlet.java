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

@WebServlet("/MyProfileServlet")
public class MyProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // Check login session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("register_id") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }

        int registerId =
                (Integer) session.getAttribute("register_id");


        String sql =
                "SELECT r.full_name, r.email, " +
                "p.phone, p.college, p.branch, p.cgpa, " +
                "p.skills, p.linkedin, p.github, " +
                "p.profile_image " +
                "FROM register r " +
                "LEFT JOIN profile p " +
                "ON r.register_id = p.register_id " +
                "WHERE r.register_id = ?";


        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, registerId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    request.setAttribute(
                        "full_name",
                        rs.getString("full_name")
                    );

                    request.setAttribute(
                        "email",
                        rs.getString("email")
                    );

                    request.setAttribute(
                        "phone",
                        rs.getString("phone")
                    );

                    request.setAttribute(
                        "college",
                        rs.getString("college")
                    );

                    request.setAttribute(
                        "branch",
                        rs.getString("branch")
                    );

                    request.setAttribute(
                        "cgpa",
                        rs.getString("cgpa")
                    );

                    request.setAttribute(
                        "skills",
                        rs.getString("skills")
                    );

                    request.setAttribute(
                        "linkedin",
                        rs.getString("linkedin")
                    );

                    request.setAttribute(
                        "github",
                        rs.getString("github")
                    );


                    String profileImage =
                            rs.getString("profile_image");

                    if (profileImage == null ||
                        profileImage.trim().isEmpty()) {

                        profileImage = "default.png";
                    }

                    request.setAttribute(
                        "profile_image",
                        profileImage
                    );
                }
            }


            // Send data to dashboard
            request.getRequestDispatcher(
            	    "/profile-view.jsp"
            	).forward(request, response);


        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to load profile."
            );

            request.getRequestDispatcher(
                "/dashboard.jsp"
            ).forward(request, response);
        }
    }
}