package com.careerpilot.controller;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.UUID;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

import com.careerpilot.util.DBConnection;

@WebServlet("/ProfileServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 5 * 1024 * 1024,
    maxRequestSize = 6 * 1024 * 1024
)
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    // =========================================================
    // GET
    // Used when opening Profile page / Update Profile
    // =========================================================

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        // -----------------------------------------------------
        // CHECK LOGIN
        // -----------------------------------------------------

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("register_id") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }


        // -----------------------------------------------------
        // GET REGISTER ID
        // -----------------------------------------------------

        int registerId =
            (Integer) session.getAttribute("register_id");


        // -----------------------------------------------------
        // GET PROFILE DATA
        // -----------------------------------------------------

        String sql =
            "SELECT phone, college, branch, cgpa, " +
            "skills, linkedin, github, profile_image " +
            "FROM profile " +
            "WHERE register_id = ?";


        try (
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, registerId);


            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    // Existing profile data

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


                    // Profile image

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


            // -------------------------------------------------
            // OPEN PROFILE FORM
            // -------------------------------------------------

            request.getRequestDispatcher(
                "/profile.jsp"
            ).forward(request, response);


        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to load your profile."
            );

            request.getRequestDispatcher(
                "/profile.jsp"
            ).forward(request, response);
        }
    }


    // =========================================================
    // POST
    // Used when saving / updating profile
    // =========================================================

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {


        // -----------------------------------------------------
        // CHECK LOGIN
        // -----------------------------------------------------

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("register_id") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }


        // -----------------------------------------------------
        // GET REGISTER ID
        // -----------------------------------------------------

        int registerId =
            (Integer) session.getAttribute("register_id");


        // -----------------------------------------------------
        // GET FORM DATA
        // -----------------------------------------------------

        String phone =
            request.getParameter("phone");

        String college =
            request.getParameter("college");

        String branch =
            request.getParameter("branch");

        String cgpa =
            request.getParameter("cgpa");

        String skills =
            request.getParameter("skills");

        String linkedin =
            request.getParameter("linkedin");

        String github =
            request.getParameter("github");


        // -----------------------------------------------------
        // GET IMAGE
        // -----------------------------------------------------

        Part imagePart =
            request.getPart("profileImage");


        String existingImage = null;

        boolean profileExists = false;


        try (
            Connection conn = DBConnection.getConnection()
        ) {


            // =================================================
            // CHECK WHETHER PROFILE ALREADY EXISTS
            // =================================================

            String checkSql =
                "SELECT profile_id, profile_image " +
                "FROM profile " +
                "WHERE register_id = ?";


            try (
                PreparedStatement checkPs =
                    conn.prepareStatement(checkSql)
            ) {

                checkPs.setInt(1, registerId);


                try (ResultSet rs =
                         checkPs.executeQuery()) {

                    if (rs.next()) {

                        profileExists = true;

                        existingImage =
                            rs.getString("profile_image");
                    }
                }
            }


            // =================================================
            // DETERMINE IMAGE NAME
            // =================================================

            String imageFileName =
                existingImage;


            // =================================================
            // NEW IMAGE SELECTED?
            // =================================================

            if (imagePart != null &&
                imagePart.getSize() > 0) {


                // ------------------------------------------------
                // CHECK FILE TYPE
                // ------------------------------------------------

                String contentType =
                    imagePart.getContentType();


                if (contentType == null ||
                    !(
                        contentType.equalsIgnoreCase("image/jpeg") ||
                        contentType.equalsIgnoreCase("image/png") ||
                        contentType.equalsIgnoreCase("image/webp")
                    )) {

                    setFormData(
                        request,
                        phone,
                        college,
                        branch,
                        cgpa,
                        skills,
                        linkedin,
                        github,
                        existingImage
                    );

                    request.setAttribute(
                        "error",
                        "Only JPG, JPEG, PNG or WEBP images are allowed."
                    );

                    request.getRequestDispatcher(
                        "/profile.jsp"
                    ).forward(request, response);

                    return;
                }


                // ------------------------------------------------
                // CHECK FILE SIZE
                // ------------------------------------------------

                if (imagePart.getSize() >
                    5 * 1024 * 1024) {

                    setFormData(
                        request,
                        phone,
                        college,
                        branch,
                        cgpa,
                        skills,
                        linkedin,
                        github,
                        existingImage
                    );

                    request.setAttribute(
                        "error",
                        "Profile image must be less than 5 MB."
                    );

                    request.getRequestDispatcher(
                        "/profile.jsp"
                    ).forward(request, response);

                    return;
                }


                // ------------------------------------------------
                // GET ORIGINAL FILE NAME
                // ------------------------------------------------

                String originalFileName =
                    imagePart.getSubmittedFileName();


                // ------------------------------------------------
                // GET EXTENSION
                // ------------------------------------------------

                String extension = ".jpg";


                if (originalFileName != null &&
                    originalFileName.contains(".")) {

                    extension =
                        originalFileName.substring(
                            originalFileName.lastIndexOf(".")
                        ).toLowerCase();
                }


                // ------------------------------------------------
                // CREATE UNIQUE IMAGE NAME
                // ------------------------------------------------

                imageFileName =
                    UUID.randomUUID().toString()
                    + extension;


                // ------------------------------------------------
                // GET UPLOAD DIRECTORY
                // ------------------------------------------------

                String uploadPath =
                    getServletContext()
                    .getRealPath("/uploads");


                if (uploadPath == null) {

                    throw new IOException(
                        "Upload directory could not be found."
                    );
                }


                File uploadDirectory =
                    new File(uploadPath);


                if (!uploadDirectory.exists()) {

                    boolean created =
                        uploadDirectory.mkdirs();


                    if (!created &&
                        !uploadDirectory.exists()) {

                        throw new IOException(
                            "Unable to create upload directory."
                        );
                    }
                }


                // ------------------------------------------------
                // SAVE IMAGE
                // ------------------------------------------------

                String filePath =
                    uploadPath
                    + File.separator
                    + imageFileName;


                imagePart.write(filePath);


                System.out.println(
                    "Profile image saved at: "
                    + filePath
                );

                System.out.println(
                    "Profile image name: "
                    + imageFileName
                );
            }


            // =================================================
            // IF NO IMAGE EXISTS
            // =================================================

            if (imageFileName == null ||
                imageFileName.trim().isEmpty()) {

                imageFileName =
                    "default.png";
            }


            // =================================================
            // INSERT NEW PROFILE
            // =================================================

            if (!profileExists) {


                String insertSql =
                    "INSERT INTO profile " +
                    "(register_id, phone, college, branch, cgpa, " +
                    "skills, linkedin, github, profile_image) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";


                try (
                    PreparedStatement ps =
                        conn.prepareStatement(insertSql)
                ) {

                    ps.setInt(1, registerId);

                    ps.setString(2, phone);

                    ps.setString(3, college);

                    ps.setString(4, branch);


                    // CGPA

                    if (cgpa == null ||
                        cgpa.trim().isEmpty()) {

                        ps.setNull(
                            5,
                            Types.DECIMAL
                        );

                    } else {

                        ps.setDouble(
                            5,
                            Double.parseDouble(cgpa)
                        );
                    }


                    ps.setString(6, skills);

                    ps.setString(7, linkedin);

                    ps.setString(8, github);

                    ps.setString(9, imageFileName);


                    ps.executeUpdate();
                }
            }


            // =================================================
            // UPDATE EXISTING PROFILE
            // =================================================

            else {


                String updateSql =
                    "UPDATE profile SET " +
                    "phone = ?, " +
                    "college = ?, " +
                    "branch = ?, " +
                    "cgpa = ?, " +
                    "skills = ?, " +
                    "linkedin = ?, " +
                    "github = ?, " +
                    "profile_image = ? " +
                    "WHERE register_id = ?";


                try (
                    PreparedStatement ps =
                        conn.prepareStatement(updateSql)
                ) {

                    ps.setString(1, phone);

                    ps.setString(2, college);

                    ps.setString(3, branch);


                    // CGPA

                    if (cgpa == null ||
                        cgpa.trim().isEmpty()) {

                        ps.setNull(
                            4,
                            Types.DECIMAL
                        );

                    } else {

                        ps.setDouble(
                            4,
                            Double.parseDouble(cgpa)
                        );
                    }


                    ps.setString(5, skills);

                    ps.setString(6, linkedin);

                    ps.setString(7, github);

                    ps.setString(8, imageFileName);

                    ps.setInt(9, registerId);


                    ps.executeUpdate();
                }
            }


            // =================================================
            // SUCCESS
            // =================================================

            response.sendRedirect(
                request.getContextPath()
                + "/MyProfileServlet"
            );


        } catch (NumberFormatException e) {

            e.printStackTrace();


            setFormData(
                request,
                phone,
                college,
                branch,
                cgpa,
                skills,
                linkedin,
                github,
                existingImage
            );


            request.setAttribute(
                "error",
                "Please enter a valid CGPA."
            );


            request.getRequestDispatcher(
                "/profile.jsp"
            ).forward(request, response);


        } catch (Exception e) {

            e.printStackTrace();


            setFormData(
                request,
                phone,
                college,
                branch,
                cgpa,
                skills,
                linkedin,
                github,
                existingImage
            );


            request.setAttribute(
                "error",
                "Something went wrong while saving your profile."
            );


            request.getRequestDispatcher(
                "/profile.jsp"
            ).forward(request, response);
        }
    }


    // =========================================================
    // HELPER METHOD
    // Keeps form data when an error occurs
    // =========================================================

    private void setFormData(
            HttpServletRequest request,
            String phone,
            String college,
            String branch,
            String cgpa,
            String skills,
            String linkedin,
            String github,
            String profileImage) {


        request.setAttribute(
            "phone",
            phone
        );

        request.setAttribute(
            "college",
            college
        );

        request.setAttribute(
            "branch",
            branch
        );

        request.setAttribute(
            "cgpa",
            cgpa
        );

        request.setAttribute(
            "skills",
            skills
        );

        request.setAttribute(
            "linkedin",
            linkedin
        );

        request.setAttribute(
            "github",
            github
        );


        if (profileImage == null ||
            profileImage.trim().isEmpty()) {

            profileImage =
                "default.png";
        }


        request.setAttribute(
            "profile_image",
            profileImage
        );
    }
}