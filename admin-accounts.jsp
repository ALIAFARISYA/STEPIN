<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<%
    String ctx = request.getContextPath();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Accounts | STEPIN</title>
    <link rel="stylesheet" href="<%=ctx%>/assets/css/style.css">

    <style>
        body { margin:0; font-family:Arial,sans-serif; background:#f4f5f8; color:#20242b; }
        .layout { display:flex; min-height:100vh; }
        .sidebar { width:230px; background:#171b24; color:white; padding:28px 20px; box-sizing:border-box; }
        .brand { font-size:25px; font-weight:bold; margin-bottom:35px; }
        .menu a { display:block; color:#d8dce5; text-decoration:none; padding:13px 15px; margin:7px 0; border-radius:8px; }
        .menu a:hover, .menu a.active { background:#343b4b; color:white; }
        .main { flex:1; padding:35px; overflow-x:auto; }
        h1 { margin-top:0; }
        .panel { background:white; padding:25px; border-radius:12px; margin-top:25px; }
        table { width:100%; border-collapse:collapse; min-width:650px; }
        th,td { text-align:left; padding:15px 12px; border-bottom:1px solid #eee; }
        th { background:#f7f8fa; }
        .role { background:#edf0f7; padding:6px 10px; border-radius:15px; font-size:12px; }
    </style>
</head>

<body>
<div class="layout">

    <aside class="sidebar">
        <div class="brand">STEPIN</div>
        <nav class="menu">
            <a href="<%=ctx%>/admin/dashboard">Dashboard</a>
            <a class="active" href="<%=ctx%>/admin/accounts">Manage Accounts</a>
            <a href="<%=ctx%>/admin/listings">Manage Listings</a>
            <a href="<%=ctx%>/admin/reviews">Manage Reviews</a>
            <a href="<%=ctx%>/logout">Logout</a>
        </nav>
    </aside>

    <main class="main">
        <h1>Manage Accounts</h1>
        <p>View registered Student and Employer accounts.</p>

        <div class="panel">
            <table>
                <thead>
                    <tr>
                        <th>User ID</th>
                        <th>Full Name</th>
                        <th>Email</th>
                        <th>Role</th>
                        <th>Registered At</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="account" items="${accounts}">
                        <tr>
                            <td><c:out value="${account.userId}"/></td>
                            <td><c:out value="${account.fullName}"/></td>
                            <td><c:out value="${account.email}"/></td>
                            <td>
                                <span class="role">
                                    <c:out value="${account.role}"/>
                                </span>
                            </td>
                            <td><c:out value="${account.createdAt}"/></td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty accounts}">
                        <tr>
                            <td colspan="5">No registered accounts found.</td>
                        </tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </main>

</div>
</body>
</html>