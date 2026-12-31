
package umt.stepin.controller;

import umt.stepin.dao.PortfolioDAO;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/skills")
public class SkillServlet extends HttpServlet {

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


    // Add or update skill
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
        String skillName = request.getParameter("skillName");
        String level = request.getParameter("proficiencyLevel");

        try {

            if (skillName == null || skillName.trim().isEmpty()) {
                response.sendRedirect(
                    request.getContextPath()
                    + "/portfolio?error=skill");
                return;
            }

            if (level == null ||
                !(level.equals("Beginner") ||
                  level.equals("Intermediate") ||
                  level.equals("Advanced") ||
                  level.equals("Expert"))) {

                response.sendRedirect(
                    request.getContextPath()
                    + "/portfolio?error=skill");
                return;
            }

            if ("add".equals(action)) {

                dao.addSkill(
                    userID,
                    skillName.trim(),
                    level
                );

            } else if ("update".equals(action)) {

                String skillIDText =
                    request.getParameter("skillId");

                if (skillIDText == null ||
                    skillIDText.trim().isEmpty()) {

                    response.sendRedirect(
                        request.getContextPath()
                        + "/portfolio?error=skill");
                    return;
                }

                int skillID = Integer.parseInt(skillIDText);

                dao.updateSkill(
                    userID,
                    skillID,
                    skillName.trim(),
                    level
                );

            } else {

                response.sendRedirect(
                    request.getContextPath() + "/portfolio");
                return;
            }

            response.sendRedirect(
                request.getContextPath()
                + "/portfolio?success=skill");

        } catch (NumberFormatException | SQLException e) {

            e.printStackTrace();

            response.sendRedirect(
                request.getContextPath()
                + "/portfolio?error=skill");
        }
    }
}
