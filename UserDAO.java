
package umt.stepin.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import umt.stepin.util.DBConnection;
import umt.stepin.util.PasswordUtil;

public class UserDAO {

    public boolean registerStudent(
            String name,
            String email,
            String password,
            String matricNo,
            String programme,
            String university) throws Exception {

        String sql = "INSERT INTO `User` "
                + "(FullName, Email, PasswordHash, Role) "
                + "VALUES (?, ?, ?, 'Student')";

        Connection con = DBConnection.getConnection();

        try {
            con.setAutoCommit(false);

            int userId;

            try (PreparedStatement ps =
                    con.prepareStatement(sql,
                    PreparedStatement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, PasswordUtil.hashPassword(password));
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new Exception("Unable to create account.");
                    }
                    userId = rs.getInt(1);
                }
            }

            String studentSql =
                "INSERT INTO Student "
                + "(UserID, MatricNo, Programme, UniversityName) "
                + "VALUES (?, ?, ?, ?)";

            int studentId;

            try (PreparedStatement ps =
                    con.prepareStatement(studentSql,
                    PreparedStatement.RETURN_GENERATED_KEYS)) {

                ps.setInt(1, userId);
                ps.setString(2, matricNo);
                ps.setString(3, programme);
                ps.setString(4, university);
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new Exception("Unable to create student profile.");
                    }
                    studentId = rs.getInt(1);
                }
            }

            try (PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Portfolio (StudentID, Summary) VALUES (?, '')")) {
                ps.setInt(1, studentId);
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
            con.close();
        }
    }

    public boolean registerEmployer(
            String name,
            String email,
            String password,
            String companyName,
            String website,
            String address) throws Exception {

        Connection con = DBConnection.getConnection();

        try {
            con.setAutoCommit(false);

            int userId;

            String userSql = "INSERT INTO `User` "
                    + "(FullName, Email, PasswordHash, Role) "
                    + "VALUES (?, ?, ?, 'Employer')";

            try (PreparedStatement ps = con.prepareStatement(
                    userSql, PreparedStatement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, PasswordUtil.hashPassword(password));
                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) {
                        throw new Exception("Unable to create account.");
                    }
                    userId = rs.getInt(1);
                }
            }

            String employerSql = "INSERT INTO Employer "
                    + "(UserID, CompanyName, CompanyWebsite, CompanyAddress) "
                    + "VALUES (?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(employerSql)) {
                ps.setInt(1, userId);
                ps.setString(2, companyName);
                ps.setString(3, website);
                ps.setString(4, address);
                ps.executeUpdate();
            }

            con.commit();
            return true;

        } catch (Exception e) {
            con.rollback();
            throw e;
        } finally {
            con.setAutoCommit(true);
            con.close();
        }
    }

    
        public int[] login(String email, String password) throws Exception {

            String sql = "SELECT UserID, Role, PasswordHash "
                    + "FROM `User` WHERE Email = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, email.trim());

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        String storedHash = rs.getString("PasswordHash");
                        String role = rs.getString("Role");

                        if (PasswordUtil.verifyPassword(password, storedHash)) {

                            return new int[] {
                                rs.getInt("UserID"),
                                roleToNumber(role)
                            };
                        }
                    }
                }
            }

            return null;
        }


    private int roleToNumber(String role) {
        switch (role) {
            case "Student": return 1;
            case "Employer": return 2;
            case "Administrator": return 3;
            default: return 0;
        }
    }
}
