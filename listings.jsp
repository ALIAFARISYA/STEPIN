
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="umt.stepin.model.InternshipListing"%>

<%
    String contextPath = request.getContextPath();

    if (session.getAttribute("userId") == null ||
        !"Employer".equals(session.getAttribute("role"))) {
        response.sendRedirect(contextPath + "/login.jsp");
        return;
    }

    List<InternshipListing> listings =
        (List<InternshipListing>) request.getAttribute("listings");

    String success = request.getParameter("success");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Internship Listings | STEPIN</title>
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
           href="<%= contextPath %>/employer/applications">Manage Applications</a>

        <a class="nav-link"
           href="<%= contextPath %>/logout">Logout</a>
    </aside>

    <main class="main-content">

        <header class="topbar">
            <h2>Manage Internship Listings</h2>
            <span class="user-chip">Employer</span>
        </header>

        <section class="section-block">
            <h1>Internship Listings</h1>
            <p>Create and manage your company's internship opportunities.</p>
        </section>

        <% if ("1".equals(success)) { %>
            <div class="alert alert-success">
                Listing saved successfully!
            </div>
        <% } %>

        <div style="margin-bottom:25px;">
            <a class="btn"
               href="<%= contextPath %>/listings?action=add">
                + Add New Listing
            </a>
        </div>

        <div class="list-panel">

            <h3>My Listings</h3>

            <% if (listings == null || listings.isEmpty()) { %>

                <p>You have not created any internship listings yet.</p>

            <% } else { %>

                <div style="overflow-x:auto;">
                <table style="width:100%; border-collapse:collapse;">

                    <thead>
                        <tr>
                            <th>Position</th>
                            <th>Location</th>
                            <th>Duration</th>
                            <th>Stipend (RM)</th>
                            <th>Deadline</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>

                    <tbody>

                    <% for (InternshipListing item : listings) { %>

                        <tr>
                            <td>
                                <strong><%= item.getJobTitle() %></strong>
                            </td>

                            <td><%= item.getLocation() %></td>

                            <td><%= item.getDuration() %></td>

                            <td>
                                <%= String.format("%.2f", item.getStipend()) %>
                            </td>

                            <td>
                                <%= item.getApplicationDeadline() == null
                                    ? "Not specified"
                                    : item.getApplicationDeadline() %>
                            </td>

                            <td>
                                <span class="status-badge">
                                    <%= item.getStatus() %>
                                </span>
                            </td>

                            <td>
                                <a class="btn"
                                   href="<%= contextPath %>/listings?action=edit&id=<%= item.getListingID() %>">
                                    Edit
                                </a>
                            </td>
                        </tr>

                    <% } %>

                    </tbody>
                </table>
                </div>

            <% } %>

        </div>

    </main>
</div>
</body>
</html>
