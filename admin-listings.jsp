<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
    String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Listings | STEPIN</title>
    <link rel="stylesheet" href="<%=ctx%>/assets/css/style.css">

    <style>
        body { margin:0; font-family:Arial,sans-serif; background:#f4f5f8; color:#20242b; }
        .layout { display:flex; min-height:100vh; }
        .sidebar { width:230px; background:#171b24; color:white; padding:28px 20px; box-sizing:border-box; }
        .brand { font-size:25px; font-weight:bold; margin-bottom:35px; }
        .menu a { display:block; color:#d8dce5; text-decoration:none; padding:13px 15px; margin:7px 0; border-radius:8px; }
        .menu a:hover, .menu a.active { background:#343b4b; color:white; }
        .main { flex:1; padding:35px; overflow-x:auto; }
        .panel { background:white; padding:25px; border-radius:12px; margin-top:25px; }
        table { width:100%; border-collapse:collapse; min-width:700px; }
        th,td { padding:15px 12px; border-bottom:1px solid #eee; text-align:left; }
        th { background:#f7f8fa; }
        select { padding:9px; border:1px solid #ddd; border-radius:6px; }
        button { background:#252b38; color:white; border:0; padding:10px 15px; border-radius:6px; cursor:pointer; }
        .message { color:#18794e; margin:12px 0; }
    </style>
</head>

<body>
<div class="layout">

    <aside class="sidebar">
        <div class="brand">STEPIN</div>
        <nav class="menu">
            <a href="<%=ctx%>/admin/dashboard">Dashboard</a>
            <a href="<%=ctx%>/admin/accounts">Manage Accounts</a>
            <a class="active" href="<%=ctx%>/admin/listings">Manage Listings</a>
            <a href="<%=ctx%>/admin/reviews">Manage Reviews</a>
            <a href="<%=ctx%>/logout">Logout</a>
        </nav>
    </aside>

    <main class="main">
        <h1>Manage Internship Listings</h1>
        <p>Review internship listings and update their publication status.</p>

        <c:if test="${param.updated == 'true'}">
            <p class="message">Listing status updated successfully.</p>
        </c:if>

        <div class="panel">
            <table>
                <thead>
                    <tr>
                        <th>Listing ID</th>
                        <th>Job Title</th>
                        <th>Location</th>
                        <th>Current Status</th>
                        <th>Update Status</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="listing" items="${listings}">
                        <tr>
                            <td><c:out value="${listing.listingId}"/></td>
                            <td><c:out value="${listing.jobTitle}"/></td>
                            <td><c:out value="${listing.location}"/></td>
                            <td><c:out value="${listing.status}"/></td>
                            <td>
                                <form method="post" action="<%=ctx%>/admin/listings">
                                    <input type="hidden" name="listingId"
                                           value="${listing.listingId}">

                                    <select name="status">
                                        <option value="Pending"
                                            ${listing.status == 'Pending' ? 'selected' : ''}>
                                            Pending
                                        </option>
                                        <option value="Active"
                                            ${listing.status == 'Active' ? 'selected' : ''}>
                                            Active
                                        </option>
                                        <option value="Closed"
                                            ${listing.status == 'Closed' ? 'selected' : ''}>
                                            Closed
                                        </option>
                                    </select>

                                    <button type="submit">Update</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty listings}">
                        <tr>
                            <td colspan="5">No internship listings found.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </main>

</div>
</body>
</html>