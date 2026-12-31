<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="umt.stepin.model.InternshipListing"%>
<%
    String contextPath = request.getContextPath();

    if (session.getAttribute("userId") == null ||
        !"Employer".equals(session.getAttribute("role"))) {
        response.sendRedirect(contextPath + "/login.jsp");
        return;
    }

    InternshipListing listing =
        (InternshipListing) request.getAttribute("listing");

    boolean editing = listing != null;
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= editing ? "Edit" : "Add" %> Internship | STEPIN</title>

    <link rel="stylesheet"
          href="<%= contextPath %>/assets/css/style.css">
</head>

<body>

<div class="app-shell">

    <aside class="sidebar">
        <h2 class="brand">STEPIN</h2>
        <p class="side-label">EMPLOYER MENU</p>

        <a class="nav-link"
           href="<%= contextPath %>/employer/dashboard.jsp">Dashboard</a>

        <a class="nav-link"
           href="<%= contextPath %>/listings">Manage Internship Listings</a>

        <a class="nav-link"
           href="<%= contextPath %>/logout">Logout</a>
    </aside>

    <main class="main-content">

        <header class="topbar">
            <h2><%= editing ? "Edit Internship Listing" : "Add Internship Listing" %></h2>
            <span class="user-chip">Employer</span>
        </header>

        <section class="section-block">
            <h1><%= editing ? "Update Listing" : "Create New Listing" %></h1>
            <p>Provide the internship opportunity details below.</p>
        </section>

        <% if (request.getAttribute("error") != null) { %>
            <div class="alert">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <div class="form-panel">

            <form action="<%= contextPath %>/listings" method="post">

                <input type="hidden"
                       name="action"
                       value="<%= editing ? "update" : "create" %>">

                <% if (editing) { %>
                    <input type="hidden"
                           name="listingID"
                           value="<%= listing.getListingID() %>">
                <% } %>

                <div class="form-group">
                    <label>Internship Position *</label>
                    <input type="text"
                           name="jobTitle"
                           value="<%= editing ? listing.getJobTitle() : "" %>"
                           placeholder="e.g. Software Engineering Intern"
                           maxlength="180"
                           required>
                </div>

                <div class="form-group">
                    <label>Job Description *</label>
                    <textarea name="description"
                              rows="5"
                              placeholder="Describe the internship role and responsibilities."
                              required><%= editing ? listing.getDescription() : "" %></textarea>
                </div>

                <div class="form-group">
                    <label>Location *</label>
                    <input type="text"
                           name="location"
                           value="<%= editing ? listing.getLocation() : "" %>"
                           placeholder="e.g. Kuala Lumpur"
                           required>
                </div>

                <div class="form-group">
                    <label>Work Mode *</label>
                    <select name="workMode" required>
                        <option value="On-site"
                            <%= editing && "On-site".equals(listing.getWorkMode())
                                ? "selected" : "" %>>On-site</option>

                        <option value="Hybrid"
                            <%= editing && "Hybrid".equals(listing.getWorkMode())
                                ? "selected" : "" %>>Hybrid</option>

                        <option value="Remote"
                            <%= editing && "Remote".equals(listing.getWorkMode())
                                ? "selected" : "" %>>Remote</option>
                    </select>
                </div>

                <div class="form-group">
                    <label>Internship Duration *</label>
                    <input type="text"
                           name="duration"
                           value="<%= editing ? listing.getDuration() : "" %>"
                           placeholder="e.g. 3 months / 6 months"
                           required>
                </div>

                <div class="form-group">
                    <label>Monthly Stipend (RM)</label>
                    <input type="number"
                           name="stipend"
                           min="0"
                           step="0.01"
                           value="<%= editing ? listing.getStipend() : "0.00" %>">
                </div>

                <div class="form-group">
                    <label>Requirements / Qualifications</label>
                    <textarea name="requirements"
                              rows="4"
                              placeholder="List the required skills and qualifications."><%= editing && listing.getRequirements() != null ? listing.getRequirements() : "" %></textarea>
                </div>

                <div class="form-group">
                    <label>Application Deadline</label>
                    <input type="date"
                           name="deadline"
                           value="<%= editing && listing.getApplicationDeadline() != null
                               ? listing.getApplicationDeadline().toString() : "" %>">
                </div>

                <% if (editing) { %>
                    <p>
                        Current Status:
                        <strong><%= listing.getStatus() %></strong>
                    </p>
                    <p>Listing status can only be updated by the Administrator.</p>
                <% } %>

                <button type="submit" class="btn">
                    <%= editing ? "Save Changes" : "Publish Listing for Review" %>
                </button>

                <a href="<%= contextPath %>/listings"
                   class="btn">
                    Cancel
                </a>

            </form>

        </div>

    </main>
</div>

</body>
</html>
