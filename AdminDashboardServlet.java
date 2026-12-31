package umt.stepin.controller;

import umt.stepin.dao.AdminDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"Administrator".equals(session.getAttribute("role"))) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            AdminDAO dao = new AdminDAO();

            request.setAttribute("stats", dao.getDashboardStats());

            request.getRequestDispatcher(
                "/WEB-INF/views/admin-dashboard.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to load Admin Dashboard.", e);
        }
    }
}