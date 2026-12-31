
package umt.stepin.dao;

import umt.stepin.model.Project;
import umt.stepin.model.Skill;
import umt.stepin.model.StudentProfile;
import umt.stepin.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PortfolioDAO {

    // =========================================
    // GET PORTFOLIO ID FOR LOGGED-IN STUDENT
    // =========================================

    public int getPortfolioID(int userID) throws SQLException {

        String sql =
            "SELECT p.PortfolioID " +
            "FROM Portfolio p " +
            "JOIN Student s ON p.StudentID = s.StudentID " +
            "JOIN `User` u ON s.UserID = u.UserID " +
            "WHERE u.UserID = ? AND u.Role = 'Student'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("PortfolioID");
                }
            }
        }

        return -1;
    }


    // =========================================
    // GET STUDENT PROFILE
    // =========================================

    public StudentProfile getProfile(int userID)
            throws SQLException {

        String sql =
            "SELECT p.PortfolioID, u.FullName, u.Email, " +
            "s.MatricNo, s.Programme, s.UniversityName, p.Summary " +
            "FROM Portfolio p " +
            "JOIN Student s ON p.StudentID = s.StudentID " +
            "JOIN `User` u ON s.UserID = u.UserID " +
            "WHERE u.UserID = ? AND u.Role = 'Student'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userID);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    StudentProfile profile = new StudentProfile();

                    profile.setPortfolioId(
                        rs.getInt("PortfolioID"));

                    profile.setFullName(
                        rs.getString("FullName"));

                    profile.setEmail(
                        rs.getString("Email"));

                    profile.setMatricNo(
                        rs.getString("MatricNo"));

                    profile.setProgramme(
                        rs.getString("Programme"));

                    profile.setUniversityName(
                        rs.getString("UniversityName"));

                    profile.setSummary(
                        rs.getString("Summary"));

                    return profile;
                }
            }
        }

        return null;
    }


    // =========================================
    // UPDATE STUDENT SUMMARY
    // =========================================

    public boolean updateSummary(int userID, String summary)
            throws SQLException {

        String sql =
            "UPDATE Portfolio p " +
            "JOIN Student s ON p.StudentID = s.StudentID " +
            "JOIN `User` u ON s.UserID = u.UserID " +
            "SET p.Summary = ? " +
            "WHERE u.UserID = ? AND u.Role = 'Student'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, summary);
            ps.setInt(2, userID);

            return ps.executeUpdate() > 0;
        }
    }


    // =========================================
    // GET STUDENT SKILLS
    // =========================================

    public List<Skill> getSkills(int portfolioID)
            throws SQLException {

        List<Skill> list = new ArrayList<>();

        String sql =
            "SELECT s.SkillID, s.SkillName, ps.ProficiencyLevel " +
            "FROM PortfolioSkill ps " +
            "JOIN Skill s ON ps.SkillID = s.SkillID " +
            "WHERE ps.PortfolioID = ? " +
            "ORDER BY s.SkillName";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, portfolioID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Skill skill = new Skill();

                    skill.setSkillId(
                        rs.getInt("SkillID"));

                    skill.setSkillName(
                        rs.getString("SkillName"));

                    skill.setProficiencyLevel(
                        rs.getString("ProficiencyLevel"));

                    list.add(skill);
                }
            }
        }

        return list;
    }


    // =========================================
    // ADD SKILL TO LOGGED-IN STUDENT
    // =========================================

    public void addSkill(int userID, String skillName, String level)
            throws SQLException {

        String cleanName = skillName == null ? "" : skillName.trim();

        if (cleanName.isEmpty()) {
            throw new SQLException("Skill name is required.");
        }

        validateLevel(level);

        int portfolioID = getPortfolioID(userID);

        if (portfolioID == -1) {
            throw new SQLException("Student portfolio not found.");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                int skillID = findOrCreateSkill(con, cleanName);

                String sql =
                    "INSERT INTO PortfolioSkill " +
                    "(PortfolioID, SkillID, ProficiencyLevel) " +
                    "VALUES (?, ?, ?)";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setInt(1, portfolioID);
                    ps.setInt(2, skillID);
                    ps.setString(3, level);

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException ex) {

                con.rollback();

                if (ex.getErrorCode() == 1062) {
                    throw new SQLException(
                        "This skill is already in your portfolio.");
                }

                throw ex;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }


    // =========================================
    // UPDATE STUDENT SKILL
    // =========================================

    public void updateSkill(
            int userID,
            int skillID,
            String skillName,
            String level) throws SQLException {

        String cleanName = skillName == null ? "" : skillName.trim();

        if (cleanName.isEmpty()) {
            throw new SQLException("Skill name is required.");
        }

        validateLevel(level);

        int portfolioID = getPortfolioID(userID);

        if (portfolioID == -1) {
            throw new SQLException("Student portfolio not found.");
        }

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {

                // Confirm this skill belongs to the student's portfolio
                String checkSQL =
                    "SELECT COUNT(*) FROM PortfolioSkill " +
                    "WHERE PortfolioID = ? AND SkillID = ?";

                try (PreparedStatement check =
                        con.prepareStatement(checkSQL)) {

                    check.setInt(1, portfolioID);
                    check.setInt(2, skillID);

                    try (ResultSet rs = check.executeQuery()) {

                        rs.next();

                        if (rs.getInt(1) == 0) {
                            throw new SQLException(
                                "Skill does not belong to your portfolio.");
                        }
                    }
                }

                int newSkillID = findOrCreateSkill(con, cleanName);

                if (newSkillID == skillID) {

                    String updateSQL =
                        "UPDATE PortfolioSkill " +
                        "SET ProficiencyLevel = ? " +
                        "WHERE PortfolioID = ? AND SkillID = ?";

                    try (PreparedStatement ps =
                            con.prepareStatement(updateSQL)) {

                        ps.setString(1, level);
                        ps.setInt(2, portfolioID);
                        ps.setInt(3, skillID);

                        ps.executeUpdate();
                    }

                } else {

                    String updateSQL =
                        "UPDATE PortfolioSkill " +
                        "SET SkillID = ?, ProficiencyLevel = ? " +
                        "WHERE PortfolioID = ? AND SkillID = ?";

                    try (PreparedStatement ps =
                            con.prepareStatement(updateSQL)) {

                        ps.setInt(1, newSkillID);
                        ps.setString(2, level);
                        ps.setInt(3, portfolioID);
                        ps.setInt(4, skillID);

                        ps.executeUpdate();
                    }
                }

                con.commit();

            } catch (SQLException ex) {

                con.rollback();

                if (ex.getErrorCode() == 1062) {
                    throw new SQLException(
                        "That skill already exists in your portfolio.");
                }

                throw ex;

            } finally {
                con.setAutoCommit(true);
            }
        }
    }


    // =========================================
    // GET OR CREATE SHARED SKILL
    // =========================================

    private int findOrCreateSkill(Connection con, String skillName)
            throws SQLException {

        String findSQL =
            "SELECT SkillID FROM Skill " +
            "WHERE LOWER(SkillName) = LOWER(?)";

        try (PreparedStatement ps = con.prepareStatement(findSQL)) {

            ps.setString(1, skillName);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("SkillID");
                }
            }
        }

        String insertSQL =
            "INSERT INTO Skill (SkillName) VALUES (?)";

        try (PreparedStatement ps = con.prepareStatement(
                insertSQL, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, skillName);
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Unable to create skill.");
    }


    // =========================================
    // VALIDATE PROFICIENCY LEVEL
    // =========================================

    private void validateLevel(String level) throws SQLException {

        if (level == null ||
            !(level.equals("Beginner") ||
              level.equals("Intermediate") ||
              level.equals("Advanced") ||
              level.equals("Expert"))) {

            throw new SQLException("Invalid proficiency level.");
        }
    }


    // =========================================
    // GET STUDENT PROJECTS
    // =========================================

    public List<Project> getProjects(int portfolioID)
            throws SQLException {

        List<Project> list = new ArrayList<>();

        String sql =
            "SELECT ProjectID, ProjectTitle, Description, " +
            "Technologies, ProjectURL " +
            "FROM Project " +
            "WHERE PortfolioID = ? " +
            "ORDER BY ProjectID DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, portfolioID);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Project project = new Project();

                    project.setProjectId(
                        rs.getInt("ProjectID"));

                    project.setProjectTitle(
                        rs.getString("ProjectTitle"));

                    project.setDescription(
                        rs.getString("Description"));

                    project.setTechnologies(
                        rs.getString("Technologies"));

                    project.setProjectURL(
                        rs.getString("ProjectURL"));

                    list.add(project);
                }
            }
        }

        return list;
    }


    // =========================================
    // ADD PROJECT
    // =========================================

    public void addProject(int userID, Project project)
            throws SQLException {

        int portfolioID = getPortfolioID(userID);

        if (portfolioID == -1) {
            throw new SQLException("Student portfolio not found.");
        }

        validateProject(project);

        String sql =
            "INSERT INTO Project " +
            "(PortfolioID, ProjectTitle, Description, " +
            "Technologies, ProjectURL) " +
            "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, portfolioID);
            ps.setString(2, project.getProjectTitle().trim());
            ps.setString(3, project.getDescription().trim());
            ps.setString(4, emptyToNull(project.getTechnologies()));
            ps.setString(5, emptyToNull(project.getProjectURL()));

            ps.executeUpdate();
        }
    }


    // =========================================
    // UPDATE PROJECT
    // =========================================

    public void updateProject(int userID, Project project)
            throws SQLException {

        int portfolioID = getPortfolioID(userID);

        if (portfolioID == -1) {
            throw new SQLException("Student portfolio not found.");
        }

        validateProject(project);

        String sql =
            "UPDATE Project SET " +
            "ProjectTitle = ?, Description = ?, " +
            "Technologies = ?, ProjectURL = ? " +
            "WHERE ProjectID = ? AND PortfolioID = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, project.getProjectTitle().trim());
            ps.setString(2, project.getDescription().trim());
            ps.setString(3, emptyToNull(project.getTechnologies()));
            ps.setString(4, emptyToNull(project.getProjectURL()));
            ps.setInt(5, project.getProjectId());
            ps.setInt(6, portfolioID);

            int updated = ps.executeUpdate();

            if (updated == 0) {
                throw new SQLException(
                    "Project not found in your portfolio.");
            }
        }
    }


    // =========================================
    // VALIDATE PROJECT
    // =========================================

    private void validateProject(Project project)
            throws SQLException {

        if (project == null ||
            project.getProjectTitle() == null ||
            project.getProjectTitle().trim().isEmpty() ||
            project.getDescription() == null ||
            project.getDescription().trim().isEmpty()) {

            throw new SQLException(
                "Project title and description are required.");
        }
    }


    // =========================================
    // EMPTY STRING TO NULL
    // =========================================

    private String emptyToNull(String value) {

        return value == null || value.trim().isEmpty()
            ? null : value.trim();
    }
}
