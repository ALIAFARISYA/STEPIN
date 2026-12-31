package umt.stepin.dao;

import umt.stepin.util.DBConnection;
import java.sql.*;
import java.util.*;

public class AdminDAO {

    // Dashboard statistics
    public Map<String, Integer> getDashboardStats() throws SQLException {
        Map<String, Integer> stats = new LinkedHashMap<>();

        try (Connection con = DBConnection.getConnection()) {
            stats.put("students", count(con,
                "SELECT COUNT(*) FROM User WHERE Role='Student'"));

            stats.put("employers", count(con,
                "SELECT COUNT(*) FROM User WHERE Role='Employer'"));

            stats.put("listings", count(con,
                "SELECT COUNT(*) FROM InternshipListing"));

            stats.put("reviews", count(con,
                "SELECT COUNT(*) FROM Review"));
        }

        return stats;
    }

    private int count(Connection con, String sql) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    // View Student and Employer accounts
    public List<Map<String, Object>> getAccounts() throws SQLException {
        List<Map<String, Object>> accounts = new ArrayList<>();

        String sql = "SELECT UserID, FullName, Email, Role, CreatedAt "
                   + "FROM User WHERE Role IN ('Student', 'Employer') "
                   + "ORDER BY CreatedAt DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("userId", rs.getInt("UserID"));
                row.put("fullName", rs.getString("FullName"));
                row.put("email", rs.getString("Email"));
                row.put("role", rs.getString("Role"));
                row.put("createdAt", rs.getTimestamp("CreatedAt"));

                accounts.add(row);
            }
        }

        return accounts;
    }

    // View internship listings
    public List<Map<String, Object>> getListings() throws SQLException {
        List<Map<String, Object>> listings = new ArrayList<>();

        String sql = "SELECT ListingID, JobTitle, Location, Status "
                   + "FROM InternshipListing ORDER BY ListingID DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("listingId", rs.getInt("ListingID"));
                row.put("jobTitle", rs.getString("JobTitle"));
                row.put("location", rs.getString("Location"));
                row.put("status", rs.getString("Status"));

                listings.add(row);
            }
        }

        return listings;
    }

    // Update internship listing status
    public boolean updateListingStatus(int listingId, String status)
            throws SQLException {

        String sql = "UPDATE InternshipListing SET Status=? "
                   + "WHERE ListingID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, listingId);

            return ps.executeUpdate() > 0;
        }
    }

    // View reviews
    public List<Map<String, Object>> getReviews() throws SQLException {
        List<Map<String, Object>> reviews = new ArrayList<>();

        String sql =
            "SELECT r.ReviewID, r.Rating, r.ReviewText, r.Status, "
          + "u.FullName AS StudentName, i.JobTitle "
          + "FROM Review r "
          + "JOIN Student s ON r.StudentID = s.StudentID "
          + "JOIN User u ON s.UserID = u.UserID "
          + "JOIN InternshipListing i ON r.ListingID = i.ListingID "
          + "ORDER BY r.ReviewID DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();

                row.put("reviewId", rs.getInt("ReviewID"));
                row.put("rating", rs.getInt("Rating"));
                row.put("reviewText", rs.getString("ReviewText"));
                row.put("status", rs.getString("Status"));
                row.put("studentName", rs.getString("StudentName"));
                row.put("jobTitle", rs.getString("JobTitle"));

                reviews.add(row);
            }
        }

        return reviews;
    }

    // Approve or reject review
    public boolean moderateReview(int reviewId, String status,
                                  int adminUserId) throws SQLException {

        String sql = "UPDATE Review SET Status=?, ModeratedBy=? "
                   + "WHERE ReviewID=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, adminUserId);
            ps.setInt(3, reviewId);

            return ps.executeUpdate() > 0;
        }
    }
}