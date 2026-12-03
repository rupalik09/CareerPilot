package com.careerpilot.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.careerpilot.util.DBConnection;

@WebServlet("/WishlistServlet")
public class WishlistServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // =====================================================
    // GET
    // =====================================================

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // -------------------------------------------------
        // CHECK LOGIN
        // -------------------------------------------------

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

        // -------------------------------------------------
        // SEARCH
        // -------------------------------------------------

        String search = request.getParameter("search");

        if (search == null) {
            search = "";
        }

        search = search.trim();

        // -------------------------------------------------
        // PRIORITY FILTER
        // -------------------------------------------------

        String priority = request.getParameter("priority");

        if (priority == null) {
            priority = "";
        }

        priority = priority.trim();

        // -------------------------------------------------
        // EDIT
        // -------------------------------------------------

        String action = request.getParameter("action");

        if ("edit".equals(action)) {

            String idParameter =
                    request.getParameter("id");

            if (idParameter == null ||
                    idParameter.trim().isEmpty()) {

                response.sendRedirect(
                        request.getContextPath()
                                + "/WishlistServlet"
                );

                return;
            }

            try {

                int wishlistId =
                        Integer.parseInt(idParameter);

                WishlistCompany company =
                        getWishlistCompany(
                                registerId,
                                wishlistId
                        );

                if (company == null) {

                    request.setAttribute(
                            "error",
                            "Wishlist company not found."
                    );

                } else {

                    request.setAttribute(
                            "editCompany",
                            company
                    );
                }

            } catch (NumberFormatException e) {

                request.setAttribute(
                        "error",
                        "Invalid wishlist ID."
                );

            } catch (Exception e) {

                e.printStackTrace();

                request.setAttribute(
                        "error",
                        "Unable to load wishlist company."
                );
            }
        }

        // -------------------------------------------------
        // LOAD COMPANIES
        // -------------------------------------------------

        try {

            List<WishlistCompany> companies =
                    getWishlistCompanies(
                            registerId,
                            search,
                            priority
                    );

            request.setAttribute(
                    "companies",
                    companies
            );

            request.setAttribute(
                    "search",
                    search
            );

            request.setAttribute(
                    "priority",
                    priority
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Unable to load wishlist companies."
            );
        }

        // -------------------------------------------------
        // OPEN JSP
        // -------------------------------------------------

        request.getRequestDispatcher(
                "/wishlist.jsp"
        ).forward(
                request,
                response
        );
    }

    // =====================================================
    // POST
    // ADD / UPDATE / DELETE
    // =====================================================

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // -------------------------------------------------
        // CHECK LOGIN
        // -------------------------------------------------

        HttpSession session =
                request.getSession(false);

        if (session == null ||
                session.getAttribute("register_id") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login.jsp"
            );

            return;
        }

        int registerId =
                (Integer) session.getAttribute("register_id");

        // -------------------------------------------------
        // ACTION
        // -------------------------------------------------

        String action =
                request.getParameter("action");

        // =================================================
        // DELETE
        // =================================================

        if ("delete".equals(action)) {

            deleteWishlistCompany(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // =================================================
        // FORM DATA
        // =================================================

        String wishlistId =
                request.getParameter("wishlist_id");

        String companyName =
                request.getParameter("company_name");

        String targetRole =
                request.getParameter("target_role");

        String companyWebsite =
                request.getParameter("company_website");

        String priority =
                request.getParameter("priority");

        String notes =
                request.getParameter("notes");

        // =================================================
        // VALIDATION
        // =================================================

        if (companyName == null ||
                companyName.trim().isEmpty()) {

            request.setAttribute(
                    "error",
                    "Please enter a company name."
            );

            forwardWithCompanies(
                    request,
                    response,
                    registerId
            );

            return;
        }

        // -------------------------------------------------
        // DEFAULT PRIORITY
        // -------------------------------------------------

        if (priority == null ||
                priority.trim().isEmpty()) {

            priority = "Medium";
        }

        try {

            // =================================================
            // UPDATE
            // =================================================

            if (wishlistId != null &&
                    !wishlistId.trim().isEmpty()) {

                int id =
                        Integer.parseInt(wishlistId);

                String sql =
                        "UPDATE wishlist_companies SET "
                                + "company_name = ?, "
                                + "target_role = ?, "
                                + "company_website = ?, "
                                + "priority = ?, "
                                + "notes = ? "
                                + "WHERE wishlist_id = ? "
                                + "AND register_id = ?";

                try (
                        Connection conn =
                                DBConnection.getConnection();

                        PreparedStatement ps =
                                conn.prepareStatement(sql)
                ) {

                    ps.setString(
                            1,
                            companyName.trim()
                    );

                    ps.setString(
                            2,
                            cleanValue(targetRole)
                    );

                    ps.setString(
                            3,
                            cleanValue(companyWebsite)
                    );

                    ps.setString(
                            4,
                            priority.trim()
                    );

                    ps.setString(
                            5,
                            cleanValue(notes)
                    );

                    ps.setInt(
                            6,
                            id
                    );

                    ps.setInt(
                            7,
                            registerId
                    );

                    int rows =
                            ps.executeUpdate();

                    if (rows == 0) {

                        request.setAttribute(
                                "error",
                                "Company not found or you do not have permission to edit it."
                        );

                        forwardWithCompanies(
                                request,
                                response,
                                registerId
                        );

                        return;
                    }
                }

                response.sendRedirect(
                        request.getContextPath()
                                + "/WishlistServlet"
                );

                return;
            }

            // =================================================
            // INSERT
            // =================================================

            String sql =
                    "INSERT INTO wishlist_companies "
                            + "(register_id, company_name, target_role, "
                            + "company_website, priority, notes) "
                            + "VALUES (?, ?, ?, ?, ?, ?)";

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
                        companyName.trim()
                );

                ps.setString(
                        3,
                        cleanValue(targetRole)
                );

                ps.setString(
                        4,
                        cleanValue(companyWebsite)
                );

                ps.setString(
                        5,
                        priority.trim()
                );

                ps.setString(
                        6,
                        cleanValue(notes)
                );

                ps.executeUpdate();
            }

            response.sendRedirect(
                    request.getContextPath()
                            + "/WishlistServlet"
            );

        } catch (NumberFormatException e) {

            request.setAttribute(
                    "error",
                    "Invalid wishlist ID."
            );

            forwardWithCompanies(
                    request,
                    response,
                    registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Something went wrong while saving the company."
            );

            forwardWithCompanies(
                    request,
                    response,
                    registerId
            );
        }
    }

    // =====================================================
    // CLEAN VALUE
    // =====================================================

    private String cleanValue(String value) {

        if (value == null ||
                value.trim().isEmpty()) {

            return null;
        }

        return value.trim();
    }

    // =====================================================
    // GET ALL WISHLIST COMPANIES
    // =====================================================

    private List<WishlistCompany> getWishlistCompanies(
            int registerId,
            String search,
            String priority)
            throws Exception {

        List<WishlistCompany> companies =
                new ArrayList<WishlistCompany>();

        String sql =
                "SELECT wishlist_id, company_name, "
                        + "target_role, company_website, priority, "
                        + "notes, created_at "
                        + "FROM wishlist_companies "
                        + "WHERE register_id = ? "
                        + "AND ("
                        + "company_name LIKE ? "
                        + "OR target_role LIKE ?"
                        + ") "
                        + "AND ("
                        + "? = '' "
                        + "OR priority = ?"
                        + ") "
                        + "ORDER BY "
                        + "CASE priority "
                        + "WHEN 'High' THEN 1 "
                        + "WHEN 'Medium' THEN 2 "
                        + "WHEN 'Low' THEN 3 "
                        + "ELSE 4 END, "
                        + "created_at DESC";

        String searchPattern =
                "%" + search + "%";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            int index = 1;

            // register_id
            ps.setInt(
                    index++,
                    registerId
            );

            // company search
            ps.setString(
                    index++,
                    searchPattern
            );

            // role search
            ps.setString(
                    index++,
                    searchPattern
            );

            // priority filter
            ps.setString(
                    index++,
                    priority
            );

            ps.setString(
                    index++,
                    priority
            );

            try (
                    ResultSet rs =
                            ps.executeQuery()
            ) {

                while (rs.next()) {

                    WishlistCompany company =
                            new WishlistCompany();

                    company.setWishlistId(
                            rs.getInt(
                                    "wishlist_id"
                            )
                    );

                    company.setCompanyName(
                            rs.getString(
                                    "company_name"
                            )
                    );

                    company.setTargetRole(
                            rs.getString(
                                    "target_role"
                            )
                    );

                    company.setCompanyWebsite(
                            rs.getString(
                                    "company_website"
                            )
                    );

                    company.setPriority(
                            rs.getString(
                                    "priority"
                            )
                    );

                    company.setNotes(
                            rs.getString(
                                    "notes"
                            )
                    );

                    company.setCreatedAt(
                            rs.getTimestamp(
                                    "created_at"
                            )
                    );

                    companies.add(company);
                }
            }
        }

        return companies;
    }

    // =====================================================
    // GET ONE COMPANY
    // =====================================================

    private WishlistCompany getWishlistCompany(
            int registerId,
            int wishlistId)
            throws Exception {

        String sql =
                "SELECT wishlist_id, company_name, "
                        + "target_role, company_website, priority, "
                        + "notes, created_at "
                        + "FROM wishlist_companies "
                        + "WHERE wishlist_id = ? "
                        + "AND register_id = ?";

        try (
                Connection conn =
                        DBConnection.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setInt(
                    1,
                    wishlistId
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

                    WishlistCompany company =
                            new WishlistCompany();

                    company.setWishlistId(
                            rs.getInt(
                                    "wishlist_id"
                            )
                    );

                    company.setCompanyName(
                            rs.getString(
                                    "company_name"
                            )
                    );

                    company.setTargetRole(
                            rs.getString(
                                    "target_role"
                            )
                    );

                    company.setCompanyWebsite(
                            rs.getString(
                                    "company_website"
                            )
                    );

                    company.setPriority(
                            rs.getString(
                                    "priority"
                            )
                    );

                    company.setNotes(
                            rs.getString(
                                    "notes"
                            )
                    );

                    company.setCreatedAt(
                            rs.getTimestamp(
                                    "created_at"
                            )
                    );

                    return company;
                }
            }
        }

        return null;
    }

    // =====================================================
    // DELETE
    // =====================================================

    private void deleteWishlistCompany(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        String idParameter =
                request.getParameter("wishlist_id");

        if (idParameter == null ||
                idParameter.trim().isEmpty()) {

            response.sendRedirect(
                    request.getContextPath()
                            + "/WishlistServlet"
            );

            return;
        }

        try {

            int wishlistId =
                    Integer.parseInt(idParameter);

            String sql =
                    "DELETE FROM wishlist_companies "
                            + "WHERE wishlist_id = ? "
                            + "AND register_id = ?";

            try (
                    Connection conn =
                            DBConnection.getConnection();

                    PreparedStatement ps =
                            conn.prepareStatement(sql)
            ) {

                ps.setInt(
                        1,
                        wishlistId
                );

                ps.setInt(
                        2,
                        registerId
                );

                int rows =
                        ps.executeUpdate();

                if (rows == 0) {

                    request.setAttribute(
                            "error",
                            "Company not found or you do not have permission to delete it."
                    );

                    forwardWithCompanies(
                            request,
                            response,
                            registerId
                    );

                    return;
                }
            }

            response.sendRedirect(
                    request.getContextPath()
                            + "/WishlistServlet"
            );

        } catch (NumberFormatException e) {

            request.setAttribute(
                    "error",
                    "Invalid wishlist ID."
            );

            forwardWithCompanies(
                    request,
                    response,
                    registerId
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Unable to delete wishlist company."
            );

            forwardWithCompanies(
                    request,
                    response,
                    registerId
            );
        }
    }

    // =====================================================
    // FORWARD WITH COMPANIES
    // =====================================================

    private void forwardWithCompanies(
            HttpServletRequest request,
            HttpServletResponse response,
            int registerId)
            throws ServletException, IOException {

        try {

            String search =
                    request.getParameter("search");

            if (search == null) {
                search = "";
            }

            search = search.trim();

            String priority =
                    request.getParameter("priority");

            if (priority == null) {
                priority = "";
            }

            priority = priority.trim();

            List<WishlistCompany> companies =
                    getWishlistCompanies(
                            registerId,
                            search,
                            priority
                    );

            request.setAttribute(
                    "companies",
                    companies
            );

            request.setAttribute(
                    "search",
                    search
            );

            request.setAttribute(
                    "priority",
                    priority
            );

        } catch (Exception e) {

            e.printStackTrace();

            request.setAttribute(
                    "error",
                    "Unable to load wishlist companies."
            );
        }

        request.getRequestDispatcher(
                "/wishlist.jsp"
        ).forward(
                request,
                response
        );
    }

    // =====================================================
    // MODEL
    // =====================================================

    public static class WishlistCompany {

        private int wishlistId;
        private String companyName;
        private String targetRole;
        private String companyWebsite;
        private String priority;
        private String notes;
        private java.sql.Timestamp createdAt;

        // -------------------------------------------------
        // WISHLIST ID
        // -------------------------------------------------

        public int getWishlistId() {
            return wishlistId;
        }

        public void setWishlistId(int wishlistId) {
            this.wishlistId = wishlistId;
        }

        // -------------------------------------------------
        // COMPANY NAME
        // -------------------------------------------------

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        // -------------------------------------------------
        // TARGET ROLE
        // -------------------------------------------------

        public String getTargetRole() {
            return targetRole;
        }

        public void setTargetRole(String targetRole) {
            this.targetRole = targetRole;
        }

        // -------------------------------------------------
        // COMPANY WEBSITE
        // -------------------------------------------------

        public String getCompanyWebsite() {
            return companyWebsite;
        }

        public void setCompanyWebsite(String companyWebsite) {
            this.companyWebsite = companyWebsite;
        }

        // -------------------------------------------------
        // PRIORITY
        // -------------------------------------------------

        public String getPriority() {
            return priority;
        }

        public void setPriority(String priority) {
            this.priority = priority;
        }

        // -------------------------------------------------
        // NOTES
        // -------------------------------------------------

        public String getNotes() {
            return notes;
        }

        public void setNotes(String notes) {
            this.notes = notes;
        }

        // -------------------------------------------------
        // CREATED AT
        // -------------------------------------------------

        public java.sql.Timestamp getCreatedAt() {
            return createdAt;
        }

        public void setCreatedAt(
                java.sql.Timestamp createdAt) {

            this.createdAt = createdAt;
        }
    }
}