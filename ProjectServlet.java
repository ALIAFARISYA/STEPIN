
package umt.stepin.controller;

import umt.stepin.dao.PortfolioDAO;
import umt.stepin.model.Project;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/projects")
public class ProjectServlet extends HttpServlet {

    private final PortfolioDAO dao = new PortfolioDAO();

    // Check student session
    private Integer getStudentUserID(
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


    // Add or update project
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Integer userID = getStudentUserID(request, response);

        if (userID == null) {
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        String title = request.getParameter("projectTitle");
        String description = request.getParameter("description");
        String technologies = request.getParameter("technologies");
        String projectURL = request.getParameter("projectURL");

        try {

            if (title == null || title.trim().isEmpty() ||
                description == null || description.trim().isEmpty()) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/portfolio?error=project");

                return;
            }

            Project project = new Project();

            project.setProjectTitle(title.trim());
            project.setDescription(description.trim());
            project.setTechnologies(technologies);
            project.setProjectURL(projectURL);


            if ("add".equals(action)) {

                dao.addProject(userID, project);

            } else if ("update".equals(action)) {

                String projectIDText =
                    request.getParameter("projectId");

                if (projectIDText == null ||
                    projectIDText.trim().isEmpty()) {

                    response.sendRedirect(
                        request.getContextPath()
                        + "/portfolio?error=project");

                    return;
                }

                int projectID = Integer.parseInt(projectIDText);

                project.setProjectId(projectID);

                dao.updateProject(userID, project);

            } else {

                response.sendRedirect(
                    request.getContextPath() + "/portfolio");

                return;
            }

            response.sendRedirect(
                request.getContextPath()
                + "/portfolio?success=project");

        } catch (NumberFormatException | SQLException e) {

            e.printStackTrace();

            response.sendRedirect(
                request.getContextPath()
                + "/portfolio?error=project");
        }
    }
}
