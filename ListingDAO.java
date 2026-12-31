
package umt.stepin.dao;

import umt.stepin.model.InternshipListing;
import umt.stepin.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ListingDAO {

    // Get EmployerID based on logged-in UserID
    public int getEmployerID(int userID) throws SQLException {

        String sql = "SELECT EmployerID FROM Employer WHERE UserID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("EmployerID");
                }
            }
        }

        return -1;
    }

    // READ: Get employer's own listings
    public List<InternshipListing> getListings(int employerID)
            throws SQLException {

        List<InternshipListing> listings = new ArrayList<>();

        String sql = "SELECT * FROM InternshipListing "
                   + "WHERE EmployerID = ? ORDER BY CreatedAt DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employerID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    InternshipListing listing = new InternshipListing();

                    listing.setListingID(rs.getInt("ListingID"));
                    listing.setEmployerID(rs.getInt("EmployerID"));
                    listing.setJobTitle(rs.getString("JobTitle"));
                    listing.setDescription(rs.getString("Description"));
                    listing.setLocation(rs.getString("Location"));
                    listing.setWorkMode(rs.getString("WorkMode"));
                    listing.setDuration(rs.getString("Duration"));
                    listing.setStipend(rs.getDouble("Stipend"));
                    listing.setRequirements(rs.getString("Requirements"));
                    listing.setApplicationDeadline(
                        rs.getDate("ApplicationDeadline"));
                    listing.setStatus(rs.getString("Status"));

                    listings.add(listing);
                }
            }
        }

        return listings;
    }

    // READ: Get one listing belonging to this employer
    public InternshipListing getListingByID(int listingID, int employerID)
            throws SQLException {

        String sql = "SELECT * FROM InternshipListing "
                   + "WHERE ListingID = ? AND EmployerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, listingID);
            ps.setInt(2, employerID);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    InternshipListing listing = new InternshipListing();

                    listing.setListingID(rs.getInt("ListingID"));
                    listing.setEmployerID(rs.getInt("EmployerID"));
                    listing.setJobTitle(rs.getString("JobTitle"));
                    listing.setDescription(rs.getString("Description"));
                    listing.setLocation(rs.getString("Location"));
                    listing.setWorkMode(rs.getString("WorkMode"));
                    listing.setDuration(rs.getString("Duration"));
                    listing.setStipend(rs.getDouble("Stipend"));
                    listing.setRequirements(rs.getString("Requirements"));
                    listing.setApplicationDeadline(
                        rs.getDate("ApplicationDeadline"));
                    listing.setStatus(rs.getString("Status"));

                    return listing;
                }
            }
        }

        return null;
    }

    // CREATE: Add new listing
    public boolean addListing(InternshipListing listing)
            throws SQLException {

        String sql = "INSERT INTO InternshipListing "
                + "(EmployerID, JobTitle, Description, Location, "
                + "WorkMode, Duration, Stipend, Requirements, "
                + "ApplicationDeadline) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, listing.getEmployerID());
            ps.setString(2, listing.getJobTitle());
            ps.setString(3, listing.getDescription());
            ps.setString(4, listing.getLocation());
            ps.setString(5, listing.getWorkMode());
            ps.setString(6, listing.getDuration());
            ps.setDouble(7, listing.getStipend());
            ps.setString(8, listing.getRequirements());
            ps.setDate(9, listing.getApplicationDeadline());

            return ps.executeUpdate() > 0;
        }
    }

    // UPDATE: Update own listing
    public boolean updateListing(InternshipListing listing)
            throws SQLException {

        String sql = "UPDATE InternshipListing SET "
                + "JobTitle = ?, Description = ?, Location = ?, "
                + "WorkMode = ?, Duration = ?, Stipend = ?, "
                + "Requirements = ?, ApplicationDeadline = ? "
                + "WHERE ListingID = ? AND EmployerID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, listing.getJobTitle());
            ps.setString(2, listing.getDescription());
            ps.setString(3, listing.getLocation());
            ps.setString(4, listing.getWorkMode());
            ps.setString(5, listing.getDuration());
            ps.setDouble(6, listing.getStipend());
            ps.setString(7, listing.getRequirements());
            ps.setDate(8, listing.getApplicationDeadline());
            ps.setInt(9, listing.getListingID());
            ps.setInt(10, listing.getEmployerID());

            return ps.executeUpdate() > 0;
        }
    }
}
