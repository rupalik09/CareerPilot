package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.careerpilot.util.DBConnection;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        // Check whether passwords match
        if (!password.equals(confirmPassword)) {

            response.getWriter().println("Passwords do not match!");
            return;
        }

        String sql = "INSERT INTO register (full_name, email, password) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, email);
            ps.setString(3, password);

            int result = ps.executeUpdate();

            if (result > 0) {

                response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
                );

            } else {

                response.getWriter().println("Registration failed!");

            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(
                "Database error: " + e.getMessage()
            );
        }
    }
}