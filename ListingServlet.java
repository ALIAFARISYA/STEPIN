package umt.stepin.controller;

import umt.stepin.dao.ListingDAO;
import umt.stepin.model.InternshipListing;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;

@WebServlet("/listings")
public class ListingServlet extends HttpServlet {

    private ListingDAO dao;

    @Override
    public void init() {
        dao = new ListingDAO();
    }

    private Integer getEmployerID(HttpServletRequest request)
            throws SQLException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            !"Employer".equals(session.getAttribute("role")) ||
            session.getAttribute("userId") == null) {
            return null;
        }

        int userID = (Integer) session.getAttribute("userId");

        int employerID = dao.getEmployerID(userID);

        return employerID > 0 ? employerID : null;
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String contextPath = request.getContextPath();

        try {
            Integer employerID = getEmployerID(request);

            if (employerID == null) {
                response.sendRedirect(contextPath + "/login.jsp");
                return;
            }

            String action = request.getParameter("action");

            if ("edit".equals(action)) {

                int listingID = Integer.parseInt(
                    request.getParameter("id"));

                InternshipListing listing =
                    dao.getListingByID(listingID, employerID);

                if (listing == null) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

                request.setAttribute("listing", listing);

                request.getRequestDispatcher(
                    "/employer/listing-form.jsp")
                    .forward(request, response);

            } else if ("add".equals(action)) {

                request.getRequestDispatcher(
                    "/employer/listing-form.jsp")
                    .forward(request, response);

            } else {

                request.setAttribute(
                    "listings", dao.getListings(employerID));

                request.getRequestDispatcher(
                    "/employer/listings.jsp")
                    .forward(request, response);
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
        } catch (SQLException e) {
            throw new ServletException("Unable to load internship listings.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String contextPath = request.getContextPath();

        try {
            Integer employerID = getEmployerID(request);

            if (employerID == null) {
                response.sendRedirect(contextPath + "/login.jsp");
                return;
            }

            String action = request.getParameter("action");

            InternshipListing listing = new InternshipListing();

            listing.setEmployerID(employerID);
            listing.setJobTitle(request.getParameter("jobTitle"));
            listing.setDescription(request.getParameter("description"));
            listing.setLocation(request.getParameter("location"));
            listing.setWorkMode(request.getParameter("workMode"));
            listing.setDuration(request.getParameter("duration"));
            listing.setRequirements(request.getParameter("requirements"));

            String stipendValue = request.getParameter("stipend");

            double stipend = (stipendValue == null ||
                              stipendValue.trim().isEmpty())
                              ? 0.0 : Double.parseDouble(stipendValue);

            if (stipend < 0) {
                throw new IllegalArgumentException("Invalid stipend.");
            }

            listing.setStipend(stipend);

            String deadline = request.getParameter("deadline");

            listing.setApplicationDeadline(
                (deadline == null || deadline.trim().isEmpty())
                ? null : Date.valueOf(deadline)
            );

            if (listing.getJobTitle() == null ||
                listing.getJobTitle().trim().isEmpty() ||
                listing.getDescription() == null ||
                listing.getDescription().trim().isEmpty() ||
                listing.getLocation() == null ||
                listing.getLocation().trim().isEmpty() ||
                listing.getDuration() == null ||
                listing.getDuration().trim().isEmpty()) {

                throw new IllegalArgumentException(
                    "Please fill in all required fields.");
            }

            if ("create".equals(action)) {

                dao.addListing(listing);

            } else if ("update".equals(action)) {

                int listingID = Integer.parseInt(
                    request.getParameter("listingID"));

                listing.setListingID(listingID);

                boolean updated = dao.updateListing(listing);

                if (!updated) {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND);
                    return;
                }

            } else {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            response.sendRedirect(
                contextPath + "/listings?success=1");

        } catch (IllegalArgumentException e) {

            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher(
                "/employer/listing-form.jsp")
                .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                "Unable to save internship listing.", e);
        }
    }
}
