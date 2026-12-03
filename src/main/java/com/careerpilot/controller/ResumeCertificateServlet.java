package com.careerpilot.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

@WebServlet("/ResumeCertificateServlet")
@MultipartConfig(
    fileSizeThreshold = 1024 * 1024,
    maxFileSize = 10 * 1024 * 1024,
    maxRequestSize = 20 * 1024 * 1024
)
public class ResumeCertificateServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;


    // =========================================================
    // UPLOAD ROOT
    // =========================================================

    private String getUploadRoot(HttpServletRequest request)
            throws IOException {

        String root =
            request.getServletContext().getRealPath("/uploads");

        if (root == null) {
            throw new IOException(
                "Upload directory could not be resolved."
            );
        }

        return root;
    }


    // =========================================================
    // GET
    // =========================================================

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Integer registerId =
            getLoggedInRegisterId(request);

        if (registerId == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }


        String action =
            request.getParameter("action");


        // -----------------------------------------------------
        // VIEW RESUME
        // -----------------------------------------------------

        if ("viewResume".equals(action)) {

            viewResume(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // DOWNLOAD RESUME
        // -----------------------------------------------------

        if ("downloadResume".equals(action)) {

            downloadResume(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // VIEW CERTIFICATE
        // -----------------------------------------------------

        if ("viewCertificate".equals(action)) {

            viewCertificate(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // DOWNLOAD CERTIFICATE
        // -----------------------------------------------------

        if ("downloadCertificate".equals(action)) {

            downloadCertificate(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // LOAD PAGE
        // -----------------------------------------------------

        try {

            loadPageData(
                request,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                "error",
                "Unable to load your documents."
            );
        }


        request.getRequestDispatcher(
            "/resume-certificates.jsp"
        ).forward(
            request,
            response
        );
    }


    // =========================================================
    // POST
    // =========================================================

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Integer registerId =
            getLoggedInRegisterId(request);

        if (registerId == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp"
            );

            return;
        }


        String action =
            request.getParameter("action");


        // -----------------------------------------------------
        // UPLOAD RESUME
        // -----------------------------------------------------

        if ("uploadResume".equals(action)) {

            uploadResume(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // UPLOAD CERTIFICATE
        // -----------------------------------------------------

        if ("uploadCertificate".equals(action)) {

            uploadCertificate(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // DELETE RESUME
        // -----------------------------------------------------

        if ("deleteResume".equals(action)) {

            deleteResume(
                request,
                response,
                registerId
            );

            return;
        }


        // -----------------------------------------------------
        // DELETE CERTIFICATE
        // -----------------------------------------------------

        if ("deleteCertificate".equals(action)) {

            deleteCertificate(
                request,
                response,
                registerId
            );

            return;
        }


        response.sendRedirect(
            request.getContextPath()
            + "/ResumeCertificateServlet"
        );
    }


    // =========================================================
    // GET LOGGED-IN USER
    // =========================================================

    private Integer getLoggedInRegisterId(
            HttpServletRequest request) {

        HttpSession session =
            request.getSession(false);

        if (session == null) {
            return null;
        }


        Object value =
            session.getAttribute("register_id");


        if (value == null) {
            return null;
        }


        try {

            if (value instanceof Integer) {

                return (Integer) value;
            }

            return Integer.parseInt(
                value.toString()
            );

        } catch (Exception e) {

            return null;
        }
    }


    // =========================================================
    // LOAD PAGE DATA
    // =========================================================

    private void loadPageData(
            HttpServletRequest request,
            int registerId)
            throws Exception {

        loadResume(
            request,
            registerId
        );

        loadCertificates(
            request,
            registerId
        );
    }


    // =========================================================
    // UPLOAD RESUME
    // =========================================================

    private void uploadResume(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {


        /*
         * IMPORTANT:
         *
         * JSP:
         *
         * <input type="file"
         *        name="resumeFile">
         *
         * Therefore we MUST use:
         *
         * request.getPart("resumeFile")
         */

        Part filePart;

        try {

            filePart =
                request.getPart("resumeFile");

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                request,
                response,
                registerId,
                "Unable to receive the resume file."
            );

            return;
        }


        // -----------------------------------------------------
        // CHECK FILE
        // -----------------------------------------------------

        if (filePart == null ||
            filePart.getSize() <= 0) {

            forwardWithError(
                request,
                response,
                registerId,
                "Please select a resume file."
            );

            return;
        }


        String originalFileName =
            getFileName(filePart);


        if (originalFileName == null ||
            originalFileName.trim().isEmpty()) {

            forwardWithError(
                request,
                response,
                registerId,
                "Invalid resume file."
            );

            return;
        }


        // -----------------------------------------------------
        // VALIDATE RESUME
        // -----------------------------------------------------

        /*
         * Your JSP accepts PDF only.
         *
         * Therefore the servlet also accepts PDF only.
         */

        if (!isResumeFile(originalFileName)) {

            forwardWithError(
                request,
                response,
                registerId,
                "Please upload a PDF resume."
            );

            return;
        }


        // -----------------------------------------------------
        // 5 MB LIMIT
        // -----------------------------------------------------

        if (filePart.getSize() >
            5L * 1024L * 1024L) {

            forwardWithError(
                request,
                response,
                registerId,
                "Resume size must not exceed 5 MB."
            );

            return;
        }


        try {

            // -------------------------------------------------
            // OLD RESUME
            // -------------------------------------------------

            Map<String, Object> oldResume =
                getResume(registerId);


            // -------------------------------------------------
            // CREATE FOLDER
            // -------------------------------------------------

            String uploadRoot =
                getUploadRoot(request);


            File resumeFolder =
                new File(
                    uploadRoot,
                    "resumes"
                );


            if (!resumeFolder.exists()) {

                if (!resumeFolder.mkdirs()) {

                    throw new IOException(
                        "Unable to create resume upload folder."
                    );
                }
            }


            // -------------------------------------------------
            // UNIQUE FILE NAME
            // -------------------------------------------------

            String extension =
                getExtension(originalFileName);


            String storedFileName =
                UUID.randomUUID().toString()
                + extension;


            File destination =
                new File(
                    resumeFolder,
                    storedFileName
                );


            // -------------------------------------------------
            // SAVE FILE
            // -------------------------------------------------

            saveUploadedFile(
                filePart,
                destination
            );


            // -------------------------------------------------
            // DATABASE PATH
            // -------------------------------------------------

            String relativePath =
                "uploads/resumes/"
                + storedFileName;


            // -------------------------------------------------
            // UPDATE OR INSERT
            // -------------------------------------------------

            if (oldResume != null) {

                String sql =
                    "UPDATE resume SET "
                    + "file_name = ?, "
                    + "file_path = ?, "
                    + "uploaded_at = CURRENT_TIMESTAMP "
                    + "WHERE register_id = ?";


                try (
                    Connection conn =
                        DBConnection.getConnection();

                    PreparedStatement ps =
                        conn.prepareStatement(sql)
                ) {

                    ps.setString(
                        1,
                        originalFileName
                    );

                    ps.setString(
                        2,
                        relativePath
                    );

                    ps.setInt(
                        3,
                        registerId
                    );

                    ps.executeUpdate();
                }


                // Delete old physical file

                deletePhysicalFile(
                    request,
                    (String) oldResume.get("file_path")
                );

            } else {

                String sql =
                    "INSERT INTO resume "
                    + "(register_id, file_name, file_path) "
                    + "VALUES (?, ?, ?)";


                try (
                    Connection conn =
                        DBConnection.getConnection();

                    PreparedStatement ps =
                        conn.prepareStatement(sql)
                ) {

                    ps.setInt(
                        1,
                        registerId
                    );

                    ps.setString(
                        2,
                        originalFileName
                    );

                    ps.setString(
                        3,
                        relativePath
                    );

                    ps.executeUpdate();
                }
            }


            // -------------------------------------------------
            // SUCCESS
            // -------------------------------------------------

            response.sendRedirect(
                request.getContextPath()
                + "/ResumeCertificateServlet?success="
                + "Resume uploaded successfully."
            );

        } catch (Exception e) {

            e.printStackTrace();

            // Delete uploaded file if DB operation failed

            try {

                Files.deleteIfExists(
                    Paths.get(
                        getUploadRoot(request),
                        "resumes",
                        getLastStoredFileName(
                            request,
                            originalFileName
                        )
                    )
                );

            } catch (Exception ignored) {
            }


            forwardWithError(
                request,
                response,
                registerId,
                "Unable to upload your resume."
            );
        }
    }


    // =========================================================
    // UPLOAD CERTIFICATE
    // =========================================================

    private void uploadCertificate(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {


        /*
         * JSP uses:
         *
         * name="certificateName"
         *
         * and
         *
         * name="certificateFile"
         *
         * So the servlet must use exactly those names.
         */


        // -----------------------------------------------------
        // CERTIFICATE NAME
        // -----------------------------------------------------

        String certificateName =
            request.getParameter(
                "certificateName"
            );


        if (certificateName == null ||
            certificateName.trim().isEmpty()) {

            forwardWithError(
                request,
                response,
                registerId,
                "Please enter the certificate name."
            );

            return;
        }


        certificateName =
            certificateName.trim();


        // -----------------------------------------------------
        // CERTIFICATE FILE
        // -----------------------------------------------------

        Part filePart;

        try {

            filePart =
                request.getPart("certificateFile");

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                request,
                response,
                registerId,
                "Unable to receive the certificate file."
            );

            return;
        }


        // -----------------------------------------------------
        // CHECK FILE
        // -----------------------------------------------------

        if (filePart == null ||
            filePart.getSize() <= 0) {

            forwardWithError(
                request,
                response,
                registerId,
                "Please select a certificate file."
            );

            return;
        }


        String originalFileName =
            getFileName(filePart);


        if (originalFileName == null ||
            originalFileName.trim().isEmpty()) {

            forwardWithError(
                request,
                response,
                registerId,
                "Invalid certificate file."
            );

            return;
        }


        // -----------------------------------------------------
        // VALIDATE
        // -----------------------------------------------------

        if (!isCertificateFile(
                originalFileName)) {

            forwardWithError(
                request,
                response,
                registerId,
                "Please upload a PDF, JPG, JPEG, or PNG certificate."
            );

            return;
        }


        // -----------------------------------------------------
        // 10 MB LIMIT
        // -----------------------------------------------------

        if (filePart.getSize() >
            10L * 1024L * 1024L) {

            forwardWithError(
                request,
                response,
                registerId,
                "Certificate size must not exceed 10 MB."
            );

            return;
        }


        try {

            // -------------------------------------------------
            // CREATE FOLDER
            // -------------------------------------------------

            String uploadRoot =
                getUploadRoot(request);


            File certificateFolder =
                new File(
                    uploadRoot,
                    "certificates"
                );


            if (!certificateFolder.exists()) {

                if (!certificateFolder.mkdirs()) {

                    throw new IOException(
                        "Unable to create certificate upload folder."
                    );
                }
            }


            // -------------------------------------------------
            // UNIQUE FILE NAME
            // -------------------------------------------------

            String extension =
                getExtension(
                    originalFileName
                );


            String storedFileName =
                UUID.randomUUID().toString()
                + extension;


            File destination =
                new File(
                    certificateFolder,
                    storedFileName
                );


            // -------------------------------------------------
            // SAVE FILE
            // -------------------------------------------------

            saveUploadedFile(
                filePart,
                destination
            );


            // -------------------------------------------------
            // DATABASE PATH
            // -------------------------------------------------

            String relativePath =
                "uploads/certificates/"
                + storedFileName;


            // -------------------------------------------------
            // INSERT DATABASE
            // -------------------------------------------------

            String sql =
                "INSERT INTO certificates "
                + "(register_id, certificate_name, "
                + "file_name, file_path) "
                + "VALUES (?, ?, ?, ?)";


            try (
                Connection conn =
                    DBConnection.getConnection();

                PreparedStatement ps =
                    conn.prepareStatement(sql)
            ) {

                ps.setInt(
                    1,
                    registerId
                );

                ps.setString(
                    2,
                    certificateName
                );

                ps.setString(
                    3,
                    originalFileName
                );

                ps.setString(
                    4,
                    relativePath
                );

                ps.executeUpdate();
            }


            // -------------------------------------------------
            // SUCCESS
            // -------------------------------------------------

            response.sendRedirect(
                request.getContextPath()
                + "/ResumeCertificateServlet?success="
                + "Certificate uploaded successfully."
            );

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                request,
                response,
                registerId,
                "Unable to upload certificate."
            );
        }
    }


    // =========================================================
    // SAVE UPLOADED FILE
    // =========================================================

    private void saveUploadedFile(
            Part filePart,
            File destination)
            throws IOException {

        try (
            InputStream input =
                filePart.getInputStream();

            OutputStream output =
                Files.newOutputStream(
                    destination.toPath()
                )
        ) {

            byte[] buffer =
                new byte[8192];

            int bytesRead;

            while (
                (bytesRead =
                    input.read(buffer)) != -1
            ) {

                output.write(
                    buffer,
                    0,
                    bytesRead
                );
            }
        }
    }


    // =========================================================
    // LOAD RESUME
    // =========================================================

    private void loadResume(
            HttpServletRequest request,
            int registerId)
            throws Exception {

        Map<String, Object> resume =
            getResume(registerId);


        /*
         * JSP expects:
         *
         * Map resume = (Map) request.getAttribute("resume");
         *
         * So we give JSP a Map.
         */

        request.setAttribute(
            "resume",
            resume
        );
    }


    // =========================================================
    // GET RESUME
    // =========================================================

    private Map<String, Object> getResume(
            int registerId)
            throws Exception {

        String sql =
            "SELECT resume_id, register_id, "
            + "file_name, file_path, uploaded_at "
            + "FROM resume "
            + "WHERE register_id = ?";


        try (
            Connection conn =
                DBConnection.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                registerId
            );


            try (
                ResultSet rs =
                    ps.executeQuery()
            ) {

                if (rs.next()) {

                    Map<String, Object> resume =
                        new HashMap<String, Object>();


                    resume.put(
                        "resume_id",
                        rs.getInt("resume_id")
                    );


                    resume.put(
                        "register_id",
                        rs.getInt("register_id")
                    );


                    resume.put(
                        "file_name",
                        rs.getString("file_name")
                    );


                    resume.put(
                        "file_path",
                        rs.getString("file_path")
                    );


                    resume.put(
                        "uploaded_at",
                        rs.getTimestamp("uploaded_at")
                    );


                    return resume;
                }
            }
        }


        return null;
    }


    // =========================================================
    // LOAD CERTIFICATES
    // =========================================================

    private void loadCertificates(
            HttpServletRequest request,
            int registerId)
            throws Exception {

        List<Map<String, Object>> certificates =
            new ArrayList<Map<String, Object>>();


        String sql =
            "SELECT certificate_id, register_id, "
            + "certificate_name, file_name, "
            + "file_path, uploaded_at "
            + "FROM certificates "
            + "WHERE register_id = ? "
            + "ORDER BY uploaded_at DESC, "
            + "certificate_id DESC";


        try (
            Connection conn =
                DBConnection.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                registerId
            );


            try (
                ResultSet rs =
                    ps.executeQuery()
            ) {

                while (rs.next()) {

                    Map<String, Object> certificate =
                        new HashMap<String, Object>();


                    certificate.put(
                        "certificate_id",
                        rs.getInt("certificate_id")
                    );


                    certificate.put(
                        "register_id",
                        rs.getInt("register_id")
                    );


                    certificate.put(
                        "certificate_name",
                        rs.getString(
                            "certificate_name"
                        )
                    );


                    certificate.put(
                        "file_name",
                        rs.getString("file_name")
                    );


                    certificate.put(
                        "file_path",
                        rs.getString("file_path")
                    );


                    certificate.put(
                        "uploaded_at",
                        rs.getTimestamp("uploaded_at")
                    );


                    certificates.add(
                        certificate
                    );
                }
            }
        }


        request.setAttribute(
            "certificates",
            certificates
        );
    }


    // =========================================================
    // DELETE RESUME
    // =========================================================

    private void deleteResume(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        try {

            Map<String, Object> resume =
                getResume(registerId);


            if (resume == null) {

                forwardWithError(
                    request,
                    response,
                    registerId,
                    "No resume found."
                );

                return;
            }


            String sql =
                "DELETE FROM resume "
                + "WHERE register_id = ?";


            try (
                Connection conn =
                    DBConnection.getConnection();

                PreparedStatement ps =
                    conn.prepareStatement(sql)
            ) {

                ps.setInt(
                    1,
                    registerId
                );

                ps.executeUpdate();
            }


            // Delete physical file

            deletePhysicalFile(
                request,
                (String) resume.get("file_path")
            );


            response.sendRedirect(
                request.getContextPath()
                + "/ResumeCertificateServlet?success="
                + "Resume deleted successfully."
            );

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                request,
                response,
                registerId,
                "Unable to delete resume."
            );
        }
    }


    // =========================================================
    // DELETE CERTIFICATE
    // =========================================================

    private void deleteCertificate(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
            request.getParameter(
                "certificate_id"
            );


        if (idParameter == null ||
            idParameter.trim().isEmpty()) {

            forwardWithError(
                request,
                response,
                registerId,
                "Invalid certificate ID."
            );

            return;
        }


        try {

            int certificateId =
                Integer.parseInt(
                    idParameter
                );


            Map<String, Object> certificate =
                getCertificate(
                    registerId,
                    certificateId
                );


            if (certificate == null) {

                forwardWithError(
                    request,
                    response,
                    registerId,
                    "Certificate not found."
                );

                return;
            }


            String sql =
                "DELETE FROM certificates "
                + "WHERE certificate_id = ? "
                + "AND register_id = ?";


            try (
                Connection conn =
                    DBConnection.getConnection();

                PreparedStatement ps =
                    conn.prepareStatement(sql)
            ) {

                ps.setInt(
                    1,
                    certificateId
                );

                ps.setInt(
                    2,
                    registerId
                );

                ps.executeUpdate();
            }


            // Delete physical file

            deletePhysicalFile(
                request,
                (String) certificate.get(
                    "file_path"
                )
            );


            response.sendRedirect(
                request.getContextPath()
                + "/ResumeCertificateServlet?success="
                + "Certificate deleted successfully."
            );

        } catch (NumberFormatException e) {

            forwardWithError(
                request,
                response,
                registerId,
                "Invalid certificate ID."
            );

        } catch (Exception e) {

            e.printStackTrace();

            forwardWithError(
                request,
                response,
                registerId,
                "Unable to delete certificate."
            );
        }
    }


    // =========================================================
    // GET ONE CERTIFICATE
    // =========================================================

    private Map<String, Object> getCertificate(
            int registerId,
            int certificateId)
            throws Exception {

        String sql =
            "SELECT certificate_id, register_id, "
            + "certificate_name, file_name, "
            + "file_path, uploaded_at "
            + "FROM certificates "
            + "WHERE certificate_id = ? "
            + "AND register_id = ?";


        try (
            Connection conn =
                DBConnection.getConnection();

            PreparedStatement ps =
                conn.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                certificateId
            );

            ps.setInt(
                2,
                registerId
            );


            try (
                ResultSet rs =
                    ps.executeQuery()
            ) {

                if (rs.next()) {

                    Map<String, Object> certificate =
                        new HashMap<String, Object>();


                    certificate.put(
                        "certificate_id",
                        rs.getInt("certificate_id")
                    );


                    certificate.put(
                        "register_id",
                        rs.getInt("register_id")
                    );


                    certificate.put(
                        "certificate_name",
                        rs.getString(
                            "certificate_name"
                        )
                    );


                    certificate.put(
                        "file_name",
                        rs.getString("file_name")
                    );


                    certificate.put(
                        "file_path",
                        rs.getString("file_path")
                    );


                    certificate.put(
                        "uploaded_at",
                        rs.getTimestamp("uploaded_at")
                    );


                    return certificate;
                }
            }
        }


        return null;
    }


    // =========================================================
    // VIEW RESUME
    // =========================================================

    private void viewResume(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws IOException {

        try {

            Map<String, Object> resume =
                getResume(registerId);


            if (resume == null) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Resume not found."
                );

                return;
            }


            serveFile(
                request,
                response,
                (String) resume.get("file_path"),
                (String) resume.get("file_name"),
                false
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to open resume."
            );
        }
    }


    // =========================================================
    // DOWNLOAD RESUME
    // =========================================================

    private void downloadResume(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws IOException {

        try {

            Map<String, Object> resume =
                getResume(registerId);


            if (resume == null) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Resume not found."
                );

                return;
            }


            serveFile(
                request,
                response,
                (String) resume.get("file_path"),
                (String) resume.get("file_name"),
                true
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to download resume."
            );
        }
    }


    // =========================================================
    // VIEW CERTIFICATE
    // =========================================================

    private void viewCertificate(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws IOException {

        String idParameter =
            request.getParameter("id");


        if (idParameter == null ||
            idParameter.trim().isEmpty()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Certificate ID is required."
            );

            return;
        }


        try {

            int certificateId =
                Integer.parseInt(
                    idParameter
                );


            Map<String, Object> certificate =
                getCertificate(
                    registerId,
                    certificateId
                );


            if (certificate == null) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Certificate not found."
                );

                return;
            }


            serveFile(
                request,
                response,
                (String) certificate.get(
                    "file_path"
                ),
                (String) certificate.get(
                    "file_name"
                ),
                false
            );

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid certificate ID."
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to open certificate."
            );
        }
    }


    // =========================================================
    // DOWNLOAD CERTIFICATE
    // =========================================================

    private void downloadCertificate(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws IOException {

        String idParameter =
            request.getParameter("id");


        if (idParameter == null ||
            idParameter.trim().isEmpty()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Certificate ID is required."
            );

            return;
        }


        try {

            int certificateId =
                Integer.parseInt(
                    idParameter
                );


            Map<String, Object> certificate =
                getCertificate(
                    registerId,
                    certificateId
                );


            if (certificate == null) {

                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Certificate not found."
                );

                return;
            }


            serveFile(
                request,
                response,
                (String) certificate.get(
                    "file_path"
                ),
                (String) certificate.get(
                    "file_name"
                ),
                true
            );

        } catch (NumberFormatException e) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Invalid certificate ID."
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.sendError(
                HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                "Unable to download certificate."
            );
        }
    }


    // =========================================================
    // SERVE FILE
    // =========================================================

    private void serveFile(
            HttpServletRequest request,
            HttpServletResponse response,
            String relativePath,
            String originalFileName,
            boolean download)
            throws IOException {

        if (relativePath == null ||
            relativePath.trim().isEmpty()) {

            response.sendError(
                HttpServletResponse.SC_NOT_FOUND
            );

            return;
        }


        String uploadRoot =
            getUploadRoot(request);


        Path rootPath =
            Paths.get(
                uploadRoot
            ).toAbsolutePath()
            .normalize();


        String cleanRelativePath =
            relativePath.replace(
                "uploads/",
                ""
            );


        Path filePath =
            Paths.get(
                uploadRoot,
                cleanRelativePath
            ).toAbsolutePath()
            .normalize();


        // -----------------------------------------------------
        // SECURITY CHECK
        // -----------------------------------------------------

        if (!filePath.startsWith(rootPath)) {

            response.sendError(
                HttpServletResponse.SC_FORBIDDEN
            );

            return;
        }


        File file =
            filePath.toFile();


        if (!file.exists() ||
            !file.isFile()) {

            response.sendError(
                HttpServletResponse.SC_NOT_FOUND
            );

            return;
        }


        // -----------------------------------------------------
        // CONTENT TYPE
        // -----------------------------------------------------

        String contentType =
            request.getServletContext()
                .getMimeType(
                    file.getName()
                );


        if (contentType == null) {

            contentType =
                "application/octet-stream";
        }


        response.setContentType(
            contentType
        );


        response.setContentLengthLong(
            file.length()
        );


        // -----------------------------------------------------
        // CONTENT DISPOSITION
        // -----------------------------------------------------

        String safeFileName =
            originalFileName
                .replace("\"", "")
                .replace("\r", "")
                .replace("\n", "");


        if (download) {

            response.setHeader(
                "Content-Disposition",
                "attachment; filename=\""
                + safeFileName
                + "\""
            );

        } else {

            response.setHeader(
                "Content-Disposition",
                "inline; filename=\""
                + safeFileName
                + "\""
            );
        }


        // -----------------------------------------------------
        // SEND FILE
        // -----------------------------------------------------

        try (
            InputStream input =
                Files.newInputStream(
                    file.toPath()
                );

            OutputStream output =
                response.getOutputStream()
        ) {

            byte[] buffer =
                new byte[8192];

            int bytesRead;

            while (
                (bytesRead =
                    input.read(buffer)) != -1
            ) {

                output.write(
                    buffer,
                    0,
                    bytesRead
                );
            }
        }
    }


    // =========================================================
    // DELETE PHYSICAL FILE
    // =========================================================

    private void deletePhysicalFile(
            HttpServletRequest request,
            String relativePath) {

        if (relativePath == null ||
            relativePath.trim().isEmpty()) {

            return;
        }


        try {

            String uploadRoot =
                getUploadRoot(request);


            Path rootPath =
                Paths.get(
                    uploadRoot
                ).toAbsolutePath()
                .normalize();


            String cleanRelativePath =
                relativePath.replace(
                    "uploads/",
                    ""
                );


            Path filePath =
                Paths.get(
                    uploadRoot,
                    cleanRelativePath
                ).toAbsolutePath()
                .normalize();


            if (!filePath.startsWith(rootPath)) {

                return;
            }


            Files.deleteIfExists(
                filePath
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }


    // =========================================================
    // GET FILE NAME
    // =========================================================

    private String getFileName(
            Part part) {

        String contentDisposition =
            part.getHeader(
                "content-disposition"
            );


        if (contentDisposition == null) {

            return null;
        }


        for (
            String token :
            contentDisposition.split(";")
        ) {

            token =
                token.trim();


            if (token.startsWith(
                    "filename="
                )) {

                String fileName =
                    token.substring(
                        token.indexOf("=") + 1
                    ).trim();


                if (fileName.startsWith("\"") &&
                    fileName.endsWith("\"")) {

                    fileName =
                        fileName.substring(
                            1,
                            fileName.length() - 1
                        );
                }


                // Handle Windows path

                fileName =
                    new File(
                        fileName
                    ).getName();


                return fileName;
            }
        }


        return null;
    }


    // =========================================================
    // GET EXTENSION
    // =========================================================

    private String getExtension(
            String fileName) {

        int index =
            fileName.lastIndexOf(".");


        if (index == -1) {

            return "";
        }


        return fileName
            .substring(index)
            .toLowerCase();
    }


    // =========================================================
    // RESUME VALIDATION
    // =========================================================

    private boolean isResumeFile(
            String fileName) {

        String extension =
            getExtension(fileName);


        return extension.equals(".pdf");
    }


    // =========================================================
    // CERTIFICATE VALIDATION
    // =========================================================

    private boolean isCertificateFile(
            String fileName) {

        String extension =
            getExtension(fileName);


        return extension.equals(".pdf")
            || extension.equals(".jpg")
            || extension.equals(".jpeg")
            || extension.equals(".png");
    }


    // =========================================================
    // FORWARD WITH ERROR
    // =========================================================

    private void forwardWithError(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId,
            String error)
            throws ServletException, IOException {

        request.setAttribute(
            "error",
            error
        );


        try {

            loadPageData(
                request,
                registerId
            );

        } catch (Exception e) {

            e.printStackTrace();
        }


        request.getRequestDispatcher(
            "/resume-certificates.jsp"
        ).forward(
            request,
            response
        );
    }


    // =========================================================
    // HELPER
    // =========================================================

    private String getLastStoredFileName(
            HttpServletRequest request,
            String originalFileName) {

        /*
         * This method is only a safety helper.
         * It returns a random-looking placeholder path
         * and does not affect normal uploading.
         */

        return UUID.randomUUID().toString()
            + getExtension(originalFileName);
    }
}