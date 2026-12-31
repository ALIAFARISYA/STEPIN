package umt.stepin.controller;

import umt.stepin.dao.AdminDAO;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/listings")
public class AdminListingServlet extends HttpServlet {

    private boolean isAdmin(HttpServletRequest request) {
        HttpSession session = request.getSession(false);

        return session != null
            && session.getAttribute("userId") != null
            && "Administrator".equals(session.getAttribute("role"));
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            AdminDAO dao = new AdminDAO();

            request.setAttribute("listings", dao.getListings());

            request.getRequestDispatcher(
                "/WEB-INF/views/admin-listings.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            throw new ServletException("Unable to load listings.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int listingId = Integer.parseInt(
                request.getParameter("listingId")
            );

            String status = request.getParameter("status");

            if (!"Active".equals(status)
                    && !"Closed".equals(status)
                    && !"Pending".equals(status)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            AdminDAO dao = new AdminDAO();
            boolean updated = dao.updateListingStatus(listingId, status);

            response.sendRedirect(
                request.getContextPath()
                + "/admin/listings?updated=" + updated
            );

        } catch (NumberFormatException | SQLException e) {
            throw new ServletException("Unable to update listing.", e);
        }
    }
}