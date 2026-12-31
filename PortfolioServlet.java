
package umt.stepin.controller;

import umt.stepin.dao.PortfolioDAO;
import umt.stepin.model.StudentProfile;
import umt.stepin.model.Skill;
import umt.stepin.model.Project;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/portfolio")
public class PortfolioServlet extends HttpServlet {

    private final PortfolioDAO dao = new PortfolioDAO();

    // Check student login
    private Integer checkStudent(
            HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null ||
            !"Student".equals(session.getAttribute("role"))) {

            response.sendRedirect(
                request.getContextPath() + "/login.jsp");

            return null;
        }

        return (Integer) session.getAttribute("userId");
    }


    // Display portfolio
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Integer userID = checkStudent(request, response);

        if (userID == null) {
            return;
        }

        try {

            StudentProfile profile = dao.getProfile(userID);

            if (profile == null) {
                response.sendError(
                    HttpServletResponse.SC_NOT_FOUND,
                    "Student portfolio not found.");
                return;
            }

            int portfolioID = profile.getPortfolioId();

            List<Skill> skills = dao.getSkills(portfolioID);
            List<Project> projects = dao.getProjects(portfolioID);

            request.setAttribute("profile", profile);
            request.setAttribute("skills", skills);
            request.setAttribute("projects", projects);

            request.getRequestDispatcher(
                "/WEB-INF/views/portfolio.jsp")
                .forward(request, response);

        } catch (SQLException e) {

            e.printStackTrace();

            request.setAttribute(
                "errorMessage",
                "Unable to load portfolio.");

            request.getRequestDispatcher(
                "/WEB-INF/views/portfolio.jsp")
                .forward(request, response);
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Integer userID = checkStudent(request, response);

        if (userID == null) {
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        if ("updateSummary".equals(action)) {

            String summary = request.getParameter("summary");

            if (summary == null) {
                summary = "";
            }

            if (summary.length() > 1500) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/portfolio?error=profile");
                return;
            }

            try {

                boolean updated =
                    dao.updateSummary(userID, summary.trim());

                if (updated) {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/portfolio?success=profile");
                } else {
                    response.sendRedirect(
                        request.getContextPath()
                        + "/portfolio?error=profile");
                }

            } catch (SQLException e) {

                e.printStackTrace();

                response.sendRedirect(
                    request.getContextPath()
                    + "/portfolio?error=profile");
            }

        } else {

            response.sendRedirect(
                request.getContextPath() + "/portfolio");
        }
    }
}
